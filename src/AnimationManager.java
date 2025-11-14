import java.awt.Image;
import javax.swing.Timer;

public class AnimationManager {
    public static final long ANIMATION_FRAME_DURATION = 200; // 200ms per frame
    
    private final GamePanel gamePanel;
    private boolean isAnimating = false;
    private int animationFrame = 0;
    private Image frame1, frame2, frame3;
    
    public AnimationManager(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }
    
    /**
     * Check if animation is currently playing
     */
    public boolean isAnimating() {
        return isAnimating;
    }
    
    /**
     * Start a new animation
     */
    public void startAnimation(String animationType, Image frame1, Image frame2, Image frame3) {
        this.isAnimating = true;
        this.animationFrame = 0;
        this.frame1 = frame1;
        this.frame2 = frame2;
        this.frame3 = frame3;
        
        // Timer to update animation and end it
        Timer animationTimer = new Timer((int)ANIMATION_FRAME_DURATION, null);
        animationTimer.addActionListener(e -> {
            updateAnimation();
            gamePanel.repaint();
            
            // Stop after 3 frames
            if (animationFrame >= 3) {
                ((Timer)e.getSource()).stop();
                isAnimating = false;
                gamePanel.setCurrentImage(gamePanel.getIdleImage());
                gamePanel.repaint();
            }
        });
        animationTimer.start();
    }
    
    /**
     * Update animation frame
     */
    private void updateAnimation() {
        animationFrame++;
        
        Image currentFrame = switch (animationFrame) {
            case 1 -> frame1;
            case 2 -> frame2;
            case 3 -> frame3;
            default -> gamePanel.getIdleImage();
        };
        
        gamePanel.setCurrentImage(currentFrame);
    }
}