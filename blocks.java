package fnf.tet;

import java.awt.*;

public class blocks {
	
	enum blockType {
		Straight, Square, L, backwardsL, T, Z, backwardsZ, X
	}

	
		final blockType type;
		public int x, y;
		public Color color;
		public int[][] shape;
		
		
		blocks(blockType type) {
			this.type = type;
		
		
		switch(type) {
		
		case Straight:
			shape = new int[][] {
				{1, 1, 1, 1}
			};
			color = Color.CYAN;
			
		break;
		
		case Square:
			shape = new int[][] {
				{1, 1}, {1, 1}
			};
			color = Color.YELLOW;
			break;
		
		
		case L:
			shape = new int[][] {
				{1, 0, 0}, {1, 1, 1}
			};
			color = Color.ORANGE;
			break;
			
		case backwardsL:
			shape = new int[][] {
				{0, 0, 1}, {1, 1, 1}
				};
			color = Color.BLUE;
			break;
				
		case T:
			shape = new int[][] {
					{0, 1, 0}, {1, 1, 1}
			};
			color = Color.MAGENTA;
			break;
					
		case Z:
			shape = new int[][] {
				{1, 1, 0}, {0, 1, 1}
				};
			color = Color.RED;
			break;
						
		case backwardsZ:
			shape = new int[][] {
				{0, 1, 1}, {1, 1, 0}
				};
				color = Color.GREEN;
				break;
		case X:
		  shape = new int[][]{
				  {1,0,1},{0,1,0},{1,0,1}
		       };
		       color = Color.WHITE;
		    		   break;
							
			default:
				throw new IllegalArgumentException("Invalid block type: " + type);
		}
		
		x = (gamefunction.COLS - shape[0].length) / 2;
		y = 0;
			 
			}
		
		public int getWidth() {
			return shape[0].length;
						
			}
		
		public int getHeight() {
				return shape.length;
		}
		
	}

