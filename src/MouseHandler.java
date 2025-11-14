import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseHandler extends MouseAdapter {
    private final GamePanel gamePanel;

    public MouseHandler(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // Don't process mouse clicks during sword selection
        if (gamePanel.getGameState() == GamePanel.GameState.SWORD_SELECTION) {
            return;
        }

        System.out.println("Mouse clicked! Button: " + e.getButton());
        
        if (e.getButton() == MouseEvent.BUTTON1) { // Left click
            System.out.println("Left click detected - calling swordAttack()");
            gamePanel.requestFocusInWindow();
            gamePanel.swordAttack(); // triggers sword swing
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // Don't process mouse clicks during sword selection
        if (gamePanel.getGameState() == GamePanel.GameState.SWORD_SELECTION) {
            return;
        }

        // Handle inventory clicks (already handled by separate listener in GamePanel)
    }
}