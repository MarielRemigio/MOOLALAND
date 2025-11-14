import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Inventory {
    private BufferedImage downinvento, inventoicon, inventoicon2, maininvento;
    private BufferedImage emptySlot; // Empty slot container sprite
    
    // Icon position and size
    private static final int ICON_X = 980;
    private static final int ICON_Y = 0;
    private static final int ICON_WIDTH = 40;
    private static final int ICON_HEIGHT = 40;
    
    // Animation state
    private boolean isInventoryOpen = false;
    
    // Item storage slots
    private static final int MAX_SLOTS = 4; // Bottom inventory slots
    private static final int MAX_MAIN_SLOTS = 15; // Main inventory slots
    private static final int TOTAL_SLOTS = MAX_SLOTS + MAX_MAIN_SLOTS; // 19 total
    
    private BufferedImage[] itemSlots;
    private int[] itemQuantities;
    
    // Selected item tracking (for holding items to use, not moving)
    private int selectedSlot = -1; // -1 means no item selected
    private BufferedImage selectedItem = null;
    private int selectedQuantity = 0;
    
    // Transparency for downinvento (0.0f = fully transparent, 1.0f = fully opaque)
    private static final float DOWNINVENTO_ALPHA = 0.7f; // Adjust this value (0.5f = 50% transparent)
    
    // Bottom inventory slot positions (x, y, width, height) - Always visible
    private static final int[][] BOTTOM_SLOT_POSITIONS = {
        {425, 495, 32, 32},
        {495, 495, 32, 32},
        {565, 495, 32, 32},
        {635, 495, 32, 32}
    };
    
    // Main inventory slot positions (x, y, width, height) - Only visible when main inventory is open
    private static final int[][] MAIN_SLOT_POSITIONS = {
        {400, 205, 32, 32}, // Row 1
        {465, 205, 32, 32},
        {535, 205, 32, 32},
        {600, 205, 32, 32},
        {670, 205, 32, 32},
        {400, 270, 32, 32}, // Row 2
        {465, 270, 32, 32},
        {535, 270, 32, 32},
        {600, 270, 32, 32},
        {670, 270, 32, 32},
        {400, 340, 32, 32}, // Row 3
        {465, 340, 32, 32},
        {535, 340, 32, 32},
        {600, 340, 32, 32},
        {670, 340, 32, 32}
    };

    public Inventory() {
        loadSpritesinvento();
        initializeInventory();
    }
    
    /**
     * Initialize the item storage system
     */
    private void initializeInventory() {
        itemSlots = new BufferedImage[TOTAL_SLOTS];
        itemQuantities = new int[TOTAL_SLOTS];
        
        // Initialize all slots as empty
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            itemSlots[i] = null;
            itemQuantities[i] = 0;
        }
    }

    private void loadSpritesinvento() {
        try {
            downinvento = ImageIO.read(new File("src/sprite/4GRID_inventory.png"));
            maininvento = ImageIO.read(new File("src/sprite/GAME_INVENTORY.png"));
            inventoicon = ImageIO.read(new File("src/sprite/button_INVENTORY1.png"));
            inventoicon2 = ImageIO.read(new File("src/sprite/button_INVENTORY2.png"));
            emptySlot = ImageIO.read(new File("src/sprite/empty_slot.png"));
        } catch (IOException e) {
            System.out.println("Empty slot sprite not found, will create default empty slot");
            // Create a simple empty slot if sprite doesn't exist
            emptySlot = createDefaultEmptySlot();
        }
    }
    
   
    private BufferedImage createDefaultEmptySlot() {
        BufferedImage img = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g2d = img.createGraphics();
        
        // Draw a simple empty box
        g2d.setColor(new java.awt.Color(60, 60, 60, 180));
        g2d.fillRect(0, 0, 32, 32);
        g2d.setColor(new java.awt.Color(100, 100, 100));
        g2d.drawRect(1, 1, 30, 30);
        
        g2d.dispose();
        return img;
    }
    
    /**
     * Add an item to the first available slot
     * @param item The item image to add
     * @param quantity The quantity of the item
     * @return true if item was added successfully, false if inventory is full
     */
    public boolean addItem(BufferedImage item, int quantity) {
        // First, check if item already exists and stack it
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            if (itemSlots[i] == item) {
                itemQuantities[i] += quantity;
                System.out.println("Stacked item in slot " + i + ". New quantity: " + itemQuantities[i]);
                return true;
            }
        }
        
        // If not stackable or doesn't exist, find empty slot
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            if (itemSlots[i] == null) {
                itemSlots[i] = item;
                itemQuantities[i] = quantity;
                System.out.println("Added item to slot " + i);
                return true;
            }
        }
        
        System.out.println("Inventory full!");
        return false; // Inventory full
    }
    
    /**
     * Remove an item from a specific slot
     * @param slotIndex The slot to remove from (0-18)
     * @param quantity The quantity to remove
     * @return true if item was removed successfully
     */
    public boolean removeItem(int slotIndex, int quantity) {
        if (slotIndex < 0 || slotIndex >= TOTAL_SLOTS) {
            return false;
        }
        
        if (itemSlots[slotIndex] == null) {
            return false; // Slot is empty
        }
        
        itemQuantities[slotIndex] -= quantity;
        
        // If quantity reaches 0 or below, remove the item
        if (itemQuantities[slotIndex] <= 0) {
            // If this was the selected item, deselect it
            if (selectedSlot == slotIndex) {
                selectedSlot = -1;
                selectedItem = null;
                selectedQuantity = 0;
            }
            
            itemSlots[slotIndex] = null;
            itemQuantities[slotIndex] = 0;
            System.out.println("Removed all items from slot " + slotIndex);
        } else {
            System.out.println("Removed " + quantity + " from slot " + slotIndex + ". Remaining: " + itemQuantities[slotIndex]);
        }
        
        return true;
    }
    
    /**
     * Get item from a specific slot
     * @param slotIndex The slot to get from (0-18)
     * @return The item image, or null if slot is empty
     */
    public BufferedImage getItem(int slotIndex) {
        if (slotIndex < 0 || slotIndex >= TOTAL_SLOTS) {
            return null;
        }
        return itemSlots[slotIndex];
    }
    
    /**
     * Get item quantity from a specific slot
     * @param slotIndex The slot to check (0-18)
     * @return The quantity, or 0 if slot is empty
     */
    public int getItemQuantity(int slotIndex) {
        if (slotIndex < 0 || slotIndex >= TOTAL_SLOTS) {
            return 0;
        }
        return itemQuantities[slotIndex];
    }
    
    /**
     * Clear all items from inventory
     */
    public void clearInventory() {
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            itemSlots[i] = null;
            itemQuantities[i] = 0;
        }
        selectedSlot = -1;
        selectedItem = null;
        selectedQuantity = 0;
        System.out.println("Inventory cleared!");
    }
    
    /**
     * Check if inventory is full
     * @return true if all slots are occupied
     */
    public boolean isFull() {
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            if (itemSlots[i] == null) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Check if a specific slot is empty
     * @param slotIndex The slot to check (0-18)
     * @return true if slot is empty
     */
    public boolean isSlotEmpty(int slotIndex) {
        if (slotIndex < 0 || slotIndex >= TOTAL_SLOTS) {
            return true;
        }
        return itemSlots[slotIndex] == null;
    }

    /**
     * Handle mouse click on inventory icon and items
     */
    public void handleClick(int mouseX, int mouseY) {
        // Check if inventory icon is clicked
        Rectangle iconBounds = new Rectangle(ICON_X, ICON_Y, ICON_WIDTH, ICON_HEIGHT);
        if (iconBounds.contains(mouseX, mouseY)) {
            // Toggle inventory open/close
            isInventoryOpen = !isInventoryOpen;
            
            if (isInventoryOpen) {
                System.out.println("Inventory opened!");
            } else {
                System.out.println("Inventory closed!");
            }
            return;
        }
        
        // Check if bottom inventory slots are clicked (always visible)
        for (int i = 0; i < MAX_SLOTS; i++) {
            int x = BOTTOM_SLOT_POSITIONS[i][0];
            int y = BOTTOM_SLOT_POSITIONS[i][1];
            int width = BOTTOM_SLOT_POSITIONS[i][2];
            int height = BOTTOM_SLOT_POSITIONS[i][3];
            
            Rectangle slotBounds = new Rectangle(x, y, width, height);
            if (slotBounds.contains(mouseX, mouseY)) {
                handleSlotClick(i, false); // false = bottom inventory slot
                return;
            }
        }
        
        // Check if main inventory slots are clicked (only when inventory is open)
        if (isInventoryOpen) {
            for (int i = 0; i < MAX_MAIN_SLOTS; i++) {
                int slotIndex = MAX_SLOTS + i; // Start from slot 4
                int x = MAIN_SLOT_POSITIONS[i][0];
                int y = MAIN_SLOT_POSITIONS[i][1];
                int width = MAIN_SLOT_POSITIONS[i][2];
                int height = MAIN_SLOT_POSITIONS[i][3];
                
                Rectangle slotBounds = new Rectangle(x, y, width, height);
                if (slotBounds.contains(mouseX, mouseY)) {
                    handleSlotClick(slotIndex, true); // true = main inventory slot
                    return;
                }
            }
        }
    }
    
    /**
     * Handle clicking on a specific inventory slot (SELECT/DESELECT only, no moving)
     * @param slotIndex The slot that was clicked
     * @param isMainInventory True if the slot is in the main inventory (slots 4-18)
     */
    private void handleSlotClick(int slotIndex, boolean isMainInventory) {
        // If the slot is empty, do nothing
        if (itemSlots[slotIndex] == null) {
            return;
        }
        
        // If clicking on already selected slot, deselect it
        if (selectedSlot == slotIndex) {
            selectedSlot = -1;
            selectedItem = null;
            selectedQuantity = 0;
            System.out.println("Deselected item from slot " + slotIndex);
            
            // If deselecting from main inventory, close it
            if (isMainInventory) {
                isInventoryOpen = false;
                System.out.println("Main inventory closed automatically");
            }
        } else {
            // Select the item in this slot
            selectedSlot = slotIndex;
            selectedItem = itemSlots[slotIndex];
            selectedQuantity = itemQuantities[slotIndex];
            System.out.println("Selected item from slot " + slotIndex + " (Quantity: " + selectedQuantity + ")");
            
            // If selecting from main inventory, close it
            if (isMainInventory) {
                isInventoryOpen = false;
                System.out.println("Main inventory closed automatically");
            }
        }
    }

    
    public void drawInventory(Graphics g) {
        // Cast Graphics to Graphics2D for transparency support
        Graphics2D g2d = (Graphics2D) g;
        
        // Save the original composite
        AlphaComposite originalComposite = (AlphaComposite) g2d.getComposite();
        
        // Draw the down inventory (4-grid) with transparency
        if (downinvento != null) {
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, DOWNINVENTO_ALPHA));
            g2d.drawImage(downinvento, 300, 280, 500, 450, null);
            // Restore original composite for other elements
            g2d.setComposite(originalComposite);
        }
        
        // Draw bottom inventory slots (0-3) - Always visible
        for (int i = 0; i < MAX_SLOTS; i++) {
            int x = BOTTOM_SLOT_POSITIONS[i][0];
            int y = BOTTOM_SLOT_POSITIONS[i][1];
            int width = BOTTOM_SLOT_POSITIONS[i][2];
            int height = BOTTOM_SLOT_POSITIONS[i][3];
            
            // Highlight selected slot
            if (selectedSlot == i) {
                g.setColor(new Color(255, 255, 0, 150));
                g.fillRect(x - 2, y - 2, width + 4, height + 4);
            }
            
            if (itemSlots[i] != null) {
                // Draw the item
                g.drawImage(itemSlots[i], x, y, width, height, null);
                
                // Draw quantity if greater than 1
                if (itemQuantities[i] > 1) {
                    g.setColor(Color.black);
                    g.setFont(new Font("Arial", Font.BOLD, 12));
                    g.drawString(String.valueOf(itemQuantities[i]), x + width - 15, y + height - 5);
                }
            } else {
                // Draw empty slot container
                if (emptySlot != null) {
                    g.drawImage(emptySlot, x, y, width, height, null);
                }
            }
        }
        
        // Draw inventory icon based on state
        if (isInventoryOpen && inventoicon2 != null) {
            // Show inventoicon2 when inventory is open
            g.drawImage(inventoicon2, ICON_X, ICON_Y, ICON_WIDTH, ICON_HEIGHT, null);
            
            // Draw main inventory panel WITHOUT transparency (fully opaque)
            if (maininvento != null) {
                g.drawImage(maininvento, 130, -200, 900, 900, null);
            }
            
            // Draw main inventory slots (4-18) - Only when inventory is open
            for (int i = 0; i < MAX_MAIN_SLOTS; i++) {
                int slotIndex = MAX_SLOTS + i; // Start from slot 4
                int x = MAIN_SLOT_POSITIONS[i][0];
                int y = MAIN_SLOT_POSITIONS[i][1];
                int width = MAIN_SLOT_POSITIONS[i][2];
                int height = MAIN_SLOT_POSITIONS[i][3];
                
                // Highlight selected slot
                if (selectedSlot == slotIndex) {
                    g.setColor(new Color(255, 255, 0, 150));
                    g.fillRect(x - 2, y - 2, width + 4, height + 4);
                }
                
                if (itemSlots[slotIndex] != null) {
                    // Draw the item
                    g.drawImage(itemSlots[slotIndex], x, y, width, height, null);
                    
                    // Draw quantity if greater than 1
                    if (itemQuantities[slotIndex] > 1) {
                        g.setColor(Color.black);
                        g.setFont(new Font("Arial", Font.BOLD, 12));
                        g.drawString(String.valueOf(itemQuantities[slotIndex]), x + width - 15, y + height - 5);
                    }
                } else {
                    // Draw empty slot container
                    if (emptySlot != null) {
                        g.drawImage(emptySlot, x, y, width, height, null);
                    }
                }
            }
            
        } else if (inventoicon != null) {
            // Show inventoicon when inventory is closed
            g.drawImage(inventoicon, ICON_X, ICON_Y, ICON_WIDTH, ICON_HEIGHT, null);
        }
        
        // Draw selected item indicator
        if (selectedItem != null && selectedSlot != -1) {
            // Draw a visual indicator that an item is selected (holding)
            g.setColor(new Color(255, 255, 0, 180));
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString("Holding: Slot " + (selectedSlot + 1), 400, 480);
        }
    }
    
    /**
     * Check if inventory is open
     */
    public boolean isOpen() {
        return isInventoryOpen;
    }
    
    /**
     * Close the inventory
     */
    public void close() {
        isInventoryOpen = false;
        // Keep the selected item when closing inventory
    }
    
    /**
     * Get currently selected item
     */
    public BufferedImage getSelectedItem() {
        return selectedItem;
    }
    
    /**
     * Get currently selected slot index
     */
    public int getSelectedSlot() {
        return selectedSlot;
    }
    
    /**
     * Check if an item is currently selected
     */
    public boolean hasSelectedItem() {
        return selectedSlot != -1 && selectedItem != null;
    }
}