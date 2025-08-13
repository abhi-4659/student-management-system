import javax.swing.JFrame;
public class App {
    public static void main(String[] args) throws Exception {
      int rowCount = 21;
      int colCount = 19; 
      int tileSize = 32;
      int BoardWidth = colCount*tileSize;
      int BoardHeight = rowCount * tileSize;

      JFrame frame = new JFrame("Pac Man");
      frame.setVisible(true);
      frame.setLocationRelativeTo(null);
      frame.setResizable(false);
      frame.setSize(BoardWidth, BoardHeight);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      PacMan pacmanGame = new PacMan();
      frame.add(pacmanGame);
      frame.pack();
      pacmanGame.requestFocus();
      frame.setVisible(true);
    }
}
