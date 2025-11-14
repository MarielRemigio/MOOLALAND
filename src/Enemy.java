import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Enemy {
    public enum EnemyType { SLIME, MUSHROOM, BOSS }

    // Core state
    private EnemyType type;
    private int x, y, width, height;
    private int hp, maxHP;
    private boolean isAlive = true;
    private int damage, speed;

    // Movement and animation
    private int moveDelay = 500;
    private long lastMoveTime = 0;
    private BufferedImage[] moveUp, moveDown, moveLeft, moveRight;
    private BufferedImage[] moveSprites;
    private BufferedImage currentSprite;
    private int currentFrame = 0;
    private long lastAnimTime = 0;
    private int animDelay = 200;
    private String currentDirection = "DOWN";

    // Attack animation
    private BufferedImage[] attackUp, attackDown, attackLeft, attackRight;
    private BufferedImage[] attackSprites;
    private BufferedImage singleAttackSprite;
    private int attackFrame = 0;
    private long lastAttackTime = 0;
    private int attackCooldown = 1500;
    private boolean attacking = false;
    private int attackRange;
    private long attackAnimStartTime = 0;
    private int attackAnimDelay = 150;

    // Mushroom projectile
    private int projectileX, projectileY;
    private boolean projectileActive = false;
    private int projectileSpeed = 9;
    private int projectileMaxRange = 100;
    private int projectileTraveled = 0;
    private long projectileSpawnTime = 0;
    private int projectileMaxLifetimeMs = 450;
    private int projectileFrame = 0;
    private long lastProjectileAnimTime = 0;
    private static final int PROJECTILE_ANIM_DELAY = 150;
    private static final int PROJECTILE_SIZE = 16;

    // Slime vision control
    private int slimeSightRange = 180;
    private int losSampleStep = 4;

    // HP sprites
    private BufferedImage[] hpSprites;

    // Shared static sprites
    private static boolean spritesLoaded = false;
    private static String basePath = "src/sprite/";

    // Slime sprites
    private static BufferedImage[] slimeMoveUp = new BufferedImage[4];
    private static BufferedImage[] slimeMoveDown = new BufferedImage[4];
    private static BufferedImage[] slimeMoveLeft = new BufferedImage[4];
    private static BufferedImage[] slimeMoveRight = new BufferedImage[4];
    private static BufferedImage[] slimeHPSprites = new BufferedImage[4];

    // Mushroom sprites
    private static BufferedImage[] mushroomMoveLeft = new BufferedImage[3];
    private static BufferedImage[] mushroomMoveRight = new BufferedImage[3];
    private static BufferedImage[] mushroomMoveUp = new BufferedImage[3];
    private static BufferedImage[] mushroomMoveDown = new BufferedImage[3];
    private static BufferedImage[] mushroomAttackLeft = new BufferedImage[4];
    private static BufferedImage[] mushroomAttackRight = new BufferedImage[4];
    private static BufferedImage[] mushroomSpitSprite = new BufferedImage[2];
    private static BufferedImage[] mushroomHPSprites = new BufferedImage[6];

    // Boss sprites
    private static BufferedImage[] bossMoveUp = new BufferedImage[4];
    private static BufferedImage[] bossMoveDown = new BufferedImage[4];
    private static BufferedImage[] bossMoveLeft = new BufferedImage[4];
    private static BufferedImage[] bossMoveRight = new BufferedImage[4];
    private static BufferedImage bossAttackUp;
    private static BufferedImage bossAttackDown;
    private static BufferedImage bossAttackLeft;
    private static BufferedImage bossAttackRight;
    private static BufferedImage[] bossHPSprites = new BufferedImage[11];

    // Collision reference
    private Collision2 collision;

    public Enemy(EnemyType type, int x, int y) {
        this(type, x, y, null);
    }

    public Enemy(EnemyType type, int x, int y, Collision2 collision) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.collision = collision;

        if (collision == null) {
            System.err.println("❌ ERROR: Enemy " + type + " created at (" + x + "," + y + ") with NULL collision!");
        } else {
            System.out.println("✅ Enemy " + type + " created at (" + x + "," + y + ") with collision system");
        }

        if (!spritesLoaded) loadAllSprites();

        switch (type) {
            case SLIME -> {
                width = 40; height = 40; hp = maxHP = 30; damage = 3; speed = 2;
                moveUp = slimeMoveUp; moveDown = slimeMoveDown;
                moveLeft = slimeMoveLeft; moveRight = slimeMoveRight;
                hpSprites = slimeHPSprites;
                moveSprites = moveDown;
                currentSprite = moveSprites[0];
                attackRange = 0;
            }
            case MUSHROOM -> {
                width = 45; height = 45; hp = maxHP = 50; damage = 5; speed = 2;
                moveUp = mushroomMoveUp; moveDown = mushroomMoveDown;
                moveLeft = mushroomMoveLeft; moveRight = mushroomMoveRight;
                attackUp = mushroomAttackLeft;
                attackDown = mushroomAttackLeft;
                attackLeft = mushroomAttackLeft;
                attackRight = mushroomAttackRight;
                hpSprites = mushroomHPSprites;
                moveSprites = mushroomMoveDown;
                attackSprites = mushroomAttackLeft;
                currentSprite = moveSprites[0];
                attackRange = 110;
                projectileMaxRange = 100;
                projectileMaxLifetimeMs = 450;
            }
            case BOSS -> {
                width = 80; height = 80; hp = maxHP = 200; damage = 10; speed = 1;
                moveDelay = 800;
                moveUp = bossMoveUp; moveDown = bossMoveDown;
                moveLeft = bossMoveLeft; moveRight = bossMoveRight;
                hpSprites = bossHPSprites;
                moveSprites = moveDown;
                singleAttackSprite = bossAttackDown;
                currentSprite = moveSprites[0];
                attackRange = 80;
            }
        }
    }

    public void setCollision(Collision2 collision) {
        this.collision = collision;
        System.out.println("✅ Collision set for " + type + " at (" + x + "," + y + ")");
    }

    private static BufferedImage loadImage(String filename, BufferedImage fallback) {
        try {
            return ImageIO.read(new File(basePath + filename));
        } catch (IOException e) {
            System.out.println("Could not load: " + filename);
            return fallback;
        }
    }

    private static void loadAllSprites() {
        try {
            // SLIME SPRITES
            slimeMoveDown[0] = loadImage("Slime_ENEMY_Movement_down1.png", null);
            slimeMoveDown[1] = loadImage("Slime_ENEMY_Movement_down2.png", slimeMoveDown[0]);
            slimeMoveDown[2] = loadImage("Slime_ENEMY_Movement_down3.png", slimeMoveDown[0]);
            slimeMoveDown[3] = loadImage("Slime_ENEMY_Movement_down4.png", slimeMoveDown[0]);

            slimeMoveUp[0] = loadImage("Slime_ENEMY_Movement_up1.png", slimeMoveDown[0]);
            slimeMoveUp[1] = loadImage("Slime_ENEMY_Movement_up2.png", slimeMoveDown[0]);
            slimeMoveUp[2] = loadImage("Slime_ENEMY_Movement_up3.png", slimeMoveDown[0]);
            slimeMoveUp[3] = loadImage("Slime_ENEMY_Movement_up4.png", slimeMoveDown[0]);

            slimeMoveLeft[0] = loadImage("slime_ENEMY_Movement_left1.png", slimeMoveDown[0]);
            slimeMoveLeft[1] = loadImage("slime_ENEMY_Movement_left2.png", slimeMoveDown[0]);
            slimeMoveLeft[2] = loadImage("slime_ENEMY_Movement_left3.png", slimeMoveDown[0]);
            slimeMoveLeft[3] = loadImage("slime_ENEMY_Movement_left4.png", slimeMoveDown[0]);

            slimeMoveRight[0] = loadImage("slime_ENEMY_Movement_right1.png", slimeMoveDown[0]);
            slimeMoveRight[1] = loadImage("slime_ENEMY_Movement_right2.png", slimeMoveDown[0]);
            slimeMoveRight[2] = loadImage("slime_ENEMY_Movement_right3.png", slimeMoveDown[0]);
            slimeMoveRight[3] = loadImage("slime_ENEMY_Movement_right4.png", slimeMoveDown[0]);

            for (int i = 0; i < 4; i++) {
                slimeHPSprites[i] = loadImage("slimeEnemy_HP" + (i + 1) + ".png", slimeMoveDown[0]);
            }

            // MUSHROOM SPRITES
            mushroomMoveDown[0] = loadImage("mushroom_ENEMY_Movement_Animation-Forward.png", null);
            mushroomMoveDown[1] = loadImage("mushroom_ENEMY_Movement_Animation1.png", mushroomMoveDown[0]);
            mushroomMoveDown[2] = loadImage("mushroom_ENEMY_Movement_Animation2.png", mushroomMoveDown[0]);

            mushroomMoveUp[0] = loadImage("mushroom_ENEMY_Movement_Animation1_GoingUp1.png", mushroomMoveDown[0]);
            mushroomMoveUp[1] = loadImage("mushroom_ENEMY_Movement_Animation1_GoingUp2.png", mushroomMoveDown[0]);
            mushroomMoveUp[2] = loadImage("mushroom_ENEMY_Movement_Animation1_GoingUp3.png", mushroomMoveDown[0]);

            mushroomMoveLeft[0] = loadImage("mushroom_Enemy_Movement_Animation_GoingLeft1.png", mushroomMoveDown[0]);
            mushroomMoveLeft[1] = loadImage("mushroom_Enemy_Movement_Animation_GoingLeft2.png", mushroomMoveDown[0]);
            mushroomMoveLeft[2] = loadImage("mushroom_Enemy_Movement_Animation_GoingLeft3.png", mushroomMoveDown[0]);

            mushroomMoveRight[0] = loadImage("mushroom_Enemy_Movement_Animation_GoingRight1.png", mushroomMoveDown[0]);
            mushroomMoveRight[1] = loadImage("mushroom_Enemy_Movement_Animation_GoingRight2.png", mushroomMoveDown[0]);
            mushroomMoveRight[2] = loadImage("mushroom_Enemy_Movement_Animation_GoingRight3.png", mushroomMoveDown[0]);

            mushroomAttackLeft[0] = loadImage("mushroom_ENEMY_Attack_Movement1_LEFT1.png", mushroomMoveDown[0]);
            mushroomAttackLeft[1] = loadImage("mushroom_ENEMY_Attack_Movement1_LEFT2.png", mushroomMoveDown[0]);
            mushroomAttackLeft[2] = loadImage("mushroom_ENEMY_Attack_Movement1_LEFT3.png", mushroomMoveDown[0]);
            mushroomAttackLeft[3] = loadImage("mushroom_ENEMY_Attack_Movement1_LEFT4.png", mushroomMoveDown[0]);

            mushroomAttackRight[0] = loadImage("mushroom_ENEMY_Attack_Movement1_RIGHT1.png", mushroomMoveDown[0]);
            mushroomAttackRight[1] = loadImage("mushroom_ENEMY_Attack_Movement1_RIGHT2.png", mushroomMoveDown[0]);
            mushroomAttackRight[2] = loadImage("mushroom_ENEMY_Attack_Movement1_RIGHT3.png", mushroomMoveDown[0]);
            mushroomAttackRight[3] = loadImage("mushroom_ENEMY_Attack_Movement1_RIGHT4.png", mushroomMoveDown[0]);

            mushroomSpitSprite[0] = loadImage("mushroom_ENEMY_Attack_Movement1_LEFT3.png", mushroomAttackLeft[2]);
            mushroomSpitSprite[1] = loadImage("mushroom_ENEMY_Attack_Movement1_LEFT3.png", mushroomAttackLeft[3]);

            for (int i = 0; i < 6; i++) {
                mushroomHPSprites[i] = loadImage("mushroomEnemy_HP" + (i + 1) + ".png", mushroomMoveDown[0]);
            }

            // BOSS SPRITES
            bossMoveDown[0] = loadImage("goblin_walkfront1.png", null);
            bossMoveDown[1] = loadImage("goblin_walkfront2.png", bossMoveDown[0]);
            bossMoveDown[2] = bossMoveDown[0];
            bossMoveDown[3] = bossMoveDown[1];

            bossMoveUp[0] = loadImage("goblin_walkback1.png", bossMoveDown[0]);
            bossMoveUp[1] = loadImage("goblin_walkback2.png", bossMoveDown[0]);
            bossMoveUp[2] = bossMoveUp[0];
            bossMoveUp[3] = bossMoveUp[1];

            bossMoveLeft[0] = loadImage("goblin_walkleft1.png", bossMoveDown[0]);
            bossMoveLeft[1] = loadImage("goblin_walkleft2.png", bossMoveDown[0]);
            bossMoveLeft[2] = bossMoveLeft[0];
            bossMoveLeft[3] = bossMoveLeft[1];

            bossMoveRight[0] = loadImage("goblin_walkright1.png", bossMoveDown[0]);
            bossMoveRight[1] = loadImage("goblin_walkright2.png", bossMoveDown[0]);
            bossMoveRight[2] = bossMoveRight[0];
            bossMoveRight[3] = bossMoveRight[1];

            bossAttackDown = loadImage("goblin_fightfront1.png", bossMoveDown[0]);
            bossAttackUp = loadImage("goblin_fightback1.png", bossAttackDown);
            bossAttackLeft = loadImage("goblin_fightleft1.png", bossAttackDown);
            bossAttackRight = loadImage("goblin_fightright1.png", bossAttackDown);

            for (int i = 0; i < 11; i++) {
                bossHPSprites[i] = loadImage("bossEnemy_HP" + (i + 1) + ".png", bossMoveDown[0]);
            }

            spritesLoaded = true;
            System.out.println("✅ All enemy sprites loaded successfully!");

        } catch (Exception e) {
            System.err.println("❌ Error loading enemy sprites: " + e.getMessage());
           
        }
    }

    public void update(int playerX, int playerY) {
        if (!isAlive) return;
        long now = System.currentTimeMillis();

        // Update projectile animation
        if (projectileActive && now - lastProjectileAnimTime > PROJECTILE_ANIM_DELAY) {
            projectileFrame = (projectileFrame + 1) % 2;
            lastProjectileAnimTime = now;
        }

        // Calculate direction to player
        int dx = playerX - x;
        int dy = playerY - y;

        if (Math.abs(dx) > Math.abs(dy))
            currentDirection = dx > 0 ? "RIGHT" : "LEFT";
        else
            currentDirection = dy > 0 ? "DOWN" : "UP";

        // Choose sprites by direction
        switch (currentDirection) {
            case "UP" -> {
                moveSprites = moveUp;
                if (type == EnemyType.MUSHROOM) attackSprites = attackUp;
                else if (type == EnemyType.BOSS) singleAttackSprite = bossAttackUp;
            }
            case "DOWN" -> {
                moveSprites = moveDown;
                if (type == EnemyType.MUSHROOM) attackSprites = attackDown;
                else if (type == EnemyType.BOSS) singleAttackSprite = bossAttackDown;
            }
            case "LEFT" -> {
                moveSprites = moveLeft;
                if (type == EnemyType.MUSHROOM) attackSprites = attackLeft;
                else if (type == EnemyType.BOSS) singleAttackSprite = bossAttackLeft;
            }
            case "RIGHT" -> {
                moveSprites = moveRight;
                if (type == EnemyType.MUSHROOM) attackSprites = attackRight;
                else if (type == EnemyType.BOSS) singleAttackSprite = bossAttackRight;
            }
        }

        // Handle attack animation
        if (attacking) {
            if (type == EnemyType.MUSHROOM) {
                if (now - attackAnimStartTime > attackAnimDelay) {
                    attackFrame++;
                    attackAnimStartTime = now;

                    if (attackFrame >= attackSprites.length) {
                        attacking = false;
                        attackFrame = 0;
                        currentFrame = 0;
                        currentSprite = moveSprites[0];
                    }
                }
            } else if (type == EnemyType.BOSS) {
                if (now - attackAnimStartTime > 400) {
                    attacking = false;
                    attackFrame = 0;
                    currentSprite = moveSprites[currentFrame % moveSprites.length];
                }
            }
        } else {
            // Animate movement when NOT attacking
            if (now - lastAnimTime > animDelay) {
                currentFrame = (currentFrame + 1) % moveSprites.length;
                currentSprite = moveSprites[currentFrame];
                lastAnimTime = now;
            }
        }

        // Movement logic
        if (type == EnemyType.SLIME) {
            boolean seesPlayer = slimeCanSeePlayer(playerX, playerY);
            if (seesPlayer && now - lastMoveTime > moveDelay) {
                moveTowardsPlayer(playerX, playerY);
                lastMoveTime = now;
            }
        } else {
            if (type != EnemyType.MUSHROOM || !projectileActive) {
                if (now - lastMoveTime > moveDelay && !attacking) {
                    moveTowardsPlayer(playerX, playerY);
                    lastMoveTime = now;
                }
            }
        }

        // Attack logic with line of sight check
        if (!attacking && now - lastAttackTime > attackCooldown) {
            double distToPlayer = distanceTo(playerX, playerY);

            // Check line of sight before attacking
            if (!hasLineOfSight(x + width/2, y + height/2, playerX + 20, playerY + 20)) {
                return;
            }

            if (type == EnemyType.MUSHROOM && distToPlayer <= attackRange && !projectileActive) {
                attacking = true;
                attackFrame = 0;
                attackAnimStartTime = now;
                lastAttackTime = now;

                projectileX = x + width / 2;
                projectileY = y + height / 2;
                projectileActive = true;
                projectileTraveled = 0;
                projectileSpawnTime = now;

            } else if (type == EnemyType.BOSS && distToPlayer <= attackRange) {
                attacking = true;
                attackAnimStartTime = now;
                lastAttackTime = now;
            }
        }

        // Move projectile
        if (type == EnemyType.MUSHROOM && projectileActive) {
            moveProjectileTowards(playerX + 20, playerY + 20);

            if (now - projectileSpawnTime >= projectileMaxLifetimeMs) {
                projectileActive = false;
            }
        }
    }

    private boolean slimeCanSeePlayer(int playerX, int playerY) {
        double dist = distanceTo(playerX, playerY);
        if (dist > slimeSightRange) return false;
        if (collision == null) return true;
        int sx = x + width / 2;
        int sy = y + height / 2;
        int tx = playerX + 20;
        int ty = playerY + 20;
        return hasLineOfSight(sx, sy, tx, ty);
    }

    private boolean hasLineOfSight(int sx, int sy, int tx, int ty) {
        if (collision == null) return true;

        int dx = tx - sx;
        int dy = ty - sy;
        int adx = Math.abs(dx);
        int ady = Math.abs(dy);
        int steps = Math.max(adx, ady);
        if (steps == 0) return true;

        double incX = dx / (double) steps;
        double incY = dy / (double) steps;

        double cx = sx;
        double cy = sy;
        int accumulate = 0;

        for (int i = 0; i <= steps; i++) {
            if (accumulate >= losSampleStep || i == 0 || i == steps) {
                int px = (int) Math.round(cx);
                int py = (int) Math.round(cy);
                int r = 3;
                if (collision.checkCollision(px - r, py - r, r * 2, r * 2)) {
                    return false;
                }
                accumulate = 0;
            } else {
                accumulate++;
            }
            cx += incX;
            cy += incY;
        }
        return true;
    }

    private void moveTowardsPlayer(int playerX, int playerY) {
        int dx = playerX - x;
        int dy = playerY - y;
        double dist = Math.sqrt(dx * dx + dy * dy);

        if (dist <= 0 || dist > 300) return;

        int vx = (int) Math.round(speed * dx / dist);
        int vy = (int) Math.round(speed * dy / dist);

        attemptMove(vx, 0);
        attemptMove(0, vy);
    }

    private void attemptMove(int dx, int dy) {
        if (dx == 0 && dy == 0) return;
        int steps = Math.max(Math.abs(dx), Math.abs(dy));
        int stepX = Integer.signum(dx);
        int stepY = Integer.signum(dy);

        for (int i = 0; i < steps; i++) {
            int nx = x + stepX;
            int ny = y + stepY;
            if (!blocked(nx, ny, width, height)) {
                x = nx;
                y = ny;
            } else {
                break;
            }
        }

        // Keep within map bounds
        x = Math.max(0, Math.min(x, 1024 - width));
        y = Math.max(0, Math.min(y, 544 - height));
    }

    private boolean blocked(int bx, int by, int bw, int bh) {
        if (collision == null) return false;
        return collision.checkCollision(bx, by, bw, bh);
    }

    private double distanceTo(int px, int py) {
        int dx = px - x;
        int dy = py - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    private void moveProjectileTowards(int targetX, int targetY) {
        int dx = targetX - projectileX;
        int dy = targetY - projectileY;
        double dist = Math.sqrt(dx * dx + dy * dy);
        if (dist <= 0) {
            projectileActive = false;
            return;
        }

        int stepX = (int) Math.round(projectileSpeed * dx / dist);
        int stepY = (int) Math.round(projectileSpeed * dy / dist);

        int steps = Math.max(Math.abs(stepX), Math.abs(stepY));
        int sx = Integer.signum(stepX);
        int sy = Integer.signum(stepY);

        for (int i = 0; i < steps; i++) {
            int nx = projectileX + sx;
            int ny = projectileY + sy;

            int r = (mushroomSpitSprite[0] != null) ? 8 : 5;
            if (collision != null && collision.checkCollision(nx - r, ny - r, r * 2, r * 2)) {
                projectileActive = false;
                return;
            }

            projectileX = nx;
            projectileY = ny;
            projectileTraveled += Math.abs(sx) + Math.abs(sy);

            if (projectileTraveled >= projectileMaxRange) {
                projectileActive = false;
                return;
            }
        }
    }

    public void draw(Graphics g) {
        if (!isAlive) return;

        final int drawWidth = width;
        final int drawHeight = height;

        if (null != type) switch (type) {
            case SLIME -> {
                if (moveSprites != null && currentSprite != null) {
                    g.drawImage(currentSprite, x, y, drawWidth, drawHeight, null);
                } else {
                    g.setColor(Color.GREEN);
                    g.fillRect(x, y, drawWidth, drawHeight);
                }
            }
            case MUSHROOM -> {
                if (attacking && attackSprites != null && attackFrame < attackSprites.length) {
                    g.drawImage(attackSprites[attackFrame], x, y, drawWidth, drawHeight, null);
                } else if (currentSprite != null) {
                    g.drawImage(currentSprite, x, y, drawWidth, drawHeight, null);
                } else {
                    g.setColor(Color.ORANGE);
                    g.fillRect(x, y, drawWidth, drawHeight);
                }
            }
            case BOSS -> {
                if (attacking && singleAttackSprite != null) {
                    g.drawImage(singleAttackSprite, x, y, drawWidth, drawHeight, null);
                } else if (currentSprite != null) {
                    g.drawImage(currentSprite, x, y, drawWidth, drawHeight, null);
                } else {
                    g.setColor(Color.MAGENTA);
                    g.fillRect(x, y, drawWidth, drawHeight);
                }
            }
            default -> {
            }
        }

        // Draw projectile
        if (projectileActive && type == EnemyType.MUSHROOM) {
            if (mushroomSpitSprite != null && mushroomSpitSprite[projectileFrame] != null) {
                g.drawImage(mushroomSpitSprite[projectileFrame], projectileX - 8, projectileY - 8, 16, 16, null);
            } else {
                g.setColor(Color.CYAN);
                g.fillOval(projectileX - 5, projectileY - 5, 10, 10);
            }
        }

        drawHealthBar(g);
    }

    private void drawHealthBar(Graphics g) {
        if (hpSprites != null && hpSprites.length > 0 && hp > 0) {
            float hpPercent = (float) hp / (float) maxHP;
            int normalIndex = (int) (hpPercent * (hpSprites.length - 1));
            int spriteIndex = (hpSprites.length - 1) - normalIndex;

            if (spriteIndex >= hpSprites.length) spriteIndex = hpSprites.length - 1;
            if (spriteIndex < 0) spriteIndex = 0;

            BufferedImage hpSprite = hpSprites[spriteIndex];
            if (hpSprite != null) {
                g.drawImage(hpSprite, x + width / 2 - 25, y - 35, 50, 25, null);
                return;
            }
        }

        if (hp <= 0) return;

        int barWidth = width;
        int barHeight = 6;
        int barX = x;
        int barY = y - 12;

        g.setColor(new Color(40, 40, 40, 200));
        g.fillRect(barX, barY, barWidth, barHeight);

        float hpPercent = (float) hp / (float) maxHP;
        int fillWidth = (int) (barWidth * hpPercent);

        Color hpColor;
        if (hpPercent > 0.6f) {
            hpColor = new Color(46, 204, 113);
        } else if (hpPercent > 0.3f) {
            hpColor = new Color(241, 196, 15);
        } else {
            hpColor = new Color(231, 76, 60);
        }

        g.setColor(hpColor);
        g.fillRect(barX, barY, fillWidth, barHeight);

        g.setColor(new Color(200, 200, 200, 180));
        g.drawRect(barX, barY, barWidth, barHeight);

        if (type == EnemyType.BOSS) {
            g.setColor(Color.WHITE);
            g.setFont(g.getFont().deriveFont(10f));
            String hpText = hp + "/" + maxHP;
            int textWidth = g.getFontMetrics().stringWidth(hpText);
            g.drawString(hpText, barX + barWidth / 2 - textWidth / 2, barY - 2);
        }
    }

    public void takeDamage(int dmg) {
        hp -= dmg;
        if (hp <= 0) {
            hp = 0;
            isAlive = false;
        }
    }

    public boolean collidesWith(int px, int py, int pw, int ph) {
        return new Rectangle(x, y, width, height).intersects(new Rectangle(px, py, pw, ph));
    }

    public Rectangle getBounds() { return new Rectangle(x, y, width, height); }
    public boolean isAlive() { return isAlive; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getDamage() { return damage; }
    public EnemyType getType() { return type; }
    public int getHP() { return hp; }
    public int getMaxHP() { return maxHP; }
    public void setPosition(int x, int y) { this.x = x; this.y = y; }
    public boolean isProjectileActive() { return projectileActive; }
    public int getProjectileX() { return projectileX; }
    public int getProjectileY() { return projectileY; }

    public boolean checkProjectileHit(int playerX, int playerY, int playerWidth, int playerHeight) {
        if (!projectileActive) return false;

        Rectangle projectileBounds = new Rectangle(
            projectileX - PROJECTILE_SIZE / 2,
            projectileY - PROJECTILE_SIZE / 2,
            PROJECTILE_SIZE,
            PROJECTILE_SIZE
        );
        Rectangle playerBounds = new Rectangle(playerX, playerY, playerWidth, playerHeight);

        if (projectileBounds.intersects(playerBounds)) {
            projectileActive = false;
            return true;
        }
        return false;
    }
}