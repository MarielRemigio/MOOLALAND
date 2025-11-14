import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.Timer;

public class Farm {
    private static final int TILE_SIZE = 32;
    
    private final Items items;
    private final Inventory inventory;
    
    // Crop types
    public enum CropType {
        CARROT, TOMATO, WHEAT
    }
    
    // Planting state machine
    public enum PlantingState {
        IDLE,                    
        ON_FARMLAND,            
        CHOOSING_SEED,         
        WAITING_FOR_HOE,        
        PLANTING_ANIMATION,     
        PLANTED                 
    }
    
    // Harvesting state machine
    public enum HarvestingState {
        IDLE,                  
        READY_TO_HARVEST,       
        WAITING_FOR_SHOVEL,    
        HARVESTING_ANIMATION,   
        HARVESTED             
    }
    
    private static class PlantedCrop {
        CropType type;
        long plantTime;
        int growthStage;

        PlantedCrop(CropType type) {
            this.type = type;
            this.plantTime = System.currentTimeMillis();
            this.growthStage = 0;
        }
        
        boolean isFullyGrown() {
            return growthStage == 4;
        }
    }
    
    // Farm tiles
    private final List<Rectangle> farmlandTiles;
    private final List<PlantedCrop> plantedTiles;
    
    // Crop sprites
    private BufferedImage carrot1, carrot2, carrot3, carrot4, carrot5;
    private BufferedImage tomato1, tomato2, tomato3, tomato4, tomato5;
    private BufferedImage wheat1, wheat2, wheat3, wheat4, wheat5;
    
    private static final long GROWTH_TIME_PER_STAGE = 2000;
    
    // Harvest counters
    private int carrotsHarvested = 0;
    private int tomatoesHarvested = 0;
    private int wheatHarvested = 0;
    
    // State tracking
    private PlantingState currentPlantingState = PlantingState.IDLE;
    private HarvestingState currentHarvestingState = HarvestingState.IDLE;
    private CropType selectedSeedForPlanting = null;
    
    // Seed selection menu
    private boolean showSeedMenu = false;
    private int menuX = 0, menuY = 0;
    
    // Tool selection menu
    private boolean showToolMenu = false;
    private String toolMenuType = ""; // "HOE" or "SHOVEL"
    private int toolMenuX = 0, toolMenuY = 0;
    
    // Selected tool for current action
    private BufferedImage selectedHoe = null;
    private BufferedImage selectedShovel = null;

    public Farm(Items items, Inventory inventory) {
        this.items = items;
        this.inventory = inventory;
        farmlandTiles = new ArrayList<>();
        plantedTiles = new ArrayList<>();
        
        loadCropSprites();
        initializeFarmland();
    }
    
    private void loadCropSprites() {
        try {
            carrot1 = ImageIO.read(new File("src/sprite/FARMKAROT1.png"));
            carrot2 = ImageIO.read(new File("src/sprite/FARMKAROT2.png"));
            carrot3 = ImageIO.read(new File("src/sprite/FARMKAROT3.png"));
            carrot4 = ImageIO.read(new File("src/sprite/FARMKAROT4.png"));
            carrot5 = ImageIO.read(new File("src/sprite/FARMKAROT5.png"));
            
            tomato1 = ImageIO.read(new File("src/sprite/FARM_TOMAYTO1.png"));
            tomato2 = ImageIO.read(new File("src/sprite/FARM_TOMAYTO2.png"));
            tomato3 = ImageIO.read(new File("src/sprite/FARM_TOMAYTO3.png"));
            tomato4 = ImageIO.read(new File("src/sprite/FARM_TOMAYTO4.png"));
            tomato5 = ImageIO.read(new File("src/sprite/FARM_TOMAYTO5.png"));
            
            wheat1 = ImageIO.read(new File("src/sprite/FARMWHEATS1.png"));
            wheat2 = ImageIO.read(new File("src/sprite/FARMWHEATS2.png"));
            wheat3 = ImageIO.read(new File("src/sprite/FARMWHEATS3.png"));
            wheat4 = ImageIO.read(new File("src/sprite/FARMWHEATS4.png"));
            wheat5 = ImageIO.read(new File("src/sprite/FARMWHEATS5.png"));
            
            System.out.println("✅ Crop sprites loaded successfully!");
        } catch (IOException e) {
            System.err.println("❌ Error loading crop sprites: " + e.getMessage());
        }
    }
    
    private void initializeFarmland() {
        addFarmlandTile(448, 80);
        addFarmlandTile(448, 112);
        addFarmlandTile(448, 144);
        addFarmlandTile(448, 176);
        
        addFarmlandTile(480, 80);
        addFarmlandTile(480, 112);
        addFarmlandTile(480, 144);
        addFarmlandTile(480, 176);
        
        addFarmlandTile(544, 80);
        addFarmlandTile(544, 112);
        addFarmlandTile(544, 144);
        addFarmlandTile(544, 176);

        addFarmlandTile(576, 80);
        addFarmlandTile(576, 112);
        addFarmlandTile(576, 144);
        addFarmlandTile(576, 176);

        addFarmlandTile(640, 80);
        addFarmlandTile(640, 112);
        addFarmlandTile(640, 144);
        addFarmlandTile(640, 176);

        addFarmlandTile(672, 80);
        addFarmlandTile(672, 112);
        addFarmlandTile(672, 144);
        addFarmlandTile(672, 176);
    }
    
    private void addFarmlandTile(int x, int y) {
        farmlandTiles.add(new Rectangle(x, y, TILE_SIZE, TILE_SIZE));
        plantedTiles.add(null);
    }
    
    /**
     * Update farm state based on player position
     */
    public void update(int playerX, int playerY, int playerWidth, int playerHeight) {
        Rectangle currentTile = getCurrentFarmlandTile(playerX, playerY, playerWidth, playerHeight);
        
        if (currentTile == null) {
            // Not on farmland - reset states only if not in animation
            if (currentPlantingState != PlantingState.PLANTING_ANIMATION) {
                currentPlantingState = PlantingState.IDLE;
            }
            if (currentHarvestingState != HarvestingState.HARVESTING_ANIMATION) {
                currentHarvestingState = HarvestingState.IDLE;
            }
            showSeedMenu = false;
            return;
        }
        
        int tileIndex = farmlandTiles.indexOf(currentTile);
        PlantedCrop crop = plantedTiles.get(tileIndex);
        
        // Update planting state
        if (crop == null) {
            if (currentPlantingState == PlantingState.IDLE) {
                currentPlantingState = PlantingState.ON_FARMLAND;
            }
            if (currentHarvestingState != HarvestingState.HARVESTED) {
                currentHarvestingState = HarvestingState.IDLE;
            }
        } else {
            if (currentPlantingState != PlantingState.PLANTING_ANIMATION) {
                currentPlantingState = PlantingState.PLANTED;
            }
            
            if (crop.isFullyGrown()) {
                if (currentHarvestingState == HarvestingState.IDLE) {
                    currentHarvestingState = HarvestingState.READY_TO_HARVEST;
                }
            } else {
                if (currentHarvestingState == HarvestingState.IDLE) {
                    currentHarvestingState = HarvestingState.IDLE;
                }
            }
        }
    }
    
    /**
     * Handle E key press - show seed menu
     */
    public void handleEKeyPress(int playerX, int playerY) {
        if (currentPlantingState == PlantingState.ON_FARMLAND) {
            currentPlantingState = PlantingState.CHOOSING_SEED;
            showSeedMenu = true;
            menuX = playerX;
            menuY = playerY - 60;
            System.out.println("💭 Choose a seed (Press 1-3)!");
        }
    }
    
    /**
     * Show tool selection menu
     */
    public void showToolSelectionMenu(String toolType, int playerX, int playerY) {
        showToolMenu = true;
        toolMenuType = toolType;
        toolMenuX = playerX;
        toolMenuY = playerY - 100;
        System.out.println("🔧 Select a " + toolType + "! Press: 1=Default, 2=Common, 3=Uncommon, 4=Rare");
    }
    
    /**
     * Handle tool selection (1-4 keys)
     */
    public void selectTool(int toolNumber) {
        if (!showToolMenu) {
            System.out.println("⚠️ No tool menu open!");
            return;
        }
        
        BufferedImage selectedTool = null;
        String toolName = "";
        
        if (toolMenuType.equals("HOE")) {
            selectedTool = switch (toolNumber) {
                case 1 -> { toolName = "Default Hoe"; yield items.getDefaultHoe(); }
                case 2 -> { toolName = "Common Hoe"; yield items.getCommonHoe(); }
                case 3 -> { toolName = "Uncommon Hoe"; yield items.getUncommonHoe(); }
                case 4 -> { toolName = "Rare Hoe"; yield items.getRareHoe(); }
                default -> null;
            };
            
            if (selectedTool != null && inventoryHasItem(selectedTool)) {
                selectedHoe = selectedTool;
                showToolMenu = false;
                currentPlantingState = PlantingState.WAITING_FOR_HOE;
                System.out.println("✅ Selected " + toolName + " for planting!");
            } else if (selectedTool == null) {
                System.out.println("❌ Invalid tool selection!");
            } else {
                System.out.println("❌ You don't have " + toolName + "!");
            }
            
        } else if (toolMenuType.equals("SHOVEL")) {
            selectedTool = switch (toolNumber) {
                case 1 -> { toolName = "Default Shovel"; yield items.getDefaultShovel(); }
                case 2 -> { toolName = "Common Shovel"; yield items.getCommonShovel(); }
                case 3 -> { toolName = "Uncommon Shovel"; yield items.getUncommonShovel(); }
                case 4 -> { toolName = "Rare Shovel"; yield items.getRareShovel(); }
                default -> null;
            };
            
            if (selectedTool != null && inventoryHasItem(selectedTool)) {
                selectedShovel = selectedTool;
                showToolMenu = false;
                currentHarvestingState = HarvestingState.WAITING_FOR_SHOVEL;
                System.out.println("✅ Selected " + toolName + " for harvesting!");
            } else if (selectedTool == null) {
                System.out.println("❌ Invalid tool selection!");
            } else {
                System.out.println("❌ You don't have " + toolName + "!");
            }
        }
    }
    
    /**
     * Cancel tool selection menu
     */
    public void cancelToolSelection() {
        if (showToolMenu) {
            showToolMenu = false;
            
            // Reset states based on what was being done
            if (toolMenuType.equals("HOE")) {
                currentPlantingState = PlantingState.CHOOSING_SEED;
                showSeedMenu = true; // Go back to seed menu
                System.out.println("❌ Tool selection cancelled - back to seed menu");
            } else if (toolMenuType.equals("SHOVEL")) {
                currentHarvestingState = HarvestingState.READY_TO_HARVEST;
                System.out.println("❌ Tool selection cancelled");
            }
            
            toolMenuType = "";
        }
    }
    
    /**
     * Cancel seed selection menu
     */
    public void cancelSeedSelection() {
        if (showSeedMenu) {
            showSeedMenu = false;
            currentPlantingState = PlantingState.ON_FARMLAND;
            selectedSeedForPlanting = null;
            System.out.println("❌ Seed selection cancelled");
        }
    }
    
    /**
     * Select seed and show tool menu
     */
    public void selectSeed(CropType seedType, int playerX, int playerY, int playerWidth, int playerHeight) {
        if (currentPlantingState != PlantingState.CHOOSING_SEED) {
            System.out.println("⚠️ Not in seed selection mode!");
            return;
        }
        
        // Check if player has the seed in inventory
        BufferedImage requiredSeed = getSeedImage(seedType);
        if (!inventoryHasItem(requiredSeed)) {
            System.out.println("❌ You don't have " + seedType + " seeds!");
            return;
        }
        
        selectedSeedForPlanting = seedType;
        showSeedMenu = false;
        
        System.out.println("✅ Selected " + seedType + " seed!");
        
        // Show tool selection menu
        showToolSelectionMenu("HOE", playerX, playerY);
    }
    
    /**
     * Handle R key press - show tool menu for harvesting
     */
    public void handleRKeyPress(int playerX, int playerY, int playerWidth, int playerHeight) {
        if (currentHarvestingState != HarvestingState.READY_TO_HARVEST) {
            System.out.println("⚠️ No crop ready to harvest here!");
            return;
        }
        
        // Check if there's actually a fully grown crop here
        Rectangle currentTile = getCurrentFarmlandTile(playerX, playerY, playerWidth, playerHeight);
        if (currentTile == null) {
            return;
        }
        
        int tileIndex = farmlandTiles.indexOf(currentTile);
        PlantedCrop crop = plantedTiles.get(tileIndex);
        
        if (crop == null || !crop.isFullyGrown()) {
            return;
        }
        
        System.out.println("🌾 Ready to harvest!");
        
        // Show tool selection menu
        showToolSelectionMenu("SHOVEL", playerX, playerY);
    }
    
    /**
     * Complete planting (called after animation)
     */
    public void completePlanting(int playerX, int playerY, int playerWidth, int playerHeight) {
        Rectangle currentTile = getCurrentFarmlandTile(playerX, playerY, playerWidth, playerHeight);
        if (currentTile == null) return;
        
        int tileIndex = farmlandTiles.indexOf(currentTile);
        if (tileIndex == -1) return;
        
        // Plant the crop
        plantedTiles.set(tileIndex, new PlantedCrop(selectedSeedForPlanting));
        
        // Consume seed from inventory
        BufferedImage seedImage = getSeedImage(selectedSeedForPlanting);
        consumeItemFromInventory(seedImage);
        
        System.out.println("✅ Planted " + selectedSeedForPlanting + "!");
        
        // Reset state
        currentPlantingState = PlantingState.PLANTED;
        selectedSeedForPlanting = null;
        selectedHoe = null;
    }
    
    /**
     * Complete harvesting (called after animation)
     */
    public void completeHarvesting(int playerX, int playerY, int playerWidth, int playerHeight) {
        Rectangle currentTile = getCurrentFarmlandTile(playerX, playerY, playerWidth, playerHeight);
        if (currentTile == null) return;
        
        int tileIndex = farmlandTiles.indexOf(currentTile);
        if (tileIndex == -1) return;
        
        PlantedCrop crop = plantedTiles.get(tileIndex);
        if (crop == null) return;
        
        // Harvest the crop
        CropType harvestedType = crop.type;
        plantedTiles.set(tileIndex, null);
        
        // Update harvest counter
        switch (harvestedType) {
            case CARROT -> carrotsHarvested++;
            case TOMATO -> tomatoesHarvested++;
            case WHEAT -> wheatHarvested++;
        }
        
        System.out.println("✅ Harvested " + harvestedType + "! Total: " + 
            (harvestedType == CropType.CARROT ? carrotsHarvested : 
             harvestedType == CropType.TOMATO ? tomatoesHarvested : wheatHarvested));
        
        // Reset state
        currentHarvestingState = HarvestingState.HARVESTED;
        selectedShovel = null;
        
        // After a short delay, reset to IDLE
        Timer resetTimer = new Timer(500, e -> {
            if (currentHarvestingState == HarvestingState.HARVESTED) {
                currentHarvestingState = HarvestingState.IDLE;
            }
        });
        resetTimer.setRepeats(false);
        resetTimer.start();
    }
    
    /**
     * Get seed image from crop type
     */
    private BufferedImage getSeedImage(CropType type) {
        return switch (type) {
            case CARROT -> items.getCarrotSeed();
            case TOMATO -> items.getTomatoSeed();
            case WHEAT -> items.getWheatSeed();
        };
    }
    
    /**
     * Check if inventory has an item
     */
    private boolean inventoryHasItem(BufferedImage item) {
        for (int i = 0; i < 19; i++) {
            if (inventory.getItem(i) == item && inventory.getItemQuantity(i) > 0) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Consume one item from inventory
     */
    private void consumeItemFromInventory(BufferedImage item) {
        for (int i = 0; i < 19; i++) {
            if (inventory.getItem(i) == item) {
                inventory.removeItem(i, 1);
                return;
            }
        }
    }
    
    /**
     * Get current farmland tile
     */
    private Rectangle getCurrentFarmlandTile(int playerX, int playerY, int playerWidth, int playerHeight) {
        int playerCenterX = playerX + playerWidth / 2;
        int playerCenterY = playerY + playerHeight / 2;
        
        for (Rectangle tile : farmlandTiles) {
            if (tile.contains(playerCenterX, playerCenterY)) {
                return tile;
            }
        }
        return null;
    }
    
    /**
     * Update growth stages of all crops
     */
    private void updateCrops() {
        long currentTime = System.currentTimeMillis();
        
        for (PlantedCrop crop : plantedTiles) {
            if (crop != null && crop.growthStage < 4) {
                long timeSincePlant = currentTime - crop.plantTime;
                int newStage = (int) (timeSincePlant / GROWTH_TIME_PER_STAGE);
                
                if (newStage > 4) {
                    newStage = 4;
                }
                
                crop.growthStage = newStage;
            }
        }
    }
    
    /**
     * Get crop sprite based on type and stage
     */
    private BufferedImage getCropSprite(CropType type, int stage) {
        return switch (type) {
            case CARROT -> switch (stage) {
                case 0 -> carrot1;
                case 1 -> carrot2;
                case 2 -> carrot3;
                case 3 -> carrot4;
                case 4 -> carrot5;
                default -> carrot1;
            };
            case TOMATO -> switch (stage) {
                case 0 -> tomato1;
                case 1 -> tomato2;
                case 2 -> tomato3;
                case 3 -> tomato4;
                case 4 -> tomato5;
                default -> tomato1;
            };
            case WHEAT -> switch (stage) {
                case 0 -> wheat1;
                case 1 -> wheat2;
                case 2 -> wheat3;
                case 3 -> wheat4;
                case 4 -> wheat5;
                default -> wheat1;
            };
            default -> null;
        };
    }
    
    /**
     * Draw planted crops
     */
    public void drawPlantedCrops(Graphics g) {
        updateCrops();
        
        for (int i = 0; i < farmlandTiles.size(); i++) {
            Rectangle tile = farmlandTiles.get(i);
            PlantedCrop crop = plantedTiles.get(i);
            
            if (crop != null) {
                BufferedImage sprite = getCropSprite(crop.type, crop.growthStage);
                if (sprite != null) {
                    g.drawImage(sprite, tile.x, tile.y, TILE_SIZE, TILE_SIZE, null);
                    
                    if (crop.isFullyGrown()) {
                        drawSparkleEffect(g, tile.x, tile.y);
                    }
                }
            }
        }
    }
    
    /**
     * Draw sparkle effect on fully grown crops
     */
    private void drawSparkleEffect(Graphics g, int x, int y) {
        long time = System.currentTimeMillis() / 200;
        int alpha = (int)(Math.sin(time) * 50 + 100);
        
        g.setColor(new Color(255, 255, 0, Math.max(0, Math.min(255, alpha))));
        g.fillOval(x + TILE_SIZE - 12, y + 2, 8, 8);
        g.setColor(new Color(255, 255, 255, Math.max(0, Math.min(255, alpha))));
        g.fillOval(x + TILE_SIZE - 10, y + 4, 4, 4);
    }
    
    /**
     * Draw UI prompts and menus
     */
    public void draw(Graphics g, int playerX, int playerY) {
        drawStatePrompt(g, playerX, playerY);
        
        if (showSeedMenu) {
            drawSeedSelectionMenu(g);
        }
        
        if (showToolMenu) {
            drawToolSelectionMenu(g);
        }
        
        drawHarvestCounter(g);
    }
    
    /**
     * Draw prompt based on current state
     */
    private void drawStatePrompt(Graphics g, int playerX, int playerY) {
        String prompt = "";
        Color promptColor = Color.WHITE;
        
        switch (currentPlantingState) {
            case ON_FARMLAND -> {
                prompt = "Press E to plant";
                promptColor = new Color(0, 255, 0);
            }
            case CHOOSING_SEED -> {
                // Don't show prompt when menu is visible
                if (!showSeedMenu) {
                    prompt = "Choose seed: 1=Carrot, 2=Tomato, 3=Wheat";
                    promptColor = new Color(255, 255, 0);
                }
            }
            case WAITING_FOR_HOE -> {
                prompt = "Starting planting...";
                promptColor = new Color(255, 200, 0);
            }
            case PLANTED -> {
                Rectangle currentTile = getCurrentFarmlandTile(playerX, playerY, 50, 50);
                if (currentTile != null) {
                    int tileIndex = farmlandTiles.indexOf(currentTile);
                    PlantedCrop crop = plantedTiles.get(tileIndex);
                    if (crop != null && !crop.isFullyGrown()) {
                        prompt = "Growing... (" + (crop.growthStage + 1) + "/5)";
                        promptColor = new Color(150, 150, 255);
                    }
                }
            }
            default -> {
            }
        }
        
        switch (currentHarvestingState) {
            case READY_TO_HARVEST -> {
                prompt = "Press R to harvest (Ready!)";
                promptColor = new Color(255, 215, 0);
            }
            case WAITING_FOR_SHOVEL -> {
                prompt = "Starting harvest...";
                promptColor = new Color(255, 165, 0);
            }
            default -> {
            }
        }
        
        if (!prompt.isEmpty()) {
            g.setColor(new Color(0, 0, 0, 180));
            int promptWidth = g.getFontMetrics().stringWidth(prompt) + 20;
            g.fillRoundRect(playerX - promptWidth/2 + 25, playerY - 40, promptWidth, 25, 10, 10);
            
            g.setColor(new Color(255, 255, 255, 200));
            g.drawRoundRect(playerX - promptWidth/2 + 25, playerY - 40, promptWidth, 25, 10, 10);
            
            g.setColor(promptColor);
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.drawString(prompt, playerX - promptWidth/2 + 35, playerY - 22);
        }
    }
    
    /**
     * Draw seed selection menu
     */
    private void drawSeedSelectionMenu(Graphics g) {
        int menuWidth = 200;
        int menuHeight = 140;
        
        g.setColor(new Color(40, 40, 40, 230));
        g.fillRoundRect(menuX - 100, menuY, menuWidth, menuHeight, 15, 15);
        g.setColor(new Color(100, 200, 100));
        g.drawRoundRect(menuX - 100, menuY, menuWidth, menuHeight, 15, 15);
        
        g.setColor(new Color(255, 255, 100));
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Choose Seed:", menuX - 85, menuY + 20);
        
        int optionY = menuY + 45;
        drawSeedOption(g, "1. Carrot", items.getCarrotSeed(), menuX - 85, optionY);
        drawSeedOption(g, "2. Tomato", items.getTomatoSeed(), menuX - 85, optionY + 30);
        drawSeedOption(g, "3. Wheat", items.getWheatSeed(), menuX - 85, optionY + 60);
        
        // Draw ESC hint
        g.setColor(new Color(200, 200, 200));
        g.setFont(new Font("Arial", Font.PLAIN, 10));
        g.drawString("ESC to cancel", menuX - 85, menuY + menuHeight - 10);
    }
    
    /**
     * Draw seed option
     */
    private void drawSeedOption(Graphics g, String text, BufferedImage icon, int x, int y) {
        if (icon != null) {
            g.drawImage(icon, x, y - 10, 20, 20, null);
        }
        
        boolean hasItem = inventoryHasItem(icon);
        g.setColor(hasItem ? Color.WHITE : new Color(150, 150, 150));
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString(text, x + 25, y + 5);
        
        if (!hasItem) {
            g.setColor(Color.RED);
            g.drawString("(none)", x + 110, y + 5);
        }
    }
    
    /**
     * Draw tool selection menu
     */
    private void drawToolSelectionMenu(Graphics g) {
        int menuWidth = 220;
        int menuHeight = 160;
        
        g.setColor(new Color(40, 40, 40, 230));
        g.fillRoundRect(toolMenuX - 110, toolMenuY, menuWidth, menuHeight, 15, 15);
        g.setColor(new Color(200, 150, 100));
        g.drawRoundRect(toolMenuX - 110, toolMenuY, menuWidth, menuHeight, 15, 15);
        
        g.setColor(new Color(255, 200, 100));
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Select " + toolMenuType + ":", toolMenuX - 95, toolMenuY + 20);
        
        int optionY = toolMenuY + 45;
        if (toolMenuType.equals("HOE")) {
            drawToolOption(g, "1. Default Hoe", items.getDefaultHoe(), toolMenuX - 95, optionY);
            drawToolOption(g, "2. Common Hoe", items.getCommonHoe(), toolMenuX - 95, optionY + 30);
            drawToolOption(g, "3. Uncommon Hoe", items.getUncommonHoe(), toolMenuX - 95, optionY + 60);
            drawToolOption(g, "4. Rare Hoe", items.getRareHoe(), toolMenuX - 95, optionY + 90);
        } else {
            drawToolOption(g, "1. Default Shovel", items.getDefaultShovel(), toolMenuX - 95, optionY);
            drawToolOption(g, "2. Common Shovel", items.getCommonShovel(), toolMenuX - 95, optionY + 30);
            drawToolOption(g, "3. Uncommon Shovel", items.getUncommonShovel(), toolMenuX - 95, optionY + 60);
            drawToolOption(g, "4. Rare Shovel", items.getRareShovel(), toolMenuX - 95, optionY + 90);
        }
        
        // Draw ESC hint
        g.setColor(new Color(200, 200, 200));
        g.setFont(new Font("Arial", Font.PLAIN, 10));
        g.drawString("ESC to cancel", toolMenuX - 95, toolMenuY + menuHeight - 10);
    }
    
    /**
     * Draw tool option
     */
    private void drawToolOption(Graphics g, String text, BufferedImage icon, int x, int y) {
        if (icon != null) {
            g.drawImage(icon, x, y - 10, 20, 20, null);
        }
        
        boolean hasItem = inventoryHasItem(icon);
        g.setColor(hasItem ? Color.WHITE : new Color(150, 150, 150));
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString(text, x + 25, y + 5);
        
        if (!hasItem) {
            g.setColor(Color.RED);
            g.drawString("(locked)", x + 130, y + 5);
        }
    }
    
    /**
     * Draw harvest counter
     */
    private void drawHarvestCounter(Graphics g) {
        int x = 500;
        int y = 10;
        
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRoundRect(x, y, 140, 60, 10, 10);
        g.setColor(Color.WHITE);
        g.drawRoundRect(x, y, 140, 60, 10, 10);
        
        g.setFont(new Font("Arial", Font.BOLD, 11));
        g.setColor(new Color(255, 215, 0));
        g.drawString("Harvested:", x + 8, y + 15);
        
        g.setColor(Color.WHITE);
        g.drawString("Carrots: " + carrotsHarvested, x + 8, y + 30);
        g.drawString("Tomatoes: " + tomatoesHarvested, x + 8, y + 43);
        g.drawString("Wheat: " + wheatHarvested, x + 8, y + 56);
    }
    
    /**
     * Reset selected tools (for when animations complete)
     */
    public void resetSelectedTools() {
        selectedHoe = null;
        selectedShovel = null;
    }
    
    /**
     * Check if player is on farmland
     */
    public boolean isPlayerOnFarmland(int playerX, int playerY, int playerWidth, int playerHeight) {
        return getCurrentFarmlandTile(playerX, playerY, playerWidth, playerHeight) != null;
    }
    
    /**
     * Get harvest totals
     */
    public int getCarrotsHarvested() { return carrotsHarvested; }
    public int getTomatoesHarvested() { return tomatoesHarvested; }
    public int getWheatHarvested() { return wheatHarvested; }
    
    // Getters
    public PlantingState getPlantingState() {
        return currentPlantingState;
    }
    
    public HarvestingState getHarvestingState() {
        return currentHarvestingState;
    }
    
    public boolean isShowingToolMenu() {
        return showToolMenu;
    }
    
    public boolean isShowingSeedMenu() {
        return showSeedMenu;
    }
    
    public BufferedImage getSelectedHoe() {
        return selectedHoe;
    }
    
    public BufferedImage getSelectedShovel() {
        return selectedShovel;
    }
    
    public boolean needsHoeAnimation() {
        return selectedHoe != null && !showToolMenu && 
               currentPlantingState == PlantingState.WAITING_FOR_HOE;
    }
    
    public boolean needsShovelAnimation() {
        return selectedShovel != null && !showToolMenu && 
               currentHarvestingState == HarvestingState.WAITING_FOR_SHOVEL;
    }
    
    public void setPlantingState(PlantingState state) {
        this.currentPlantingState = state;
    }
    
    public void setHarvestingState(HarvestingState state) {
        this.currentHarvestingState = state;
    }
}