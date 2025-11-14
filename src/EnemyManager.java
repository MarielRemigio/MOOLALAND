import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class EnemyManager {
    private final List<Enemy> enemies;
    private boolean enemiesSpawned = false;
    private long lastCollisionTime = 0;
    private static final long COLLISION_COOLDOWN = 1000;

    private int currentLevel = 1;
    private int currentWave = 0;
    private boolean isMap2 = false;
    private boolean mapCleared = false;
    private Collision2 collision;

    public EnemyManager() {
        enemies = new ArrayList<>();
    }

    public void setCollision(Collision2 collision) {
        this.collision = collision;
        System.out.println("✅ Collision2 set in EnemyManager!");
        
        // Update collision for all existing enemies
        for (Enemy enemy : enemies) {
            enemy.setCollision(collision);
        }
    }

    // ------------------- Map 2 Cave System -------------------
    // Method to start Map2 cave system
    public void startMap2() {
        if (enemiesSpawned && isMap2) return; // Only prevent if already in Map2
        
        isMap2 = true;
        currentLevel = 1;
        currentWave = 0;
        mapCleared = false;
        enemiesSpawned = false; // Reset to allow spawning
        
        System.out.println("🏔️ Entered the cave! Prepare for battle!");
        spawnNextWave();
    }

    // Legacy method for backwards compatibility
    public void spawnMap2Enemies() {
        startMap2();
    }

    public void spawnNextWave() {
        if (!isMap2) return; // Only spawn on Map 2
        
        enemies.clear();
        currentWave++;
        enemiesSpawned = true;

        System.out.println("🔥 Cave Level " + currentLevel + " Wave " + currentWave);

        if (currentLevel == 1) {
            spawnLevel1Wave(currentWave);
        } else if (currentLevel == 2) {
            spawnLevel2Wave(currentWave);
        }
    }

    // LEVEL 1: 2 waves
    private void spawnLevel1Wave(int wave) {
        switch (wave) {
            case 1 -> {
                // Wave 1: 3 slimes, 2 mushrooms
                addSlime(545, 100);
                addSlime(620, 320);
                addSlime(960, 480);
                
                addMushroom(780, 128);
                addMushroom(760, 480);
                
                System.out.println("📍 Level 1 Wave 1: 3 Slimes + 2 Mushrooms");
            }
            case 2 -> {
                // Wave 2: 4 slimes, 3 mushrooms
                addSlime(545, 100);
                addSlime(620, 320);
                addSlime(960, 480);
                addSlime(960, 30);
                
                addMushroom(780, 128);
                addMushroom(760, 480);
                addMushroom(640, 385);
                
                System.out.println("📍 Level 1 Wave 2: 4 Slimes + 3 Mushrooms");
            }
            default -> {
                // Level 1 complete, advance to Level 2
                currentLevel = 2;
                currentWave = 0;
                System.out.println("✅ Level 1 Complete! Advancing to Level 2...");
                spawnNextWave();
            }
        }
    }

    // LEVEL 2: 3 waves + boss
    private void spawnLevel2Wave(int wave) {
        switch (wave) {
            case 1 -> {
                // Wave 1: 1 slime, 2 mushrooms
                addSlime(32, 100);
                
                addMushroom(95, 128);
                addMushroom(32, 480);
                
                System.out.println("📍 Level 2 Wave 1: 1 Slime + 2 Mushrooms");
            }
            case 2 -> {
                // Wave 2: 3 slimes, 3 mushrooms
                addSlime(450, 30);
                addSlime(380, 190);
                addSlime(32, 100);
                
                addMushroom(95, 128);
                addMushroom(32, 480);
                addMushroom(370, 32);
                
                System.out.println("📍 Level 2 Wave 2: 3 Slimes + 3 Mushrooms");
            }
            case 3 -> {
                // Wave 3: 5 slimes, 4 mushrooms
                addSlime(32, 100);
                addSlime(100, 320);
                addSlime(320, 480);
                addSlime(450, 30);
                addSlime(380, 190);
                
                addMushroom(95, 128);
                addMushroom(32, 480);
                addMushroom(370, 32);
                addMushroom(420, 290);
                
                System.out.println("📍 Level 2 Wave 3: 5 Slimes + 4 Mushrooms");
            }
            default -> {
                // Spawn Boss
                addBoss(150, 360);
                System.out.println("👑 BOSS FIGHT! Defeat the Goblin King!");
            }
        }
    }

    // Helper methods to add enemies with collision
    private void addSlime(int x, int y) {
        Enemy slime = new Enemy(Enemy.EnemyType.SLIME, x, y, collision);
        enemies.add(slime);
    }

    private void addMushroom(int x, int y) {
        Enemy mushroom = new Enemy(Enemy.EnemyType.MUSHROOM, x, y, collision);
        enemies.add(mushroom);
    }

    private void addBoss(int x, int y) {
        Enemy boss = new Enemy(Enemy.EnemyType.BOSS, x, y, collision);
        enemies.add(boss);
    }

    // ------------------- Update -------------------
    public void update(int playerX, int playerY, int playerWidth, int playerHeight, HealthBar playerHealth) {
        // Check if wave is complete
        if (enemies.isEmpty() && enemiesSpawned && isMap2) {
            if (isBossDefeated()) {
                mapCleared = true;
                System.out.println("🎉 Cave cleared! The teleporter is now active!");
            } else {
                // Spawn next wave
                spawnNextWave();
            }
            return;
        }

        // Update all enemies
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                enemy.update(playerX, playerY);
                
                // Check collision with player
                if (enemy.collidesWith(playerX, playerY, playerWidth, playerHeight)) {
                    handlePlayerCollision(enemy, playerHealth);
                }
                
                // Check mushroom projectile collision
                if (enemy.getType() == Enemy.EnemyType.MUSHROOM && 
                    enemy.checkProjectileHit(playerX, playerY, playerWidth, playerHeight)) {
                    handlePlayerCollision(enemy, playerHealth);
                }
            }
        }

        // Remove dead enemies
        enemies.removeIf(enemy -> !enemy.isAlive());
    }

    private void handlePlayerCollision(Enemy enemy, HealthBar playerHealth) {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastCollisionTime > COLLISION_COOLDOWN) {
            playerHealth.takeDamage(enemy.getDamage());
            System.out.println("💥 Hit by " + enemy.getType() + "! -" + enemy.getDamage() + " HP");
            lastCollisionTime = currentTime;
        }
    }

    // ------------------- Draw -------------------
    public void draw(Graphics g) {
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                enemy.draw(g);
            }
        }
        
        // Draw level and wave info in top-right corner
        if (isMap2 && enemiesSpawned) {
            drawLevelInfo(g);
        }
    }
    
    private void drawLevelInfo(Graphics g) {
        // Background panel
        int panelX = 10; // Left side
        int panelY = 10;
        int panelWidth = 190;
        int panelHeight = 80;
        
        // Semi-transparent dark background
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRoundRect(panelX, panelY, panelWidth, panelHeight, 10, 10);
        
        // Border
        g.setColor(new Color(255, 215, 0, 200)); // Gold border
        g.drawRoundRect(panelX, panelY, panelWidth, panelHeight, 10, 10);
        g.drawRoundRect(panelX + 1, panelY + 1, panelWidth - 2, panelHeight - 2, 10, 10);
        
        // Title
        g.setColor(new Color(255, 215, 0)); // Gold
        g.setFont(new Font("Arial", Font.BOLD, 16));
        String title = "🏔️ CAVE DUNGEON";
        int titleWidth = g.getFontMetrics().stringWidth(title);
        g.drawString(title, panelX + (panelWidth - titleWidth) / 2, panelY + 25);
        
        // Level info
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        String levelText = "Level " + currentLevel + " - Wave " + currentWave;
        int levelWidth = g.getFontMetrics().stringWidth(levelText);
        g.drawString(levelText, panelX + (panelWidth - levelWidth) / 2, panelY + 45);
        
        // Enemy count
        int aliveCount = getEnemyCount();
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        
        if (isBossActive()) {
            g.setColor(new Color(255, 50, 50)); // Red for boss
            String bossText = "👑 BOSS FIGHT!";
            int bossWidth = g.getFontMetrics().stringWidth(bossText);
            g.drawString(bossText, panelX + (panelWidth - bossWidth) / 2, panelY + 65);
        } else {
            g.setColor(new Color(255, 100, 100)); // Light red
            String enemyText = "Enemies: " + aliveCount;
            int enemyWidth = g.getFontMetrics().stringWidth(enemyText);
            g.drawString(enemyText, panelX + (panelWidth - enemyWidth) / 2, panelY + 65);
        }
    }
    
    private boolean isBossActive() {
        return getBoss() != null;
    }

    // ------------------- Player Attack -------------------
    public void checkPlayerAttack(int attackX, int attackY, int attackWidth, int attackHeight, int attackDamage) {
        for (Enemy enemy : enemies) {
            if (enemy.isAlive() &&
                attackX < enemy.getX() + enemy.getWidth() &&
                attackX + attackWidth > enemy.getX() &&
                attackY < enemy.getY() + enemy.getHeight() &&
                attackY + attackHeight > enemy.getY()) {

                enemy.takeDamage(attackDamage);
                System.out.println("⚔️ Hit " + enemy.getType() + "! HP: " + enemy.getHP() + "/" + enemy.getMaxHP());
                
                if (!enemy.isAlive()) {
                    System.out.println("💀 " + enemy.getType() + " defeated!");
                }
            }
        }
    }

    // ------------------- Getters -------------------
    public List<Enemy> getAliveEnemies() {
        List<Enemy> alive = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) alive.add(enemy);
        }
        return alive;
    }

 public int getEnemyCount() {
    int count = 0;
    for (Enemy enemy : enemies) {
        if (enemy.isAlive()) count++;
    }
    return count;
}

    public boolean allEnemiesDefeated() {
        return enemies.isEmpty() && enemiesSpawned;
    }

    public Enemy getBoss() {
        for (Enemy enemy : enemies) {
            if (enemy.isAlive() && enemy.getType() == Enemy.EnemyType.BOSS) {
                return enemy;
            }
        }
        return null;
    }

    public boolean isBossDefeated() {
        // Check if we've spawned the boss and it's now gone
        if (currentLevel == 2 && currentWave >= 4) {
            return getBoss() == null;
        }
        return false;
    }

    public boolean isMapCleared() {
        return mapCleared;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public int getCurrentWave() {
        return currentWave;
    }

    // ------------------- Reset -------------------
    public void clearEnemies() {
        enemies.clear();
        enemiesSpawned = false;
        currentWave = 0;
        currentLevel = 1;
        isMap2 = false;
        mapCleared = false;
        System.out.println("🧹 Enemy manager reset");
    }

    public void resetForNewMap() {
        enemies.clear();
        enemiesSpawned = false;
        currentWave = 0;
        currentLevel = 1;
        isMap2 = false;
        mapCleared = false;
    }
    
}