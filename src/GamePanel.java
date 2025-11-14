import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class GamePanel extends JPanel {
    private static final int WIDTH = 1024;
    private static final int HEIGHT = 544;
    private static final int PLAYER_WIDTH = 50;
    private static final int PLAYER_HEIGHT = 50;

    // RESPAWN CONFIGURATION
    private static final int RESPAWN_X = 256;
    private static final int RESPAWN_Y = 100;
    
    // COLLISION SYSTEMS - SEPARATE FOR EACH MAP
    private Collision map1Collision;     // Surface collision
    private Collision2 map2Collision;    // Cave collision
    
    // GAME STATE
    public enum GameState {
        SWORD_SELECTION,
        PLAYING,
        PAUSED,
        GAME_OVER
    }
    
    private GameState gameState = GameState.PLAYING;
    private SwordSelectionMenu swordMenu;
    private boolean showSwordSelection = false;
    
    private SwordAttack attackSword;
    private int x = 256, y = 100;
    private int speed = 21;
    private int whatframe = 0;
    
    private String playerDirection = "down";

    private BufferedImage left1, left2, left3;
    private BufferedImage right1, right2, right3;
    private BufferedImage up1, up2, up3;
    private BufferedImage down1, down2, down3;
    
    private BufferedImage defaultHoeAnimation1, defaultHoeAnimation2, defaultHoeAnimation3;
    private BufferedImage defaultShovelAnimation1, defaultShovelAnimation2, defaultShovelAnimation3;
    private BufferedImage commonShovelAnimation1, commonShovelAnimation2, commonShovelAnimation3;
    private BufferedImage commonHoeAnimation1, commonHoeAnimation2, commonHoeAnimation3;
    private BufferedImage uncommonShovelAnimation1, uncommonShovelAnimation2, uncommonShovelAnimation3;
    private BufferedImage uncommonHoeAnimation1, uncommonHoeAnimation2, uncommonHoeAnimation3;
    private BufferedImage RareShovelAnimation1, RareShovelAnimation2, RareShovelAnimation3;
    private BufferedImage RareHoeAnimation1, RareHoeAnimation2, RareHoeAnimation3;
   
    private Image currentImage;

    // Map system
    private Map1 map1;
    private Map2 map2;
    private final UI ui;
    private boolean isOnMap1 = true;
    
    private AnimationManager animationManager;
    private Farm farm;
    
    // Inventory system
    private Inventory inventory;
    private Items items;
    
    // Game loop timer
    private final Timer gameTimer;
    
    // Teleport cooldown
    private long lastTeleportTime = 0;
    private static final long TELEPORT_COOLDOWN = 1000;

    private HealthBar healthBar;
    private EnemyManager enemyManager;

    // Death screen
    private boolean showDeathScreen = false;
    private long deathScreenStartTime = 0;
    private static final long DEATH_SCREEN_DURATION = 2000;

    // Debug mode for collision visualization
    private boolean debugMode = false;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.WHITE);

        // Initialize sword selection menu
        swordMenu = new SwordSelectionMenu();
        attackSword = new SwordAttack();
        inventory = new Inventory();
        map1 = new Map1();
        map2 = new Map2();
        ui = new UI();

        // Initialize collision systems
        map1Collision = new Collision();
        map2Collision = new Collision2();
        
        System.out.println("\n=== MAP1 COLLISION INITIALIZED ===");
        System.out.println("Total collision boxes: " + map1Collision.getWalls().size());
        
        System.out.println("\n=== MAP2 COLLISION INITIALIZED ===");
        map2Collision.printCollisionInfo();

        animationManager = new AnimationManager(this);
                
        // Initialize systems
        items = new Items();
        healthBar = new HealthBar();
        enemyManager = new EnemyManager(); // Pass collision to enemies

        // Initialize farm WITHOUT AnimationManager parameter
        farm = new Farm(items, inventory);
       
        // Add some starting items
        initializeStartingInventory();

        loadSprites();
        currentImage = down2;
        
        KeyHandler keyH = new KeyHandler(this);
        this.setFocusable(true);
        this.addKeyListener(keyH);
        
        // Add mouse handlers
        MouseHandler mouseH = new MouseHandler(this);
        this.addMouseListener(mouseH);
        
        // Separate handler for inventory clicks
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (gameState == GameState.PLAYING) {
                    inventory.handleClick(e.getX(), e.getY());
                    repaint();
                    ui.handleClick(e.getX(), e.getY());
                    repaint();
                }
            }
        });
        
        // Start game loop
        gameTimer = new Timer(100, e -> {
            if (showSwordSelection) {
                repaint();
                return;
            }
            
            if (gameState != GameState.PLAYING) {
                repaint();
                return;
            }

            // Update sword attack animation (only on Map2)
            if (!isOnMap1) {
                attackSword.update();
            }

            checkPlayerDeath();

            // Only update farm on Map1
            if (isOnMap1) {
                farm.update(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
                
                // Auto-trigger animations when conditions are met
                if (farm.needsHoeAnimation() && !animationManager.isAnimating()) {
                    startPlantingAnimation();
                }
                if (farm.needsShovelAnimation() && !animationManager.isAnimating()) {
                    startHarvestingAnimation();
                }
            } else {
                // Update enemies on Map2
                enemyManager.update(x, y, PLAYER_WIDTH, PLAYER_HEIGHT, healthBar);
            }
            
            // Check for teleport triggers
            checkTeleportZones();
            
            repaint();
        });
        gameTimer.start();
    }

    /**
     * Toggle debug mode to visualize collision boxes
     */
    public void toggleDebugMode() {
        debugMode = !debugMode;
        System.out.println("Debug mode: " + (debugMode ? "ON" : "OFF"));
        repaint();
    }

    /**
     * Handle sword selection key input
     */
    public void handleSwordSelectionInput(java.awt.event.KeyEvent e) {
        if (!showSwordSelection) return;

        System.out.println("🔑 Key pressed during selection: " + e.getKeyCode());
        
        swordMenu.handleInput(e);
        
        // Check if selection is complete
        if (swordMenu.isSelectionComplete()) {
            SwordAttack.SwordType selected = swordMenu.getSelectedSword();
            attackSword.setSwordType(selected);
            showSwordSelection = false;
            System.out.println("🎮 Sword selected: " + selected);
            System.out.println("💪 Sword damage: " + attackSword.getDamage());
        }
        
        repaint();
    }
    
    /**
     * Check if sword selection is currently active
     */
    public boolean isSwordSelectionActive() {
        return showSwordSelection;
    }

    /**
     * Check if player is dead and handle respawn
     */
    private void checkPlayerDeath() {
        if (healthBar.isDead() && !showDeathScreen) {
            showDeathScreen = true;
            deathScreenStartTime = System.currentTimeMillis();
            System.out.println("💀 PLAYER DIED! Showing death screen...");
        }
        
        if (showDeathScreen) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - deathScreenStartTime >= DEATH_SCREEN_DURATION) {
                showDeathScreen = false;
                
                if (!isOnMap1) {
                    isOnMap1 = true;
                    enemyManager.clearEnemies();
                    System.out.println("🔙 Returned to Map1 due to death");
                }
                
                x = RESPAWN_X;
                y = RESPAWN_Y;
                healthBar.resetHP();
                
                System.out.println("✨ Respawned at Map1 spawn point (" + RESPAWN_X + ", " + RESPAWN_Y + ")");
            }
        }
    }

    /**
     * Draw death screen overlay
     */
    private void drawDeathScreen(Graphics g) {
        if (showDeathScreen) {
            g.setColor(new Color(139, 0, 0, 180));
            g.fillRect(0, 0, WIDTH, HEIGHT);
            
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 60));
            String deathText = "YOU DIED";
            int textWidth = g.getFontMetrics().stringWidth(deathText);
            g.drawString(deathText, (WIDTH - textWidth) / 2, HEIGHT / 2 - 30);
            
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            String respawnText = "Respawning...";
            int respawnWidth = g.getFontMetrics().stringWidth(respawnText);
            g.drawString(respawnText, (WIDTH - respawnWidth) / 2, HEIGHT / 2 + 30);
        }
    }

    /**
     * Draw enemy counter on Map2
     */
    private void drawEnemyCounter(Graphics g) {
        if (enemyManager.getBoss() != null) {
            g.setColor(Color.ORANGE);
            g.drawString("BOSS ALIVE", 20, 95);
        }
        
        if (enemyManager.allEnemiesDefeated()) {
            g.setColor(new Color(255, 215, 0));
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("ALL ENEMIES DEFEATED!", 300, 50);
        }
    }
    
    /**
     * Check if player is on teleport zones
     */
    private void checkTeleportZones() {
        long currentTime = System.currentTimeMillis();
        
        if (currentTime - lastTeleportTime < TELEPORT_COOLDOWN) {
            return;
        }
        
        int playerCenterX = x + PLAYER_WIDTH / 2;
        int playerCenterY = y + PLAYER_HEIGHT / 2;
        
        if (isOnMap1) {
            Rectangle caveFloor1 = new Rectangle(928, 496, 32, 32);
            Rectangle caveFloor2 = new Rectangle(928, 528, 32, 32);
            
            if (caveFloor1.contains(playerCenterX, playerCenterY) || 
                caveFloor2.contains(playerCenterX, playerCenterY)) {
                teleportToMap2();
                lastTeleportTime = currentTime;
                System.out.println("🚪 Teleported to Map2 (Cave)");
            }
        } else {
            Rectangle ladderExit = new Rectangle(64, 512, 32, 32);
            
            if (ladderExit.contains(playerCenterX, playerCenterY)) {
                teleportToMap1();
                lastTeleportTime = currentTime;
                System.out.println("🚪 Teleported back to Map1 (Surface)");
            }
        }
    }
    
    /**
     * Teleport from Map1 to Map2
     */
    private void teleportToMap2() {
        isOnMap1 = false;
        x = 864;
        y = 0;
        
        // ALWAYS show sword selection when entering Map2
        showSwordSelection = true;
        swordMenu.reset();
        System.out.println("🗡️ Choose your sword before entering combat!");
        
        enemyManager.spawnMap2Enemies();
        System.out.println("✅ Now on Map2 - Cave collision active");
    }
    
    /**
     * Teleport from Map2 to Map1
     */
    private void teleportToMap1() {
        isOnMap1 = true;
        x = 928;
        y = 460;
        System.out.println("✅ Now on Map1 - Surface collision active");
    }
    
    /**
     * Give player some starting items
     */
    private void initializeStartingInventory() {
        inventory.addItem(items.getCarrotSeed(), 10);
        inventory.addItem(items.getTomatoSeed(), 10);
        inventory.addItem(items.getWheatSeed(), 10);

        inventory.addItem(items.getHpPotion(), 5);
        inventory.addItem(items.getHungerPotion(), 5);
        inventory.addItem(items.getCommonHoe(), 1);
        inventory.addItem(items.getCommonShovel(), 1);
        inventory.addItem(items.getUncommonHoe(), 1);
        inventory.addItem(items.getUncommonShovel(), 1);
        inventory.addItem(items.getRareHoe(), 1);
        inventory.addItem(items.getRareShovel(), 1);
        inventory.addItem(items.getDefaultHoe(), 1);
        inventory.addItem(items.getDefaultShovel(), 1);
        inventory.addItem(items.getDefaultSword(), 1);

        inventory.addItem(items.getCommonSword(), 1);
        inventory.addItem(items.getUncommonSword(), 1);
        inventory.addItem(items.getRareSword(), 1);
        
        System.out.println("✅ Starting inventory initialized!");
    }

    private void loadSprites() {
        try {
            left1 = ImageIO.read(new File("src/sprite/CHAR_BOYlEFT.png"));
            left2 = ImageIO.read(new File("src/sprite/LEFTWALKBOY.png"));
            left3 = ImageIO.read(new File("src/sprite/LEFTWALKBOY.png"));

            right1 = ImageIO.read(new File("src/sprite/CHAR_BOYRIGHT.png"));
            right2 = ImageIO.read(new File("src/sprite/RIGHTWALKBOY.png"));
            right3 = ImageIO.read(new File("src/sprite/RIGHTWALKBOY.png"));

            up1 = ImageIO.read(new File("src/sprite/CHAR_BOYBWALK1.png"));
            up2 = ImageIO.read(new File("src/sprite/CHAR_BOYback.png"));
            up3 = ImageIO.read(new File("src/sprite/CHAR_BOYBWALK2.png"));

            down1 = ImageIO.read(new File("src/sprite/CHAR_BOYWALK.png"));
            down2 = ImageIO.read(new File("src/sprite/CHAR_BOY.png"));
            down3 = ImageIO.read(new File("src/sprite/CHAR_BOYWALKI.png"));
            
            // DEFAULT
            defaultHoeAnimation1 = ImageIO.read(new File("src/sprite/HOE ANIMAION1.png"));
            defaultHoeAnimation2 = ImageIO.read(new File("src/sprite/HOE ANIMAION2.png"));
            defaultHoeAnimation3 = ImageIO.read(new File("src/sprite/HOE ANIMAION3.png"));
            
            defaultShovelAnimation1 = ImageIO.read(new File("src/sprite/SHOVELING1.png"));
            defaultShovelAnimation2 = ImageIO.read(new File("src/sprite/SHOVELING2.png"));
            defaultShovelAnimation3 = ImageIO.read(new File("src/sprite/SHOVELING3.png"));

            // COMMON
            commonHoeAnimation1 = ImageIO.read(new File("src/sprite/commonHOEanimation1.png"));
            commonHoeAnimation2 = ImageIO.read(new File("src/sprite/commonHOEanimation2.png"));
            commonHoeAnimation3 = ImageIO.read(new File("src/sprite/commonHOEanimation3.png"));
            
            commonShovelAnimation1 = ImageIO.read(new File("src/sprite/commonSHOVELanimation1.png"));
            commonShovelAnimation2 = ImageIO.read(new File("src/sprite/commonSHOVELanimation2.png"));
            commonShovelAnimation3 = ImageIO.read(new File("src/sprite/commonSHOVELanimation3.png"));

            // UNCOMMON
            uncommonHoeAnimation1 = ImageIO.read(new File("src/sprite/uncommonHoeanimation1.png"));
            uncommonHoeAnimation2 = ImageIO.read(new File("src/sprite/uncommonHoeanimation2.png"));
            uncommonHoeAnimation3 = ImageIO.read(new File("src/sprite/uncommonHoeanimation3.png"));
            
            uncommonShovelAnimation1 = ImageIO.read(new File("src/sprite/uncommonSHOVELanimation1.png"));
            uncommonShovelAnimation2 = ImageIO.read(new File("src/sprite/uncommonSHOVELanimation2.png"));
            uncommonShovelAnimation3 = ImageIO.read(new File("src/sprite/uncommonSHOVELanimation3.png"));

            // RARE
            RareHoeAnimation1 = ImageIO.read(new File("src/sprite/RAREHoeanimation1.png"));
            RareHoeAnimation2 = ImageIO.read(new File("src/sprite/RAREHoeanimation2.png"));
            RareHoeAnimation3 = ImageIO.read(new File("src/sprite/RAREHoeanimation3.png"));
            
            RareShovelAnimation1 = ImageIO.read(new File("src/sprite/RARESHOVELanimation1.png"));
            RareShovelAnimation2 = ImageIO.read(new File("src/sprite/RARESHOVELanimation2.png"));
            RareShovelAnimation3 = ImageIO.read(new File("src/sprite/RARESHOVELanimation3.png"));
            
            System.out.println("✅ Player sprites loaded!");
        } catch (IOException e) {
            System.err.println("❌ Error loading sprites: " + e.getMessage());
        }
    }

    // ===== MOVEMENT METHODS WITH COLLISION =====
    
    public void moveRight() {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        if (animationManager.isAnimating()) return;
        if (!isOnMap1 && attackSword.isAttacking()) return;
        
        // Block movement during farming animations
        if (isOnMap1 && (farm.getPlantingState() == Farm.PlantingState.PLANTING_ANIMATION ||
            farm.getHarvestingState() == Farm.HarvestingState.HARVESTING_ANIMATION)) {
            return;
        }
        
        playerDirection = "right";
        int newX = x + speed;
        
        if (isOnMap1) {
            Point validPos = map1Collision.resolveMovement(x, y, newX, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            x = validPos.x;
        } else {
            Point validPos = map2Collision.getValidPosition(x, y, newX, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            x = validPos.x;
        }
        
        animateRight();
        repaint();
    }

    public void moveLeft() {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        if (animationManager.isAnimating()) return;
        if (!isOnMap1 && attackSword.isAttacking()) return;
        
        if (isOnMap1 && (farm.getPlantingState() == Farm.PlantingState.PLANTING_ANIMATION ||
            farm.getHarvestingState() == Farm.HarvestingState.HARVESTING_ANIMATION)) {
            return;
        }
        
        playerDirection = "left";
        int newX = x - speed;
        
        if (isOnMap1) {
            Point validPos = map1Collision.resolveMovement(x, y, newX, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            x = validPos.x;
        } else {
            Point validPos = map2Collision.getValidPosition(x, y, newX, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            x = validPos.x;
        }
        
        animateLeft();
        repaint();
    }

    public void moveUp() {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        if (animationManager.isAnimating()) return;
        if (!isOnMap1 && attackSword.isAttacking()) return;
        
        if (isOnMap1 && (farm.getPlantingState() == Farm.PlantingState.PLANTING_ANIMATION ||
            farm.getHarvestingState() == Farm.HarvestingState.HARVESTING_ANIMATION)) {
            return;
        }
        
        playerDirection = "up";
        int newY = y - speed;
        
        if (isOnMap1) {
            Point validPos = map1Collision.resolveMovement(x, y, x, newY, PLAYER_WIDTH, PLAYER_HEIGHT);
            y = validPos.y;
        } else {
            Point validPos = map2Collision.getValidPosition(x, y, x, newY, PLAYER_WIDTH, PLAYER_HEIGHT);
            y = validPos.y;
        }
        
        animateUp();
        repaint();
    }

    public void moveDown() {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        if (animationManager.isAnimating()) return;
        if (!isOnMap1 && attackSword.isAttacking()) return;
        
        if (isOnMap1 && (farm.getPlantingState() == Farm.PlantingState.PLANTING_ANIMATION ||
            farm.getHarvestingState() == Farm.HarvestingState.HARVESTING_ANIMATION)) {
            return;
        }
        
        playerDirection = "down";
        int newY = y + speed;
        
        if (isOnMap1) {
            Point validPos = map1Collision.resolveMovement(x, y, x, newY, PLAYER_WIDTH, PLAYER_HEIGHT);
            y = validPos.y;
        } else {
            Point validPos = map2Collision.getValidPosition(x, y, x, newY, PLAYER_WIDTH, PLAYER_HEIGHT);
            y = validPos.y;
        }
        
        animateDown();
        repaint();
    }

    public HealthBar getHealthBar() {
        return healthBar;
    }

    /**
     * Handle E key press - initiate planting (only on Map1)
     */
    public void handleEKeyPress() {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        if (!isOnMap1) return;
        
        // Don't allow E press during animations
        if (animationManager.isAnimating()) return;
        
        farm.handleEKeyPress(x, y);
        repaint();
    }

    /**
     * Player attacks enemies with sword animation (ONLY ON MAP2)
     */
    public void attackEnemies() {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        
        if (isOnMap1) {
            System.out.println("⚠️ Sword attacks are disabled on Map1!");
            return;
        }
        
        System.out.println("⚔️ attackEnemies() called - Direction: " + playerDirection);
        
        attackSword.startAttack(playerDirection);
        
        int attackX = x;
        int attackY = y;
        int attackWidth = PLAYER_WIDTH + 30;
        int attackHeight = PLAYER_HEIGHT + 30;
        
        switch (playerDirection) {
            case "up" -> attackY -= 30;
            case "down" -> attackY += 30;
            case "left" -> attackX -= 30;
            case "right" -> attackX += 30;
        }
        
        int attackDamage = attackSword.getDamage();
        System.out.println("💥 Attacking with " + attackDamage + " damage!");
        enemyManager.checkPlayerAttack(attackX, attackY, attackWidth, attackHeight, attackDamage);
    }

    /**
     * Public method for MouseHandler to trigger sword attack
     */
    public void swordAttack() {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        
        if (isOnMap1) {
            System.out.println("⚠️ Sword attacks are disabled on Map1!");
            return;
        }
        
        System.out.println("🗡️ swordAttack() called from MouseHandler");
        attackEnemies();
        repaint();
    }

    /**
     * Handle seed selection (1, 2, 3 keys) - only on Map1
     */
    public void selectSeed(Farm.CropType seedType) {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        if (!isOnMap1) return;
        
        // Only process if showing seed menu
        if (!farm.isShowingSeedMenu()) {
            System.out.println("⚠️ Seed menu is not open!");
            return;
        }
        
        farm.selectSeed(seedType, x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
        repaint();
    }
    
    /**
     * Handle R key press - initiate harvesting (only on Map1)
     */
    public void handleRKeyPress() {
        if (gameState != GameState.PLAYING || showSwordSelection) return;
        if (!isOnMap1) return;
        
        // Don't allow R press during animations
        if (animationManager.isAnimating()) return;
        
        farm.handleRKeyPress(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
        repaint();
    }
    
    /**
     * Start planting animation
     */
    private void startPlantingAnimation() {
        BufferedImage selectedHoe = farm.getSelectedHoe();
        BufferedImage frame1, frame2, frame3;
        
        // Choose animation based on selected hoe
        if (selectedHoe == items.getCommonHoe()) {
            frame1 = commonHoeAnimation1;
            frame2 = commonHoeAnimation2;
            frame3 = commonHoeAnimation3;
            System.out.println("🌱 Playing COMMON hoe animation");
        } else if (selectedHoe == items.getUncommonHoe()) {
            frame1 = uncommonHoeAnimation1;
            frame2 = uncommonHoeAnimation2;
            frame3 = uncommonHoeAnimation3;
            System.out.println("🌱 Playing UNCOMMON hoe animation");
        } else if (selectedHoe == items.getRareHoe()) {
            frame1 = RareHoeAnimation1;
            frame2 = RareHoeAnimation2;
            frame3 = RareHoeAnimation3;
            System.out.println("🌱 Playing RARE hoe animation");
        } else {
            frame1 = defaultHoeAnimation1;
            frame2 = defaultHoeAnimation2;
            frame3 = defaultHoeAnimation3;
            System.out.println("🌱 Playing DEFAULT hoe animation");
        }
        
        farm.setPlantingState(Farm.PlantingState.PLANTING_ANIMATION);
        animationManager.startAnimation("HOE", frame1, frame2, frame3);
        
        Timer plantTimer = new Timer((int)(AnimationManager.ANIMATION_FRAME_DURATION * 3), e -> {
            farm.completePlanting(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            repaint();
        });
        plantTimer.setRepeats(false);
        plantTimer.start();
    }
    
    /**
     * Start harvesting animation
     */
    private void startHarvestingAnimation() {
        BufferedImage selectedShovel = farm.getSelectedShovel();
        BufferedImage frame1, frame2, frame3;
        
        // Choose animation based on selected shovel
        if (selectedShovel == items.getCommonShovel()) {
            frame1 = commonShovelAnimation1;
            frame2 = commonShovelAnimation2;
            frame3 = commonShovelAnimation3;
            System.out.println("🌾 Playing COMMON shovel animation");
        } else if (selectedShovel == items.getUncommonShovel()) {
            frame1 = uncommonShovelAnimation1;
            frame2 = uncommonShovelAnimation2;
            frame3 = uncommonShovelAnimation3;
            System.out.println("🌾 Playing UNCOMMON shovel animation");
        } else if (selectedShovel == items.getRareShovel()) {
            frame1 = RareShovelAnimation1;
            frame2 = RareShovelAnimation2;
            frame3 = RareShovelAnimation3;
            System.out.println("🌾 Playing RARE shovel animation");
        } else {
            frame1 = defaultShovelAnimation1;
            frame2 = defaultShovelAnimation2;
            frame3 = defaultShovelAnimation3;
            System.out.println("🌾 Playing DEFAULT shovel animation");
        }
        
        farm.setHarvestingState(Farm.HarvestingState.HARVESTING_ANIMATION);
        animationManager.startAnimation("SHOVEL", frame1, frame2, frame3);
        
        Timer harvestTimer = new Timer((int)(AnimationManager.ANIMATION_FRAME_DURATION * 3), e -> {
            farm.completeHarvesting(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            repaint();
        });
        harvestTimer.setRepeats(false);
        harvestTimer.start();
    }
    
    /**
     * Update current player image (called by AnimationManager)
     */
    public void setCurrentImage(Image img) {
        this.currentImage = img;
    }
    
    /**
     * Get current idle image
     */
    public Image getIdleImage() {
        return down2;
    }
    
    /**
     * Toggle inventory (for I key)
     */
    public void toggleInventory() {
        System.out.println("Click the inventory icon to open/close");
    }

    private void animateLeft() {
        if (!isOnMap1 && attackSword != null && attackSword.isAttacking()) return;
        whatframe = (whatframe + 1) % 3;
        currentImage = switch (whatframe) {
            case 0 -> left1;
            case 1 -> left2;
            default -> left3;
        };
    }

    private void animateRight() {
        if (!isOnMap1 && attackSword != null && attackSword.isAttacking()) return;
        whatframe = (whatframe + 1) % 3;
        currentImage = switch (whatframe) {
            case 0 -> right1;
            case 1 -> right2;
            default -> right3;
        };
    }

    private void animateUp() {
        if (!isOnMap1 && attackSword != null && attackSword.isAttacking()) return;
        whatframe = (whatframe + 1) % 3;
        currentImage = switch (whatframe) {
            case 0 -> up1;
            case 1 -> up2;
            default -> up3;
        };
    }

    private void animateDown() {
        if (!isOnMap1 && attackSword != null && attackSword.isAttacking()) return;
        whatframe = (whatframe + 1) % 3;
        currentImage = switch (whatframe) {
            case 0 -> down1;
            case 1 -> down2;
            default -> down3;
        };
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Draw based on current map
        if (isOnMap1) {
            drawMap1(g2d);
        } else {
            drawMap2(g2d);
        }
        
        // Show sword selection overlay AFTER map is drawn
        if (showSwordSelection) {
            swordMenu.draw(g2d, WIDTH, HEIGHT);
            return; // Skip drawing other UI when selection is active
        }
        
   
        
        // Draw death screen if player died
        drawDeathScreen(g);
        
        
    }
    
    /**
     * Draw Map1 (Surface)
     */
    private void drawMap1(Graphics2D g) {

        
        // Draw ground layer
        map1.drawBaseLayer(g);
        
        // Draw planted crops
        farm.drawPlantedCrops(g);
        
        inventory.drawInventory(g);
        

        // Draw player (no sword on Map1)
        if (currentImage != null)
            g.drawImage(currentImage, x, y, PLAYER_WIDTH, PLAYER_HEIGHT, null);
        else {
            g.setColor(Color.RED);
            g.fillRect(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
        }
        
        // Draw top layer
        map1.drawTopLayer(g);

        // Draw farm UI (prompts and menus)
        farm.draw(g, x, y);
        
        // Debug mode: Draw Map1 collision boxes
        if (debugMode) {
            map1Collision.drawWalls(g);
            map1Collision.drawPlayerHitbox(g, x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.drawString("DEBUG: Map1 Collision (Press F3 to toggle)", 10, 150);
        }
        healthBar.draw(g);
        ui.drawDesign(g);
        
    }
    
    /**
     * Draw Map2 (Cave)
     */
    private void drawMap2(Graphics2D g) {
        // Draw cave base layer
        map2.drawBaseLayer(g);

        // Draw enemies
        enemyManager.draw(g);

        // Draw player or sword (never both)
        if (attackSword != null && attackSword.isAttacking()) {
            attackSword.draw(g, x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
        } else {
            if (currentImage != null)
                g.drawImage(currentImage, x, y, PLAYER_WIDTH, PLAYER_HEIGHT, null);
            else {
                g.setColor(Color.RED);
                g.fillRect(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            }
        }
        
        // Draw teleport prompt
        drawLadderPrompt(g);

        // Draw enemy counter
        drawEnemyCounter(g);
        
        // Debug mode: Draw Map2 collision boxes
        if (debugMode) {
            map2Collision.drawWalls(g);
            map2Collision.drawPlayerHitbox(g, x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
            map2Collision.drawRockHealth(g);
            
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.drawString("DEBUG: Map2 Collision (Press F3 to toggle)", 10, 150);
            g.drawString("Total Rocks: " + map2Collision.getAllRocks().size(), 10, 170);
        }
        healthBar.draw(g);
    }
    
    /**
     * Draw prompt when near ladder in Map2
     */
    private void drawLadderPrompt(Graphics g) {
        int playerCenterX = x + PLAYER_WIDTH / 2;
        int playerCenterY = y + PLAYER_HEIGHT / 2;
        
        Rectangle ladderExit = new Rectangle(64, 512, 32, 32);
        
        if (Math.abs(playerCenterX - (ladderExit.x + 16)) < 50 && 
            Math.abs(playerCenterY - (ladderExit.y + 16)) < 50) {
            
            String prompt = "Walk to ladder to exit cave";
            
            g.setColor(new Color(0, 0, 0, 180));
            int promptWidth = g.getFontMetrics().stringWidth(prompt) + 20;
            g.fillRoundRect(x - promptWidth/2 + 25, y - 40, promptWidth, 25, 10, 10);
            
            g.setColor(new Color(255, 215, 0, 200));
            g.drawRoundRect(x - promptWidth/2 + 25, y - 40, promptWidth, 25, 10, 10);
            
            g.setColor(new Color(255, 255, 0));
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.drawString(prompt, x - promptWidth/2 + 35, y - 22);
        }
    }
   
    
    /**
     * Get Farm reference
     */
    public Farm getFarm() {
        return farm;
    }
    
    /**
     * Get inventory reference
     */
    public Inventory getInventory() {
        return inventory;
    }
    
    /**
     * Get items reference
     */
    public Items getItems() {
        return items;
    }
    
    /**
     * Check if currently on Map1
     */
    public boolean isOnMap1() {
        return isOnMap1;
    }
    
    /**
     * Get current game state
     */
    public GameState getGameState() {
        return gameState;
    }
    
    /**
     * Get current Map1 collision system
     */
    public Collision getMap1Collision() {
        return map1Collision;
    }
    
    /**
     * Get current Map2 collision system
     */
    public Collision2 getMap2Collision() {
        return map2Collision;
    }
    
    /**
     * Check if sword selection is active
     */
    public boolean isShowingSwordSelection() {
        return showSwordSelection;
    }
}