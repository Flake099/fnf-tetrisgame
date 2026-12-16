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
        
        if (game.isBoardVisible()) {
            drawGrid(g);
            drawPlacedBlocks(g);
            drawCurrentBlock(g);
        }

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
	private void drawPlacedBlocks(Graphics g) {

        for (int row = 0; row < gamefunction.ROWS; row++) {
            for (int col = 0; col < gamefunction.COLS; col++) {

                blocks.blockType type = game.getBoardCell(row, col);
                if (type != null) {
                    drawBlocks(g, col, row, getBlockColor(type));
                }
            }
        }
    }

    private void drawCurrentBlock(Graphics g) {

        blocks block = game.getCurrentblock();
        if (block == null) return;

        for (int row = 0; row < block.shape.length; row++) {
            for (int col = 0; col < block.shape[row].length; col++) {
                if (block.shape[row][col] != 0) {
                    drawBlocks(
                        g,
                        block.x + col,
                        block.y + row,
                        block.color
                    );
                }
            }
        }
    }
    
    private Color getBlockColor(blocks.blockType type) {

        switch (type) {

            case Straight: return Color.CYAN;
            case Square: return Color.YELLOW;
            case L: return Color.ORANGE;
            case backwardsL: return Color.BLUE;
            case T: return Color.MAGENTA;
            case Z: return Color.RED;
            case backwardsZ: return Color.GREEN;

            default: return Color.WHITE;
        }
    }
	
	private void drawMessages(Graphics g) {                      
		if(!game.GotisRunning()) {
			g.setColor(Color.GRAY);
			g.setFont(new Font("Arial", Font.BOLD, 50));
			g.drawString("Game Over", 100,500);
		}
	}
	
	
}