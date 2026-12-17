
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        
        // WINDOW PROPERTIES
        int tileSize = 32;
        int rows = 16;
        int colums = 16;

        int boardWidth = tileSize * colums;  // 512
        int boardHeight = tileSize * rows;  // 512

        JFrame window = new JFrame("Space Invaders");
        window.setFocusable(true);
        window.setResizable(false);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(boardWidth, boardHeight);

        window.setLocationRelativeTo(null);

        SpaceInvaders spaceInvaders = new SpaceInvaders();
        window.add(spaceInvaders);
        window.pack();
        
        window.setVisible(true);

    }
}
