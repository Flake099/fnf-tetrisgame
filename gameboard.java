package fnf.tet;

import javax.swing.*;
import java.awt.*;

final class Gameboard extends JPanel{
	private final gamefunction game;
	
	Gameboard(gamefunction game){
		this.game = game;
		setPreferredSize(new Dimension(gamefunction.WIDTH, gamefunction.HEIGHT));
		setBackground(Color.BLACK);
		setFocusable(true);
	}
	
	@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGrid(g);
        drawMessages(g);
	}
	private void drawGrid(Graphics g) {
		 for (int row = 0; row <= gamefunction.ROWS; row++) {
	        g.drawLine(0, row * gamefunction.BLOCK, gamefunction.WIDTH, row * gamefunction.BLOCK);
	        }
	     for (int col = 0; col <= gamefunction.COLS; col++) {
	           g.drawLine(col * gamefunction.BLOCK, 0, col * gamefunction.BLOCK, gamefunction.HEIGHT);
	            	
	            }
	}
	private void drawBlocks(Graphics g, int col, int row, Color color) {
		
		int xaxis = col * gamefunction.BLOCK;
		int yaxis = row * gamefunction.BLOCK;
		
		g.setColor(color);
		g.fillRect(xaxis + 1, yaxis + 1, gamefunction.BLOCK - 2, gamefunction.BLOCK - 2);
	}
	
	private void drawMessages(Graphics g) {
		if(!game.isRunning) {
			g.setColor(Color.GRAY);
			g.drawString("Game Over", gamefunction.WIDTH / 5, gamefunction.HEIGHT / 2);
		}
	}
	
	
}