package fnf.tet;

import java.awt.*;

public class blocks {
	
	enum blockType {
		Straight, Square, L, backwardsL, T, Z, backwardsZ
	}

	
		final blockType type;
		public int x, y;
		public Color color;
		public int[][] shape;
		
		
		blocks(blockType type, int x, int y, Color color, int[][] shape) {
			this.type = type;
			this.x = x;
			this.y = y;
			this.color = color;
			this.shape = shape;
		
		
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

