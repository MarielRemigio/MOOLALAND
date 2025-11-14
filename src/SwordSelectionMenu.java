import java.awt.*;
import java.awt.event.KeyEvent;

/**
 * Sword Selection Menu - appears when player enters Map2 for the first time
 */
public class SwordSelectionMenu {
    private SwordAttack.SwordType selectedSword;
    private int currentSelection = 0;
    private boolean selectionComplete = false;
    
    // Sword options - ALL 4 types including DEFAULT
    private final SwordAttack.SwordType[] swordOptions = {
        SwordAttack.SwordType.DEFAULT,
        SwordAttack.SwordType.COMMON,
        SwordAttack.SwordType.UNCOMMON,
        SwordAttack.SwordType.RARE
    };
    
    // Sword descriptions
    private final String[] swordNames = {
        "Default Sword",
        "Common Sword",
        "Uncommon Sword", 
        "Rare Sword"
    };
    
    private final String[] swordDescriptions = {
        "Damage: 10 | Starting weapon",
        "Damage: 15 | Basic combat sword",
        "Damage: 25 | Enhanced blade",
        "Damage: 40 | Legendary weapon"
    };
    
    private final Color[] swordColors = {
        new Color(150, 150, 150),  // Default - Gray
        new Color(100, 200, 100),  // Common - Green
        new Color(100, 150, 255),  // Uncommon - Blue
        new Color(200, 100, 255)   // Rare - Purple
    };

    public SwordSelectionMenu() {
        this.selectedSword = null;
        this.currentSelection = 0;
        this.selectionComplete = false;
    }

    /**
     * Handle keyboard input for menu navigation
     */
    public void handleInput(KeyEvent e) {
        if (selectionComplete) return;

        int key = e.getKeyCode();
        
        switch (key) {
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                currentSelection = (currentSelection - 1 + swordOptions.length) % swordOptions.length;
                System.out.println("UP - Selection: " + swordNames[currentSelection]);
                break;
                
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                currentSelection = (currentSelection + 1) % swordOptions.length;
                System.out.println("DOWN - Selection: " + swordNames[currentSelection]);
                break;
                
            case KeyEvent.VK_ENTER:
            case KeyEvent.VK_SPACE:
                selectedSword = swordOptions[currentSelection];
                selectionComplete = true;
                System.out.println("CONFIRMED: " + swordNames[currentSelection]);
                break;
        }
    }

    /**
     * Draw the sword selection menu overlay
     */
    public void draw(Graphics2D g, int screenWidth, int screenHeight) {
        // Dark overlay background
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, screenWidth, screenHeight);
        
        // Menu title
        g.setColor(new Color(255, 215, 0));
        g.setFont(new Font("Arial", Font.BOLD, 36));
        String title = "CHOOSE YOUR SWORD";
        int titleWidth = g.getFontMetrics().stringWidth(title);
        g.drawString(title, (screenWidth - titleWidth) / 2, 60);
        
        // Instructions
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        String instructions = "Use UP/DOWN or W/S to select, ENTER/SPACE to confirm";
        int instructWidth = g.getFontMetrics().stringWidth(instructions);
        g.drawString(instructions, (screenWidth - instructWidth) / 2, 95);
        
        // Draw sword options
        int startY = 130;
        int spacing = 100;
        
        for (int i = 0; i < swordOptions.length; i++) {
            int boxY = startY + (i * spacing);
            int boxX = screenWidth / 2 - 250;
            int boxWidth = 500;
            int boxHeight = 80;
            
            // Highlight selected option
            if (i == currentSelection) {
                // Glowing border effect
                g.setColor(new Color(255, 215, 0, 100));
                g.fillRoundRect(boxX - 5, boxY - 5, boxWidth + 10, boxHeight + 10, 20, 20);
                
                // Selection indicator
                g.setColor(new Color(255, 215, 0));
                g.setFont(new Font("Arial", Font.BOLD, 30));
                g.drawString(">", boxX - 40, boxY + 50);
            }
            
            // Sword box background
            g.setColor(new Color(40, 40, 60, 230));
            g.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 15, 15);
            
            // Sword box border (colored by rarity)
            g.setColor(swordColors[i]);
            g.setStroke(new BasicStroke(3));
            g.drawRoundRect(boxX, boxY, boxWidth, boxHeight, 15, 15);
            
            // Sword name
            g.setColor(swordColors[i]);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString(swordNames[i], boxX + 20, boxY + 35);
            
            // Sword description
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 16));
            g.drawString(swordDescriptions[i], boxX + 20, boxY + 60);
            
            // Draw sword icon based on rarity
            g.setColor(swordColors[i]);
            g.setStroke(new BasicStroke(4));
            int swordX = boxX + boxWidth - 80;
            int swordY = boxY + 40;
            
            // Draw sword shape (blade + handle)
            g.drawLine(swordX, swordY - 25, swordX, swordY + 15); // Blade
            g.drawLine(swordX - 10, swordY + 15, swordX + 10, swordY + 15); // Guard
            g.setStroke(new BasicStroke(6));
            g.drawLine(swordX, swordY + 15, swordX, swordY + 30); // Handle
        }
        
        // Footer hint
        g.setColor(new Color(255, 255, 150));
        g.setFont(new Font("Arial", Font.ITALIC, 14));
        String hint = "Choose wisely - your sword determines your damage in the cave!";
        int hintWidth = g.getFontMetrics().stringWidth(hint);
        g.drawString(hint, (screenWidth - hintWidth) / 2, screenHeight - 20);
    }

    /**
     * Check if selection is complete
     */
    public boolean isSelectionComplete() {
        return selectionComplete;
    }

    /**
     * Get the selected sword type
     */
    public SwordAttack.SwordType getSelectedSword() {
        return selectedSword;
    }

    /**
     * Reset the menu for reuse
     */
    public void reset() {
        selectedSword = null;
        currentSelection = 0;
        selectionComplete = false;
    }
}