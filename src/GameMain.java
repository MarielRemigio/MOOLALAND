import javax.swing.JFrame;


public class GameMain{
 public static void main(String[] args) {
     
    System.out.println("BSIT Game Starting...");
    JFrame frame = new JFrame("MOOLALAND");

    GamePanel gamePanel = new GamePanel();
    frame.add(gamePanel);
    frame.pack();

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
 }
}
   