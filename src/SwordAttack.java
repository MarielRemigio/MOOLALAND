import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class SwordAttack {

    // Sword types enum
    public enum SwordType {
        DEFAULT, UNCOMMON, COMMON, RARE
    }
    
    private boolean isAttacking = false;
    private boolean swordEquipped = true;
    private int attackFrame = 0;
    private int cooldown = 0;
    private SwordType currentSword = SwordType.DEFAULT;

    private static final long FRAME_DURATION = 150; // milliseconds per frame (adjust for speed)
    private static final int TOTAL_FRAMES = 4;
    private static final int ATTACK_COOLDOWN = 1;

    private long attackStartTime = 0; // For time-based animation
    private String attackDirection = "right";

    // Individual BufferedImage variables for each sword animation frame
    // DEFAULT SWORD
    private BufferedImage defaultSwordRight1, defaultSwordRight2, defaultSwordRight3, defaultSwordRight4;
    private BufferedImage defaultSwordLeft1, defaultSwordLeft2, defaultSwordLeft3, defaultSwordLeft4;
    private BufferedImage defaultSwordUp1, defaultSwordUp2, defaultSwordUp3, defaultSwordUp4;
    private BufferedImage defaultSwordDown1, defaultSwordDown2, defaultSwordDown3, defaultSwordDown4;

    // UNCOMMON SWORD
    private BufferedImage uncommonSwordRight1, uncommonSwordRight2, uncommonSwordRight3, uncommonSwordRight4;
    private BufferedImage uncommonSwordLeft1, uncommonSwordLeft2, uncommonSwordLeft3, uncommonSwordLeft4;
    private BufferedImage uncommonSwordUp1, uncommonSwordUp2, uncommonSwordUp3, uncommonSwordUp4;
    private BufferedImage uncommonSwordDown1, uncommonSwordDown2, uncommonSwordDown3, uncommonSwordDown4;

    // COMMON SWORD
    private BufferedImage commonSwordRight1, commonSwordRight2, commonSwordRight3, commonSwordRight4;
    private BufferedImage commonSwordLeft1, commonSwordLeft2, commonSwordLeft3, commonSwordLeft4;
    private BufferedImage commonSwordUp1, commonSwordUp2, commonSwordUp3, commonSwordUp4;
    private BufferedImage commonSwordDown1, commonSwordDown2, commonSwordDown3, commonSwordDown4;

    // RARE SWORD
    private BufferedImage rareSwordRight1, rareSwordRight2, rareSwordRight3, rareSwordRight4;
    private BufferedImage rareSwordLeft1, rareSwordLeft2, rareSwordLeft3, rareSwordLeft4;
    private BufferedImage rareSwordUp1, rareSwordUp2, rareSwordUp3, rareSwordUp4;
    private BufferedImage rareSwordDown1, rareSwordDown2, rareSwordDown3, rareSwordDown4;

    public SwordAttack() {
        loadAllSwordSprites();
    }

    /**
     * Get damage based on current sword type
     */
    public int getDamage() {
        return switch (currentSword) {
            case DEFAULT -> 10;
            case COMMON -> 15;
            case UNCOMMON -> 25;
            case RARE -> 40;
            default -> 10;
        }; // Default sword damage
        // Common sword damage
        // Uncommon sword damage
        // Rare sword damage
        // Fallback to default damage
    }

    private void loadAllSwordSprites() {
        // Load all sword types
        loadSwordType(SwordType.DEFAULT);
        loadSwordType(SwordType.COMMON);
        loadSwordType(SwordType.UNCOMMON);
        loadSwordType(SwordType.RARE);
    }

    private void loadSwordType(SwordType type) {
        try {
            System.out.println("Loading " + type + " sword sprites");

            if (null != type) switch (type) {
                case DEFAULT -> {
                    defaultSwordRight1 = ImageIO.read(new File("src/sprite/defaultswordright1.png"));
                    defaultSwordRight2 = ImageIO.read(new File("src/sprite/defaultswordright2.png"));
                    defaultSwordRight3 = ImageIO.read(new File("src/sprite/defaultswordright3.png"));
                    defaultSwordRight4 = ImageIO.read(new File("src/sprite/defaultswordright4.png"));
                    defaultSwordLeft1 = ImageIO.read(new File("src/sprite/defaultswordleft1.png"));
                    defaultSwordLeft2 = ImageIO.read(new File("src/sprite/defaultswordleft2.png"));
                    defaultSwordLeft3 = ImageIO.read(new File("src/sprite/defaultswordleft3.png"));
                    defaultSwordLeft4 = ImageIO.read(new File("src/sprite/defaultswordleft4.png"));
                    defaultSwordUp1 = ImageIO.read(new File("src/sprite/defaultswordup1.png"));
                    defaultSwordUp2 = ImageIO.read(new File("src/sprite/defaultswordup2.png"));
                    defaultSwordUp3 = ImageIO.read(new File("src/sprite/defaultswordup3.png"));
                    defaultSwordUp4 = ImageIO.read(new File("src/sprite/defaultswordup4.png"));
                    defaultSwordDown1 = ImageIO.read(new File("src/sprite/defaultsworddown1.png"));
                    defaultSwordDown2 = ImageIO.read(new File("src/sprite/defaultsworddown2.png"));
                    defaultSwordDown3 = ImageIO.read(new File("src/sprite/defaultsworddown3.png"));
                    defaultSwordDown4 = ImageIO.read(new File("src/sprite/defaultsworddown4.png"));
                }
                case UNCOMMON -> {
                    uncommonSwordRight1 = ImageIO.read(new File("src/sprite/uncommonswordright1.png"));
                    uncommonSwordRight2 = ImageIO.read(new File("src/sprite/uncommonswordright2.png"));
                    uncommonSwordRight3 = ImageIO.read(new File("src/sprite/uncommonswordright3.png"));
                    uncommonSwordRight4 = ImageIO.read(new File("src/sprite/uncommonswordright4.png"));
                    uncommonSwordLeft1 = ImageIO.read(new File("src/sprite/uncommonswordleft1.png"));
                    uncommonSwordLeft2 = ImageIO.read(new File("src/sprite/uncommonswordleft2.png"));
                    uncommonSwordLeft3 = ImageIO.read(new File("src/sprite/uncommonswordleft3.png"));
                    uncommonSwordLeft4 = ImageIO.read(new File("src/sprite/uncommonswordleft4.png"));
                    uncommonSwordUp1 = ImageIO.read(new File("src/sprite/uncommonswordup1.png"));
                    uncommonSwordUp2 = ImageIO.read(new File("src/sprite/uncommonswordup2.png"));
                    uncommonSwordUp3 = ImageIO.read(new File("src/sprite/uncommonswordup3.png"));
                    uncommonSwordUp4 = ImageIO.read(new File("src/sprite/uncommonswordup4.png"));
                    uncommonSwordDown1 = ImageIO.read(new File("src/sprite/uncommonsworddown1.png"));
                    uncommonSwordDown2 = ImageIO.read(new File("src/sprite/uncommonsworddown2.png"));
                    uncommonSwordDown3 = ImageIO.read(new File("src/sprite/uncommonsworddown3.png"));
                    uncommonSwordDown4 = ImageIO.read(new File("src/sprite/uncommonsworddown4.png"));
                }
                case COMMON -> {
                    commonSwordRight1 = ImageIO.read(new File("src/sprite/commonswordright1.png"));
                    commonSwordRight2 = ImageIO.read(new File("src/sprite/commonswordright2.png"));
                    commonSwordRight3 = ImageIO.read(new File("src/sprite/commonswordright3.png"));
                    commonSwordRight4 = ImageIO.read(new File("src/sprite/commonswordright4.png"));
                    commonSwordLeft1 = ImageIO.read(new File("src/sprite/commonswordleft1.png"));
                    commonSwordLeft2 = ImageIO.read(new File("src/sprite/commonswordleft2.png"));
                    commonSwordLeft3 = ImageIO.read(new File("src/sprite/commonswordleft3.png"));
                    commonSwordLeft4 = ImageIO.read(new File("src/sprite/commonswordleft4.png"));
                    commonSwordUp1 = ImageIO.read(new File("src/sprite/commonswordup1.png"));
                    commonSwordUp2 = ImageIO.read(new File("src/sprite/commonswordup2.png"));
                    commonSwordUp3 = ImageIO.read(new File("src/sprite/commonswordup3.png"));
                    commonSwordUp4 = ImageIO.read(new File("src/sprite/commonswordup4.png"));
                    commonSwordDown1 = ImageIO.read(new File("src/sprite/commonsworddown1.png"));
                    commonSwordDown2 = ImageIO.read(new File("src/sprite/commonsworddown2.png"));
                    commonSwordDown3 = ImageIO.read(new File("src/sprite/commonsworddown3.png"));
                    commonSwordDown4 = ImageIO.read(new File("src/sprite/commonsworddown4.png"));
                }
                case RARE -> {
                    rareSwordRight1 = ImageIO.read(new File("src/sprite/rareswordright1.png"));
                    rareSwordRight2 = ImageIO.read(new File("src/sprite/rareswordright2.png"));
                    rareSwordRight3 = ImageIO.read(new File("src/sprite/rareswordright3.png"));
                    rareSwordRight4 = ImageIO.read(new File("src/sprite/rareswordright4.png"));
                    rareSwordLeft1 = ImageIO.read(new File("src/sprite/rareswordleft1.png"));
                    rareSwordLeft2 = ImageIO.read(new File("src/sprite/rareswordleft2.png"));
                    rareSwordLeft3 = ImageIO.read(new File("src/sprite/rareswordleft3.png"));
                    rareSwordLeft4 = ImageIO.read(new File("src/sprite/rareswordleft4.png"));
                    rareSwordUp1 = ImageIO.read(new File("src/sprite/rareswordup1.png"));
                    rareSwordUp2 = ImageIO.read(new File("src/sprite/rareswordup2.png"));
                    rareSwordUp3 = ImageIO.read(new File("src/sprite/rareswordup3.png"));
                    rareSwordUp4 = ImageIO.read(new File("src/sprite/rareswordup4.png"));
                    rareSwordDown1 = ImageIO.read(new File("src/sprite/raresworddown1.png"));
                    rareSwordDown2 = ImageIO.read(new File("src/sprite/raresworddown2.png"));
                    rareSwordDown3 = ImageIO.read(new File("src/sprite/raresworddown3.png"));
                    rareSwordDown4 = ImageIO.read(new File("src/sprite/raresworddown4.png"));
                }
                default -> {
                }
            }

            System.out.println("✅ " + type + " sword sprites loaded successfully!");
        } catch (IOException e) {
            System.err.println("❌ ERROR loading " + type + " sword sprites: " + e.getMessage());
        }
    }

    public void setSwordType(SwordType type) {
        this.currentSword = type;
        System.out.println("Sword changed to: " + type + " (Damage: " + getDamage() + ")");
    }

    public SwordType getCurrentSword() {
        return currentSword;
    }

    public void startAttack(String direction) {
        if (swordEquipped && cooldown == 0) {
            isAttacking = true;
            attackDirection = direction;
            attackFrame = 0;
            attackStartTime = System.currentTimeMillis(); // Start timing
            System.out.println("🗡️ Attack started! Damage: " + getDamage());
        }
    }

    public void update() {
        if (cooldown > 0) cooldown--;

        if (isAttacking) {
            long elapsed = System.currentTimeMillis() - attackStartTime;
            attackFrame = (int) (elapsed / FRAME_DURATION);
            if (attackFrame >= TOTAL_FRAMES) {
                isAttacking = false;
                attackFrame = 0;
                cooldown = ATTACK_COOLDOWN;
            }
        }
    }

    public void draw(Graphics2D g, int x, int y, int w, int h) {
        if (!isAttacking) return;

        BufferedImage currentFrame = getCurrentFrame();
        if (currentFrame != null) {
            int drawX = x;
            int drawY = y;

            switch (attackDirection) {
                case "up" -> drawY -= 10;
                case "down" -> drawY += 5;
                case "left" -> drawX -= 8;
                case "right" -> drawX += 8;
            }

            g.drawImage(currentFrame, drawX, drawY, w, h, null);
        }
    }

    private BufferedImage getCurrentFrame() {
        try {
            if (null != currentSword) 
            switch (currentSword) {
                case DEFAULT -> {
                    switch (attackDirection) {
                        case "right" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return defaultSwordRight1;
                                }
                                case 1 -> {
                                    return defaultSwordRight2;
                                }
                                case 2 -> {
                                    return defaultSwordRight3;
                                }
                                case 3 -> {
                                    return defaultSwordRight4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "left" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return defaultSwordLeft1;
                                }
                                case 1 -> {
                                    return defaultSwordLeft2;
                                }
                                case 2 -> {
                                    return defaultSwordLeft3;
                                }
                                case 3 -> {
                                    return defaultSwordLeft4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "up" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return defaultSwordUp1;
                                }
                                case 1 -> {
                                    return defaultSwordUp2;
                                }
                                case 2 -> {
                                    return defaultSwordUp3;
                                }
                                case 3 -> {
                                    return defaultSwordUp4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "down" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return defaultSwordDown1;
                                }
                                case 1 -> {
                                    return defaultSwordDown2;
                                }
                                case 2 -> {
                                    return defaultSwordDown3;
                                }
                                case 3 -> {
                                    return defaultSwordDown4;
                                }
                                default -> {
                                }
                            }
                        }
                        default -> {
                        }
                    }
                }


                case UNCOMMON -> {
                    switch (attackDirection) {
                        case "right" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return uncommonSwordRight1;
                                }
                                case 1 -> {
                                    return uncommonSwordRight2;
                                }
                                case 2 -> {
                                    return uncommonSwordRight3;
                                }
                                case 3 -> {
                                    return uncommonSwordRight4;
                                }
                                default -> {
                                }
                            }   }
                        
                        case "left" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return uncommonSwordLeft1;
                                }
                                case 1 -> {
                                    return uncommonSwordLeft2;
                                }
                                case 2 -> {
                                    return uncommonSwordLeft3;
                                }
                                case 3 -> {
                                    return uncommonSwordLeft4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "up" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return uncommonSwordUp1;
                                }
                                case 1 -> {
                                    return uncommonSwordUp2;
                                }
                                case 2 -> {
                                    return uncommonSwordUp3;
                                }
                                case 3 -> {
                                    return uncommonSwordUp4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "down" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return uncommonSwordDown1;
                                }
                                case 1 -> {
                                    return uncommonSwordDown2;
                                }
                                case 2 -> {
                                    return uncommonSwordDown3;
                                }
                                case 3 -> {
                                    return uncommonSwordDown4;
                                }
                                default -> {
                                }
                            }
                        }
                        default -> {
                        }
                    }
                }


                case COMMON -> {
                    switch (attackDirection) {
                        case "right" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return commonSwordRight1;
                                }
                                case 1 -> {
                                    return commonSwordRight2;
                                }
                                case 2 -> {
                                    return commonSwordRight3;
                                }
                                case 3 -> {
                                    return commonSwordRight4;
                                }
                                default -> {
                                }
                            }   }
                        
                        case "left" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return commonSwordLeft1;
                                }
                                case 1 -> {
                                    return commonSwordLeft2;
                                }
                                case 2 -> {
                                    return commonSwordLeft3;
                                }
                                case 3 -> {
                                    return commonSwordLeft4;
                                }
                                default -> {
                                }
                            }   }
                        
                        case "up" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return commonSwordUp1;
                                }
                                case 1 -> {
                                    return commonSwordUp2;
                                }
                                case 2 -> {
                                    return commonSwordUp3;
                                }
                                case 3 -> {
                                    return commonSwordUp4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "down" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return commonSwordDown1;
                                }
                                case 1 -> {
                                    return commonSwordDown2;
                                }
                                case 2 -> {
                                    return commonSwordDown3;
                                }
                                case 3 -> {
                                    return commonSwordDown4;
                                }
                                default -> {
                                }
                            }
                        }
                        default -> {
                        }
                    }
                }


                case RARE -> {
                    switch (attackDirection) {
                        case "right" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return rareSwordRight1;
                                }
                                case 1 -> {
                                    return rareSwordRight2;
                                }
                                case 2 -> {
                                    return rareSwordRight3;
                                }
                                case 3 -> {
                                    return rareSwordRight4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "left" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return rareSwordLeft1;
                                }
                                case 1 -> {
                                    return rareSwordLeft2;
                                }
                                case 2 -> {
                                    return rareSwordLeft3;
                                }
                                case 3 -> {
                                    return rareSwordLeft4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "up" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return rareSwordUp1;
                                }
                                case 1 -> {
                                    return rareSwordUp2;
                                }
                                case 2 -> {
                                    return rareSwordUp3;
                                }
                                case 3 -> {
                                    return rareSwordUp4;
                                }
                                default -> {
                                }
                            }
                        }
                        case "down" -> {
                            switch (attackFrame) {
                                case 0 -> {
                                    return rareSwordDown1;
                                }
                                case 1 -> {
                                    return rareSwordDown2;
                                }
                                case 2 -> {
                                    return rareSwordDown3;
                                }
                                case 3 -> {
                                    return rareSwordDown4;
                                }
                                default -> {
                                }
                            }
                        }
                        default -> {
                        }
                    }
                }


                default -> {
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting current frame: " + e.getMessage());
        }
        return null;
    }

    public boolean isAttacking() {
        return isAttacking;
    }

    public void setSwordEquipped(boolean equipped) {
        this.swordEquipped = equipped;
    }

    public boolean isSwordEquipped() {
        return swordEquipped;
    }

    public Rectangle getAttackHitbox(int playerX, int playerY, int playerWidth, int playerHeight) {
        if (!isAttacking) return null;

        int hitboxWidth = 40;
        int hitboxHeight = 40;
        int hitboxX = playerX;
        int hitboxY = playerY;

        switch (attackDirection) {
            case "right" -> {
                hitboxX = playerX + playerWidth;
                hitboxY = playerY + (playerHeight / 2) - (hitboxHeight / 2);
            }
            case "left" -> {
                hitboxX = playerX - hitboxWidth;
                hitboxY = playerY + (playerHeight / 2) - (hitboxHeight / 2);
            }
            case "up" -> {
                hitboxX = playerX + (playerWidth / 2) - (hitboxWidth / 2);
                hitboxY = playerY - hitboxHeight;
            }
            case "down" -> {
                hitboxX = playerX + (playerWidth / 2) - (hitboxWidth / 2);
                hitboxY = playerY + playerHeight;
            }
        }

        return new Rectangle(hitboxX, hitboxY, hitboxWidth, hitboxHeight);
    }
}