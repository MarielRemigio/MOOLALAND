import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyHandler extends KeyAdapter {
    private final GamePanel gamePanel;

    public KeyHandler(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        // FIRST: Handle sword selection if showing sword selection menu
        if (gamePanel.isShowingSwordSelection()) {
            gamePanel.handleSwordSelectionInput(e);
            return; // Don't process any other keys during selection
        }

        // SECOND: Handle tool selection menu (for farming)
        if (gamePanel.isOnMap1() && gamePanel.getFarm() != null && gamePanel.getFarm().isShowingToolMenu()) {
            switch (code) {
                case KeyEvent.VK_1 -> {
                    gamePanel.getFarm().selectTool(1);
                    gamePanel.repaint();
                }
                case KeyEvent.VK_2 -> {
                    gamePanel.getFarm().selectTool(2);
                    gamePanel.repaint();
                }
                case KeyEvent.VK_3 -> {
                    gamePanel.getFarm().selectTool(3);
                    gamePanel.repaint();
                }
                case KeyEvent.VK_4 -> {
                    gamePanel.getFarm().selectTool(4);
                    gamePanel.repaint();
                }
                case KeyEvent.VK_ESCAPE -> {
                    gamePanel.getFarm().cancelToolSelection();
                    gamePanel.repaint();
                }
            }
            return; // Don't process other keys during tool selection
        }

        // NORMAL GAME CONTROLS (only during PLAYING state)
        switch (code) {
            // Movement
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> gamePanel.moveRight();
            case KeyEvent.VK_LEFT, KeyEvent.VK_A -> gamePanel.moveLeft();
            case KeyEvent.VK_UP, KeyEvent.VK_W -> gamePanel.moveUp();
            case KeyEvent.VK_DOWN, KeyEvent.VK_S -> gamePanel.moveDown();
            
            // Combat
            case KeyEvent.VK_SPACE -> gamePanel.attackEnemies();
            
            // Farming actions (only on Map1)
            case KeyEvent.VK_E -> gamePanel.handleEKeyPress();
            case KeyEvent.VK_R -> gamePanel.handleRKeyPress();
            
            // Seed selection (when seed menu is open - NOT tool menu)
            case KeyEvent.VK_1 -> {
                if (gamePanel.isOnMap1() && gamePanel.getFarm() != null && 
                    gamePanel.getFarm().isShowingSeedMenu() && !gamePanel.getFarm().isShowingToolMenu()) {
                    gamePanel.selectSeed(Farm.CropType.CARROT);
                }
            }
            case KeyEvent.VK_2 -> {
                if (gamePanel.isOnMap1() && gamePanel.getFarm() != null && 
                    gamePanel.getFarm().isShowingSeedMenu() && !gamePanel.getFarm().isShowingToolMenu()) {
                    gamePanel.selectSeed(Farm.CropType.TOMATO);
                }
            }
            case KeyEvent.VK_3 -> {
                if (gamePanel.isOnMap1() && gamePanel.getFarm() != null && 
                    gamePanel.getFarm().isShowingSeedMenu() && !gamePanel.getFarm().isShowingToolMenu()) {
                    gamePanel.selectSeed(Farm.CropType.WHEAT);
                }
            }
            
            // Inventory controls
            case KeyEvent.VK_I -> gamePanel.toggleInventory();
            case KeyEvent.VK_ESCAPE -> handleEscape();
            
            // Quick access to bottom inventory slots (Number keys 4-7)
            case KeyEvent.VK_5 -> selectInventorySlot(0);
            case KeyEvent.VK_6 -> selectInventorySlot(1);
            case KeyEvent.VK_7 -> selectInventorySlot(2);
            case KeyEvent.VK_8 -> selectInventorySlot(3);
            
            // Debug controls
            case KeyEvent.VK_F1 -> addDebugItems();
            case KeyEvent.VK_F3 -> gamePanel.toggleDebugMode();  // Toggle collision visualization
            case KeyEvent.VK_H -> gamePanel.getHealthBar().takeDamage(1); // Take damage
            case KeyEvent.VK_J -> gamePanel.getHealthBar().heal(1);       // Heal
            case KeyEvent.VK_K -> gamePanel.getHealthBar().resetHP();     // Reset HP
        }
    }
    
    /**
     * Handle ESC key - close inventory if open, or cancel farming menus
     */
    private void handleEscape() {
        Inventory inventory = gamePanel.getInventory();
        
        // Close farming menus first
        if (gamePanel.getFarm() != null && gamePanel.getFarm().isShowingToolMenu()) {
            gamePanel.getFarm().cancelToolSelection();
            gamePanel.repaint();
            return;
        }
        
        if (gamePanel.getFarm() != null && gamePanel.getFarm().isShowingSeedMenu()) {
            gamePanel.getFarm().cancelSeedSelection();
            gamePanel.repaint();
            return;
        }
        
        // Then close inventory
        if (inventory.isOpen()) {
            inventory.close();
            gamePanel.repaint();
        }
    }
    
    /**
     * Quick select an item from bottom inventory slots
     */
    private void selectInventorySlot(int slotIndex) {
        Inventory inventory = gamePanel.getInventory();
        
        if (!inventory.isSlotEmpty(slotIndex)) {
            // Simulate clicking on the slot
            int[][] positions = {
                {425, 495}, // Slot 0
                {495, 495}, // Slot 1
                {565, 495}, // Slot 2
                {635, 495}  // Slot 3
            };
            
            if (slotIndex >= 0 && slotIndex < positions.length) {
                inventory.handleClick(positions[slotIndex][0] + 16, positions[slotIndex][1] + 16);
                gamePanel.repaint();
            }
        }
    }
    
    /**
     * Debug method to add test items (remove in production)
     */
    private void addDebugItems() {
        Inventory inventory = gamePanel.getInventory();
        Items items = gamePanel.getItems();
        
        System.out.println("=== Adding Debug Items ===");
        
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
        
        gamePanel.repaint();
        System.out.println("Debug items added!");
    }
}