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
 
          current = random ();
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
      
      public void movable(blocks block, int horizontalChange, int verticalChange){
    	  
    	  
      }
      
      public void collision() {
    	  
      }
      
       public void left() {
    	   move(-1);
       }
       
       public void right() {
    	   move(1);
       }
       
         public void lockpiece()
         {
        	 
         }
       public void down(int verticalChange) {
    	  if(isRunning) return; {
    		  
    		if (movable) {
    			current.y++;
    		} else {
    			lockpiece();
    		}
    	  }
       }
    	   
       public void drop() {
    	   
    	   if(isRunning) return; {
     		  
       		while (Holdable) {
       			current.y++;
       			rowsdropped++;
       		}
       			lockpiece();
       		}
       	  }
       
       
       
       public void rotate() {
    	   if(isRunning) {
    		  int i = matrix.length;
    		  boolean[][] = 
    	   }
       
    	   
    	   
     
}
      
       
      
}