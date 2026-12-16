package fnf.tet;
import java.util.*;



public class RVM {
	 private static final long duration_RV = 30_000;
	 
    final Random random = new Random();
    
    public RVN chooseRevengeVaule() {
    	RVN[] revengevaule = RVN.activeRevengeVaules();
    	return revengevaule[random.nextInt(revengevaule.length)];
    }
    
    public void applyRevenageVaule(gamefunction game) {
    	
    RVN revenge = chooseRevengeVaule();
    	applyRandomRevengeVaule(revenge, game);
    }
    
    public void applyRandomRevengeVaule(RVN revenge, gamefunction game) {
    	
    	long now = System.currentTimeMillis();
    	long duration_RVtillend = (now + duration_RV);
    	switch (revenge) {
    	case ROTATION_LOCK:
            game.setRotationLockedUntil(duration_RVtillend);
            game.setRVWarning("Rotation locked", duration_RVtillend);
    	
    	break;
    	case X_PIECE:
    		game.queueXblock();
            game.setRVWarning("Next piece is X-shaped", (int) (now + 3_000));
    
    	break;
    	case HIDDEN_BOARD:
            game.setBoardInvisibleUntil(duration_RVtillend);
            game.setRVWarning("Board hidden", duration_RVtillend);
		break;
    	case INVERTED_CONTROLS:
    		game.setControlsInvertedUntil(duration_RVtillend);
            game.setRVWarning("Controls inverted", duration_RVtillend);
    	break;
    	case FAST_DROP:
    		game.setDropSpeed(2.0, duration_RVtillend);
            game.setRVWarning("Pieces falling faster", duration_RVtillend);
		break;
    	case SLOW_DROP:
    		game.setDropSpeed(0.5, duration_RVtillend);
            game.setRVWarning("Pieces falling slower", duration_RVtillend);
    	break;
    	
    	//scrapped
    	
    	//case ONE_PIECE
		
		//break;
    	//case HOLD_BLOCK
    	
    	//break;
    	//case CLEAR_PIECE
    	
    	//break;
    	//case GARBAGE_ROWS
		
    	//break;
    	//case NO_LINEUP
    	
    	//break;
    	//case TIMER_PRESSURE
    	
    	//break;
    	}
    	}
    	
    }
