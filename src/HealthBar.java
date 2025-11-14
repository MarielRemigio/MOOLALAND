import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class HealthBar {
    // HP bar sprites
    private BufferedImage characterhp1, characterhp2, characterhp3, characterhp4;
    private BufferedImage characterhp5, characterhp6, characterhp7;
    
    // Current HP (0-100, where 100 is full health)
    private int currentHP = 100;
    private int maxHP = 100;
    
    // HP gained per enemy kill
    private int hpPerKill = 10;
    
    // Position of HP bar (upper right by default)
    private int x = 800;
    private int y = -20;
    
    // Size of HP bar
    private int width = 180;
    private int height = 80;
    
    // Death flag
    private boolean isDead = false;
    
    public HealthBar() {
        loadHPSprites();
    }
    
    /**
     * Constructor with custom position
     */
    public HealthBar(int x, int y) {
        this.x = x;
        this.y = y;
        loadHPSprites();
    }
    
    /**
     * Load all HP bar sprites
     */
    private void loadHPSprites() {
        try {
            characterhp1 = ImageIO.read(new File("src/sprite/maincharacter_HP7.png"));
            characterhp2 = ImageIO.read(new File("src/sprite/maincharacter_HP6.png"));
            characterhp3 = ImageIO.read(new File("src/sprite/maincharacter_HP5.png"));
            characterhp4 = ImageIO.read(new File("src/sprite/maincharacter_HP4.png"));
            characterhp5 = ImageIO.read(new File("src/sprite/maincharacter_HP3.png"));
            characterhp6 = ImageIO.read(new File("src/sprite/maincharacter_HP2.png"));
            characterhp7 = ImageIO.read(new File("src/sprite/maincharacter_HP1.png"));
            
            System.out.println("HP bar sprites loaded successfully!");
        } catch (IOException e) {
            
            System.out.println("Failed to load HP bar sprites");
        }
    }
    
    /**
     * Get the current HP sprite based on health percentage
     * Maps 0-100 HP to 7 sprite stages
     */
    private BufferedImage getCurrentHPSprite() {
        // Calculate HP percentage (0.0 to 1.0)
        double hpPercentage = (double) currentHP / maxHP;
        
        // Map percentage to sprite (7 stages)
        if (hpPercentage > 0.85) {
            return characterhp1; // 100-86 HP -> Full health
        } else if (hpPercentage > 0.71) {
            return characterhp2; // 85-72 HP
        } else if (hpPercentage > 0.57) {
            return characterhp3; // 71-58 HP
        } else if (hpPercentage > 0.43) {
            return characterhp4; // 57-44 HP
        } else if (hpPercentage > 0.29) {
            return characterhp5; // 43-30 HP
        } else if (hpPercentage > 0.14) {
            return characterhp6; // 29-15 HP
        } else {
            return characterhp7; // 14-0 HP -> Critical
        }
    }
    
    /**
     * Draw the HP bar
     */
    public void draw(Graphics g) {
        BufferedImage currentSprite = getCurrentHPSprite();
        if (currentSprite != null) {
            g.drawImage(currentSprite, x, y, width, height, null);
        }
    }
    
    /**
     * Take damage - decrease HP
     */
    public void takeDamage(int damage) {
        if (isDead) return; // Can't take damage when dead
        
        currentHP -= damage;
        if (currentHP <= 0) {
            currentHP = 0; // Set to 0 HP
            isDead = true; // Trigger death
            System.out.println("PLAYER DIED! HP: " + currentHP + "/" + maxHP);
        } else {
            System.out.println("Took " + damage + " damage! HP: " + currentHP + "/" + maxHP);
        }
    }
    
    /**
     * Heal - increase HP
     */
    public void heal(int amount) {
        if (isDead) {
            System.out.println("Cannot heal while dead!");
            return;
        }
        
        currentHP += amount;
        if (currentHP > maxHP) {
            currentHP = maxHP; // Maximum HP is 100
        }
        System.out.println("Healed " + amount + " HP! Current HP: " + currentHP + "/" + maxHP);
    }
    
    /**
     * Called when an enemy is killed - increases HP
     */
    public void onEnemyKilled() {
        if (isDead) return; // Can't gain HP when dead
        
        currentHP += hpPerKill;
        if (currentHP > maxHP) {
            currentHP = maxHP; // Cap at maximum HP
        }
        System.out.println("Enemy killed! Gained " + hpPerKill + " HP! Current HP: " + currentHP + "/" + maxHP);
    }
    
    /**
     * Called when a level is passed - resets HP to 100
     */
    public void onLevelPassed() {
        currentHP = 100;
        if (currentHP > maxHP) {
            currentHP = maxHP; // In case maxHP is less than 100
        }
        isDead = false; // Clear death flag
        System.out.println("Level passed! HP reset to " + currentHP + "/" + maxHP);
    }
    
    /**
     * Set HP directly
     */
    public void setHP(int hp) {
        if (hp < 0) hp = 0;
        if (hp > maxHP) hp = maxHP;
        this.currentHP = hp;
        
        // Update death flag based on HP
        if (hp <= 0) {
            isDead = true;
        }
    }
    
    /**
     * Get current HP
     */
    public int getCurrentHP() {
        return currentHP;
    }
    
    /**
     * Get max HP
     */
    public int getMaxHP() {
        return maxHP;
    }
    
    /**
     * Set how much HP is gained per enemy kill
     */
    public void setHPPerKill(int hpPerKill) {
        this.hpPerKill = hpPerKill;
    }
    
    /**
     * Get how much HP is gained per enemy kill
     */
    public int getHPPerKill() {
        return hpPerKill;
    }
    
    /**
     * Check if player is alive
     */
    public boolean isAlive() {
        return currentHP > 0;
    }
    
    /**
     * Check if player just died
     */
    public boolean isDead() {
        return isDead;
    }
    
    /**
     * Reset death flag (after respawn)
     */
    public void resetDeathFlag() {
        isDead = false;
    }
    
    /**
     * Reset HP to full (for respawn)
     */
    public void resetHP() {
        currentHP = maxHP; // Full health (100)
        isDead = false; // Reset death flag when respawning
        System.out.println("HP fully restored! Respawned at full health (" + currentHP + "/" + maxHP + ")");
    }
    
    /**
     * Set position of HP bar
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Set size of HP bar
     */
    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Get X position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Get Y position
     */
    public int getY() {
        return y;
    }
    
    /**
     * Get HP as percentage (0.0 to 1.0)
     */
    public double getHPPercentage() {
        return (double) currentHP / maxHP;
    }

    public void setMaxHP(int maxHP) {
        this.maxHP = maxHP;
    }
}