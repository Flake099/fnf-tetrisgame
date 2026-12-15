package fnf.tet;

import javax.swing.*;
import java.awt.*;

final class Gameboard extends JPanel{
	public final gamefunction game;
	
	Gameboard(gamefunction game){
		this.game = game;
		setPreferredSize(new Dimension(gamefunction.WIDTH, gamefunction.HEIGHT));
		setBackground(Color.BLACK);
		setFocusable(true);
	}
	
	@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
	}
	private void drawGrid(Graphics g) {
		 for (int row = 0; row < gamefunction.ROWS; row++) {
	        g.drawLine(0, row * gamefunction.BLOCK, gamefunction.WIDTH, row * gamefunction.BLOCK);
	        }
	     for (int col = 0; col < gamefunction.COLS; col++) {
	           g.drawLine(col * gamefunction.BLOCK, 0, col * gamefunction.BLOCK, gamefunction.HEIGHT);
	            	
	            }
	}
	private void drawBlocks(Graphics g, int col, int row, Color color, int[][] shape) {
		
		
		g.setColor(color);
		g.
	}
	
	private void drawMessages(Graphics g) {
		
	}
	
	private void draw(Graphics g) {
		
	}
}