package fnf.tet;
import java.util.*;



public class RVM {
    final Random random = new Random();
    
    public RVN chooseRevengeVaule() {
    	RVN[] revengevaule = RVN.activeRevengeVaules();
    	return revengevaule[random.nextInt(revengevaule.length)];
    }
    
    public void applyRevenageVaule() {
    	
    }
    
    public void applyRandomRevengeVaule(gamefunction gamefunction) {
    	switch () {
    	case ROTATION_LOCK
    	
    	break;
    	case GARBAGE_ROWS
    
    	break;
    	case HIDDEN_BOARD
		
		break;
    	case INVERTED_CONTROLS
    	
    	break;
    	case FAST_DROP
		
		break;
    	case SLOW_DROP
    	
    	break;
    	case ONE_PIECE
		
		break;
    	case HOLD_BLOCK
    	
    	break;
    	case CLEAR_PIECE
    	
    	break;
    	case X_PIECE
		
    	break;
    	case NO_LINEUP
    	
    	break;
    	case TIMER_PRESSURE
    	
    	break;
    	}
    	
    }
}