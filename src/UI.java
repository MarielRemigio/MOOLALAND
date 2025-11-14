import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.sound.sampled.*;

public class UI {
    private BufferedImage profile, profile2, x, intro, play, exit, menu, menu2, soundon, soundon2, soundoff, soundoff2,logo;
    private boolean showProfile2 = false; // Track if profile2 is visible
    private boolean showMainMenu = true; // Track if main menu (background, play, exit) should be shown
    private boolean gameStarted = false; // Track if the game has started (play was clicked)
    private boolean menuOpen = false; // Track if menu is open
    private boolean soundEnabled = true; // Track if sound is enabled (true = on, false = off)
    
    // Background music
    private Clip backgroundMusic;
    
    // Define clickable areas
    private final Rectangle profileBounds = new Rectangle(-10, -10, 100, 100);
    private final Rectangle xBounds = new Rectangle(20, 10, 30, 30);
    private final Rectangle playBounds = new Rectangle(400, 300, 200, 60);
    private final Rectangle exitBounds = new Rectangle(400, 400, 200, 60);
    private final Rectangle menuBounds = new Rectangle(80, 10, 30, 30);
    private final Rectangle soundOnBounds = new Rectangle(80, 40, 30, 30);
    private final Rectangle soundOffBounds = new Rectangle(80, 70, 30, 30);

    public UI() {
        loaddesign();
        loadBackgroundMusic();
        playBackgroundMusic(); // Start playing music immediately
    }

    private void loaddesign() {
        try {
            intro = ImageIO.read(new File("src/sprite/background.png"));
            logo = ImageIO.read(new File("src/sprite/moolaland2.png"));
            play = ImageIO.read(new File("src/sprite/BUTTON_start2.png"));
            exit = ImageIO.read(new File("src/sprite/button_QUITGAME2.png"));
            profile = ImageIO.read(new File("src/sprite/PROFILE_MINI.PNG"));
            profile2 = ImageIO.read(new File("src/sprite/PROFILE.png"));
            x = ImageIO.read(new File("src/sprite/button_EXIT2.png"));
            menu = ImageIO.read(new File("src/sprite/button_MENU1.PNG"));
            menu2 = ImageIO.read(new File("src/sprite/button_MENU2.PNG"));
            soundon = ImageIO.read(new File("src/sprite/button_sound_ON1.png"));
            soundon2 = ImageIO.read(new File("src/sprite/button_sound_ON2.png"));
            soundoff = ImageIO.read(new File("src/sprite/button_sound_OFF1.png"));
            soundoff2 = ImageIO.read(new File("src/sprite/button_sound_OFF2.png"));
        } catch (IOException e) {
            System.err.println("Error loading UI images: " + e.getMessage());
        }
    }

    /**
     * Load background music from file
     */
    private void loadBackgroundMusic() {
        try {
            File musicFile = new File("src/sprite/bgmusic.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
            backgroundMusic = AudioSystem.getClip();
            backgroundMusic.open(audioStream);
            System.out.println("✅ Background music loaded successfully!");
        } catch (UnsupportedAudioFileException e) {
            System.err.println("❌ Audio format not supported: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("❌ Error loading background music: " + e.getMessage());
        } catch (LineUnavailableException e) {
            System.err.println("❌ Audio line unavailable: " + e.getMessage());
        }
    }

    /**
     * Start playing background music in loop
     */
    private void playBackgroundMusic() {
        if (backgroundMusic != null) {
            backgroundMusic.setFramePosition(0); // Start from beginning
            backgroundMusic.loop(Clip.LOOP_CONTINUOUSLY); // Loop forever
            backgroundMusic.start();
            System.out.println("🎵 Background music started!");
        }
    }

    /**
     * Stop background music
     */
    private void stopBackgroundMusic() {
        if (backgroundMusic != null && backgroundMusic.isRunning()) {
            backgroundMusic.stop();
            System.out.println("🔇 Background music stopped!");
        }
    }

    /**
     * Resume background music
     */
    private void resumeBackgroundMusic() {
        if (backgroundMusic != null && !backgroundMusic.isRunning()) {
            backgroundMusic.setFramePosition(0); // Restart from beginning
            backgroundMusic.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundMusic.start();
            System.out.println("🎵 Background music resumed!");
        }
    }

    public void drawDesign(Graphics g) {
        // Only draw the small profile button if game has started
        if (gameStarted && profile != null) {
            g.drawImage(profile, -10, -10, 100, 100, null);
           
            
            // Draw menu button - changes based on menuOpen state
            if (menu != null && menu2 != null) {
                if (menuOpen) {
                    g.drawImage(menu2, 80, 10, 30, 30, null); // Show menu2 when open
                } else {
                    g.drawImage(menu, 80, 10, 30, 30, null); // Show menu when closed
                }
            }
            
            // Only draw sound buttons when menu is open
            if (menuOpen) {
                // Draw sound ON button (highlighted if sound is enabled)
                if (soundon != null && soundon2 != null) {
                    if (soundEnabled) {
                        g.drawImage(soundon2, 80, 40, 30, 30, null); // Highlighted when active
                    } else {
                        g.drawImage(soundon, 80, 40, 30, 30, null); // Normal state
                    }
                }
                
                // Draw sound OFF button (highlighted if sound is disabled)
                if (soundoff != null && soundoff2 != null) {
                    if (!soundEnabled) {
                        g.drawImage(soundoff2, 80, 70, 30, 30, null); // Highlighted when active
                    } else {
                        g.drawImage(soundoff, 80, 70, 30, 30, null); // Normal state
                    }
                }
            }
        }
        
        // Only draw main menu elements if showMainMenu is true
        if (showMainMenu) {
            if (intro != null) {
                g.drawImage(intro, 0, -10, 1024, 544, null);
            }
            if (logo != null) {
                g.drawImage(logo, 10, -30, 1000, 500, null);
            }
            if (play != null) {
                g.drawImage(play, 400, 300, 200, 60, null);
            }
            if (exit != null) {
                g.drawImage(exit, 400, 400, 200, 60, null);
            }
        }
        
        // Only draw profile2 and x button if showProfile2 is true AND game has started
        if (gameStarted && showProfile2) {
            if (profile2 != null) {
                g.drawImage(profile2, -80, -20, 400, 400, null);
            }
            if (x != null) {
                g.drawImage(x, 20, 10, 30, 30, null);
            }
            
        }
    }
    
    // Handle mouse clicks
    public void handleClick(int mouseX, int mouseY) {
        System.out.println("UI Click at: " + mouseX + ", " + mouseY + " | Game started: " + gameStarted);
        
        // Only allow play and exit clicks before game starts
        if (!gameStarted) {
            // If play button is clicked, start the game and hide main menu
            if (playBounds.contains(mouseX, mouseY)) {
                System.out.println("✅ Play button clicked - starting game");
                showMainMenu = false;
                gameStarted = true;
            }
            // If exit button is clicked, close the game panel
            else if (exitBounds.contains(mouseX, mouseY)) {
                System.out.println("✅ Exit button clicked - closing game");
                stopBackgroundMusic(); // Stop music before exiting
                System.exit(0); // This closes the entire application
            }
            return; // Don't process any other clicks if game hasn't started
        }
        
        // After game starts, allow profile interactions
        // If profile2 is showing and X is clicked, hide profile2
        if (showProfile2 && xBounds.contains(mouseX, mouseY)) {
            System.out.println("✅ X button clicked - closing profile2");
            showProfile2 = false;
        }
        // If profile2 is not showing and profile is clicked, show profile2
        else if (!showProfile2 && profileBounds.contains(mouseX, mouseY)) {
            System.out.println("✅ Profile clicked - opening profile2");
            showProfile2 = true;
        }
        // Handle menu button click
        else if (menuBounds.contains(mouseX, mouseY)) {
            menuOpen = !menuOpen; // Toggle menu state
            System.out.println("✅ Menu button clicked - Menu " + (menuOpen ? "opened" : "closed"));
        }
        // Handle sound buttons only when menu is open
        else if (menuOpen) {
            if (soundOnBounds.contains(mouseX, mouseY)) {
                soundEnabled = true; // Enable sound
                resumeBackgroundMusic(); // Turn music back on
                System.out.println("✅ Sound ON clicked - Sound enabled");
            } else if (soundOffBounds.contains(mouseX, mouseY)) {
                soundEnabled = false; // Disable sound
                stopBackgroundMusic(); // Turn music off
                System.out.println("✅ Sound OFF clicked - Sound disabled");
            }
        }
    }
    
    // Getter for showProfile2 state
    public boolean isProfile2Visible() {
        return showProfile2;
    }
    
    // Getter for showMainMenu state
    public boolean isMainMenuVisible() {
        return showMainMenu;
    }
    
    // Getter for gameStarted state
    public boolean isGameStarted() {
        return gameStarted;
    }
    
    // Getter for menuOpen state
    public boolean isMenuOpen() {
        return menuOpen;
    }
    
    // Getter for soundEnabled state
    public boolean isSoundEnabled() {
        return soundEnabled;
    }
    
    /**
     * Cleanup method - call when closing the game
     */
    public void cleanup() {
        if (backgroundMusic != null) {
            backgroundMusic.stop();
            backgroundMusic.close();
        }
    }
}