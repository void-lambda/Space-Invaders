
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JPanel;

public class SpaceInvaders extends JPanel {
    
    // BOARD
    int tileSize = 32;
    int rows = 16;
    int colums = 16;
    int boardWidth = tileSize * colums;  // 32*16
    int boardHeight = tileSize * rows;

    public SpaceInvaders() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.BLACK);
    }
    
    

}
