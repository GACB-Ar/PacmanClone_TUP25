import javax.swing.JFrame;

public class Panel{
	public static void main(String[] args) throws Exception{
		int rowCount = 21;
		int columnCount = 19;
		int tileSize = 32;
		int boardWidth = tileSize * columnCount;
		int boardHeigth = tileSize * rowCount;

		JFrame frame = new JFrame("Pacman");

		frame.setVisible(true);
		frame.setSize(boardWidth, boardHeigth);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);	 
	}
}
