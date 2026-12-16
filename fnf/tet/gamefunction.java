package fnf.tet;
import java.util.*;

import fnf.tet.blocks.*;

public class gamefunction {

	public static final int BLOCK = 44;
	public static final int COLS = 10;
	public static final int ROWS = 20;
	public static final int WIDTH = COLS * BLOCK;
	public static final int HEIGHT = ROWS * BLOCK;
	private final blocks.blockType[][] board = new blocks.blockType[ROWS][COLS];
	
	private static final int droptime = 1000;
	
	
	private static final int revengevaule_lines = 5;
	private final RVM RevengeVauleManager = new RVM();
	
	private long RotateLocktill;
	private long invisbletill;
	private long invertcontroltill;
	private long dropspeedtill;
	private double dropspeedmultiplier = 1.0;
	private boolean Xblock;
	private long RVwarningtill;
	private String RVwarning = "";

	private Random random  = new Random();
	private final List<blocks> upcoming = new ArrayList<>();
	
	private blocks current;
	private blocks held;
	
	private boolean isRunning;
	
	private int lines;
	private int score;
	private double speed = 1.0;
	 
	
      public void start() {
    	  
    	  for(int row = 0; row < ROWS; row++) {
    	  
          board[row] = new blocks.blockType[COLS];
      }
 
          current = random();
          upcoming.clear();
          queue();
          current = upcoming.remove(0);
          held = null;
          lines = 0;
          score = 0;
          speed = 1.0;
          RotateLocktill = 0;
          invisbletill = 0;
          invertcontroltill = 0;
          dropspeedtill = 0;
          dropspeedmultiplier = 1.0;
          Xblock = false;
          RVwarningtill = 0;
          RVwarning = "";
          isRunning = true;
      
      }
      public void move(int horizontalChange) {
    	  if(isRunning) {
    		  
    		  if (movable(current, horizontalChange, 0, current.shape)) {
    			  
    		  
    		  current.x += horizontalChange;
    		  }
    	  }
    		  
      }
      
      public boolean movable(blocks block, int horizontalChange, int verticalChange, int[][] shape){
    	  return !collision(block, horizontalChange, verticalChange, shape);
    	  
      }
      
      public boolean collision(blocks block, int horizontalChange, int verticalChange, int[][] shape) {
    	  for (int row = 0; row < shape.length; row++) {
              for (int col = 0; col < shape[row].length; col++) {
            	  if(shape[row][col] == 0) {
            		  continue;
            	  }
            	  int boardCols = block.x + col + horizontalChange;
                  int boardRows = block.y + row + verticalChange;
                  
                  if (boardCols < 0 || boardCols >= COLS || boardRows >= ROWS) {
                	  return true;
                  }
                  
                 if (boardRows >=0 && board[boardRows][boardCols] != null) {
                	 return true;
                 }
            	  }
              }
    	  return false;
      }
      public void queue() {
    	  while(upcoming.size() < 6) {
    		  upcoming.add(random());
    	  }
      }
      public blocks random() {

    	    blocks.blockType[] types = blocks.blockType.values();
    	    int randomIndex = random.nextInt(types.length - 1);
    	    blocks.blockType randomType = types[randomIndex];
    	    return new blocks(randomType); 
    	  }
      
      public void SpawnBlock() {
    	  
    	  if (Xblock) {
              current = new blocks (blocks.blockType.X);
              Xblock = false;
          } else {
    	  if (upcoming.isEmpty()) {
    	        queue();
    	    }

    	    current = upcoming.remove(0);
    	    queue();
    	
    	  current.x = (COLS - current.shape[0].length) / 2;
    	  current.y = 0;
    	  
    	if(collision(current, 0, 0, current.shape)){
    		endgame();
    	}
    	
    
    	  
      }
      }
      
      void queueXblock() {
  		Xblock = true;
  	}
     
      public void lockblock() {
    	  for (int row = 0; row < current.shape.length; row++) {
              for (int col = 0; col < current.shape[row].length; col++) {
            	  if(current.shape[row][col] == 0) {
            		  continue;
            	  }
            	  int boardCols = current.x + col;
                  int boardRows = current.y + row;
                  if (boardRows >= 0) {
                      board[boardRows][boardCols] = current.type;
                  }
            	  }
              }
    	  
    	  clearRows(); {
    		  if(isRunning) {
    			  SpawnBlock();
    		  }
    	  }
      }

      
      public void clearRows() {
    	  int clearedrows = 0;
    	 
    	  
    	  for (int row = ROWS - 1; row >= 0; row--) {
    		 boolean rowisfull = true;
    		 
    		  for (int col = 0; col < COLS; col++) {
                  if (board[row][col] == null) {
                      rowisfull = false;
                      break;
                  }
    		  }
    		  if (rowisfull) {
    			  for (int moverow = row; moverow > 0; moverow--) {
    				  board[moverow] = board[moverow - 1];
    			  }
    			  board[0] = new blocks.blockType[COLS];
    			  clearedrows++;
    			  row++;
    		  }
    	  }
    	  if(clearedrows == 0) 
    		  return;
    	  int linestotal = lines;
    	  lines += clearedrows;
    			  
    	  int speedinc = lines / 10;
    	  speed = Math.pow(1.25, speedinc);
    	  int RVP = linestotal / revengevaule_lines;
    	  int RVR = lines / revengevaule_lines;
    	  for (int count = RVP; count < RVR; count++) {
              RevengeVauleManager.applyRevenageVaule(this);
              if (!isRunning) 
            	  break;
    	  }
      }
      
       public void left() {
    	   if (System.currentTimeMillis() < invertcontroltill) {
    		   move(1);
       } else {
    	   move(-1);
       }
       }
       
       public void right() {
    	   if (System.currentTimeMillis() < invertcontroltill) {
    		   move(-1);
       } else {
    	   move(1);
       }
       }
       
        
       public void down() {
    	  if(!isRunning) return; {
    		  
    		if (movable(current, 0, 1, current.shape)) {
    			current.y++;
    		} else {
    			lockblock();
    		}
    	  }
       }
    	   
       public void drop() {
    	   
    	   if(!isRunning) return; {
     		  int rowsdropped = 0;
       		while (movable(current, 0, 1, current.shape)) {
       			current.y++;
       			rowsdropped++;
       		}
       		lockblock();
       		}
       	  }
       
       
       public void rotated() {
    	   if (!isRunning || System.currentTimeMillis() < RotateLocktill) return;
    	   
    	   int[][] rotated = rotate(current.shape);

    	    if (movable(current, 0, 0, rotated)) {
    	        current.shape = rotated;
    	        return;
    	    }
    	        
       }
       public int[][] rotate(int[][] shape) {
    	   int[][] Rotate = new int[shape[0].length][shape.length];
    	   for (int row = 0; row < shape.length; row++) {
               for (int col = 0; col < shape[row].length; col++) {
            	   Rotate[col][shape.length - 1 - row] = shape[row][col];
               }
    	   }
    	   return Rotate;
    	  
    	   }
       
       void endgame() {
    	   isRunning = false;
       }

       blocks.blockType[][] board() {
    		   return board;
    		   
    	   }
       void setRotationLockedUntil(long duration_RVtillend) {
    	   RotateLocktill = duration_RVtillend;
       }

       void setBoardInvisibleUntil(long time) {
    	   invisbletill = time;
       }
       
       void setControlsInvertedUntil(long time) {
    	   invertcontroltill = time;
       }
       
       void setDropSpeed(double multiplier, long until) {
    	    dropspeedtill = until;
    		dropspeedmultiplier = multiplier;
       }

       void setRVWarning(String message, long until) {
    	   RVwarning = message;
    	   RVwarningtill = until;
       }

       void endGameFromRV() {
           endgame();
       }

       public blockType getBoardCell(int row, int col) {
           return board[row][col];
       }

       public blocks getCurrentblock() {
           return current;

       }

       public int getUpcomingblockCount() {
           return upcoming.size();
       }

       public blocks getUpcomingblock(int index) {
           return upcoming.get(index);
       }

       public int getLines() {
           return lines;
       }

       public int getScore() {
           return score;
       }

       public double getspeed() {
           return speed;
       }

       public int getDroptime() {

    	    double multiplier = dropspeedmultiplier;

    	    if (System.currentTimeMillis() >= dropspeedtill) {
    	        multiplier = 1.0;
    	    }
    	    return (int) Math.max(50,droptime / (speed * multiplier));
    	}

       public boolean GotisRunning() {
           return isRunning;
       }
       public long GetRotateLocktill() {
      	 return RotateLocktill;
        }
       
       public boolean isBoardVisible() {
           return System.currentTimeMillis() >= invisbletill;
       }
         public long Getinvisbletill() {
           return invisbletill;
         }
     
     	 public long Getinvertcontroltill() {
     		return invertcontroltill;
     	 }
     	 public long GetDropSpeed() {
     		 return dropspeedtill;
     	 }
     	 
       public long GetRVuntill() {
           return RVwarningtill;
       }

       public String GetRv() {
           return RVwarning;
       }

     
    	   
     
}

      
