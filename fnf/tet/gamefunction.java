package fnf.tet;
import java.util.*;

import fnf.tet.blocks.*;

public class gamefunction {

	public static final int BLOCK = 44;
	public static final int COLS = 10;
	public static final int ROWS = 20;
	public static final int WIDTH = COLS * BLOCK;
	public static final int HEIGHT = ROWS * BLOCK;
	private final blockType[][] board = new blockType[ROWS][COLS];
	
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
	private int RVmessagetill;
	private String RVmessage = "";

	private Random random  = new Random();
	
	private blocks current;
	private blocks held;
	
	private boolean Holdable;
	private boolean isRunning;
	
	private int lines;
	private int score;
	private double speed = 1.0;
	 
	
      public void start() {
    	  
    	  for(int row = 0; row < ROWS; row++) {
    	  
          board[row] = new blockType[COLS];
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
          RVmessagetill = 0;
          RVmessage = "";
          isRunning = true;
      
      }
      public void move(int horizontalChange) {
    	  if(isRunning) {
    		  current.x += horizontalChange;
    	  }
    		  
      }
      
      public boolean movable(blocks block, int horizontalChange, int verticalChange, boolean[][] shape){
    	  return !collision(block, current.x + horizontalChange, current.y + verticalChange, shape);
    	  
      }
      
      public boolean collision(blocks block, int horizontalChange, int verticalChange, boolean[][] shape) {
    	  for (int ROWS = 0; ROWS < shape.length; ROWS++) {
              for (int COLS = 0; COLS < shape[ROWS].length; COLS++) {
            	  if(shape[ROWS][COLS]) {
            		  continue;
            	  }
            	  int boardCols = block.x + COLS + horizontalChange;
                  int boardRows = block.y + ROWS + verticalChange;
                  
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
      public void SpawnBlock() {
    	  
      }
      public void lockpiece() {
    	  for (int ROWS = 0; ROWS < current.shape.length; ROWS++) {
              for (int COLS = 0; COLS < current.shape[ROWS].length; COLS++) {
            	  if(current.shape[ROWS][COLS] == 0) {
            		  continue;
            	  }
            	  int boardCols = current.x + COLS;
                  int boardRows = current.y + ROWS;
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
    	  
      }
      
       public void left() {
    	   move(-1);
       }
       
       public void right() {
    	   move(1);
       }
       
        
       public void down(int verticalChange) {
    	  if(isRunning) return; {
    		  
    		if (movable(current, 0, 1, null)) {
    			current.y++;
    		} else {
    			lockpiece();
    		}
    	  }
       }
    	   
       public void drop() {
    	   
    	   if(isRunning) return; {
     		  
       		while (movable(current, 0, 1, null)) {
       			current.y++;
       			rowsdropped++;
       		}
       			lockpiece();
       		}
       	  }
       
       
       
       public boolean[][] rotate(boolean[][] shape) {
    	   boolean[][] rotate = new boolean[shape[0].length][shape.length];
    	   for (int ROWS = 0; ROWS < current.shape.length; ROWS++) {
               for (int COLS = 0; COLS < current.shape[ROWS].length; COLS++) {
            	   rotate[COLS][shape.length - 1 - ROWS] = shape[ROWS][COLS];
               }
    	   }
    	   return rotate;
    	  
    	   }
       
    	   
    	   
     
}
      
       
      
}