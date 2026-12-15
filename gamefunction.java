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
	
	private int RotateLocktill;
	private int invisbletill;
	private int invertcontroltill;
	private int fastdroptill;
	private int slowdroptill;
	private int singlepiecetill;
	private int holdblocktill;
	private int nolinetill;
	private int RVwarningtill;
	private String RVwarning = "";

	private Random random  = new Random();
	private final List<blocks> upcoming = new ArrayList<>();
	
	private blocks current;
	private blocks held;
	
	private boolean Holdable;
	private boolean isRunning;
	
	private int lines;
	private int score;
	private double speed = 1.0;
	 
	
      public void start() {
    	  
    	  for(int row = 0; row < ROWS; row++) {
    	  
          board[row] = new blocks.blockType[COLS];
      }
 
          current = random();
          held = null;
          Holdable = true;
          lines = 0;
          score = 0;
          speed = 1.0;
          RotateLocktill = 0;
          invisbletill = 0;
          invertcontroltill = 0;
          fastdroptill = 0;
          slowdroptill = 0;
          singlepiecetill = 0;
          holdblocktill = 0;
          nolinetill = 0;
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
    	    int randomIndex = random.nextInt(types.length);
    	    blocks.blockType randomType = types[randomIndex];
    	    return new blocks(randomType); 
    	  }
      
      public void SpawnBlock() {
    	  current = random();
    	  current.x = (COLS - current.shape[0].length) / 2;
    	  current.y = 0;
    	  Holdable = true;
    	if(collision(current, 0, 0, current.shape)){
    		endgame();
    	}
    	  
      }
      
      public void holdblock() {
    	  if(!Holdable || !isRunning) {
    		  
    	  }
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
    			  for (int moverow = row - 1; moverow > 0; row--) {
    				  board[moverow] = board[moverow - 1];
    			  }
    			  board[0] = new blockType[COLS];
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
              RevengeVauleManager.applyRandomRevengeVaule(this);
              if (!isRunning) 
            	  break;
    	  }
      }
      
       public void left() {
    	   move(-1);
       }
       
       public void right() {
    	   move(1);
       }
       
        
       public void down(int verticalChange) {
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
       
       
       
       public int[][] rotate(int[][] shape) {
    	   int[][] rotate = new int[shape[0].length][shape.length];
    	   for (int row = 0; row < shape.length; row++) {
               for (int col = 0; col < shape[row].length; col++) {
            	   rotate[col][shape.length - 1 - row] = shape[row][col];
               }
    	   }
    	   return rotate;
    	  
    	   }
       
       void endgame() {
    	   isRunning = false;
       }

       blocks.blockType[][] board() {
    		   return board;
    		   
    	   }
       void setRotationLockedUntil(int time) {
    	   RotateLocktill = time;
       }

       void setBoardInvisibleUntil(int time) {
    	   invisbletill = time;
       }
       
       void setslowdroptill(int time) {
    	   slowdroptill = time;
    	 }
    	void setsinglepiecetill(int time) {
    		singlepiecetill = time;
    	  }
    	 void setholdblocktill(int time) {
    		holdblocktill = time;
    	 }
    	void setnolinetill(int time) {
    		 nolinetill = time;
      }

       void setRVWarning(String message, int until) {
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
           return (int) Math.max(50, droptime / speed);
       }

       public boolean GotisRunning() {
           return isRunning;
       }
       public int GetRotateLocktill() {
      	 return RotateLocktill;
        }
       
       public boolean isBoardVisible() {
           return System.currentTimeMillis() >= invisbletill;
       }
         public int Getinvisbletill() {
           return invisbletill;
         }
     
     	 public int Getinvertcontroltill() {
     		return invertcontroltill;
     	 }
     	 public int Getfastdroptill() {
     		return fastdroptill;
     	 }
     	 public int Getslowdroptill() {
     		return slowdroptill;
     	 }
     	  public int Getsinglepiecetill() {
     		return singlepiecetill;
     	  }
     	 public int Getholdblocktill() {
     		return holdblocktill;
     	 }
     	public int Getnolinetill() {
     		return nolinetill;
       }

       public int GetRVuntill() {
           return RVwarningtill;
       }

       public String GetRv() {
           return RVwarning;
       }

     
    	   
     
}

      
