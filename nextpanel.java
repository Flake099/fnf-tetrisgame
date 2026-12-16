package fnf.tet;

import javax.swing.*;
import java.awt.*;


  
final class nextpanel extends JPanel {
	private final gamefunction game;
	
	nextpanel(gamefunction game) {
		this.game = game;
		setPreferredSize(new Dimension(240, 6 *(gamefunction.HEIGHT/6)));
		setBackground(Color.BLACK);
		
	}
	
	@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        int heightpreview = (gamefunction.HEIGHT/6);
        int lengthpreview = 40;
	
	
	for (int index = 0; index < game.getUpcomingblockCount(); index++) {
	
		blocks block = game.getUpcomingblock(index);
	
	for (int row = 0; row < block.shape.length; row++) {
        for (int col = 0; col < block.shape[row].length; col++) {
        	 
        	if(block.shape[row][col] != 0) {
        		
     int x = (getWidth() - block.shape[0].length * lengthpreview) / 2 + col * lengthpreview;
        		
     int y = index * heightpreview + (heightpreview - block.shape.length * lengthpreview) / 2 + row  * lengthpreview;
     
     g.setColor(block.color);
     g.fillRect(x, y, lengthpreview - 1, lengthpreview - 1);
        	}
         }
	}
	
}
	}
}
