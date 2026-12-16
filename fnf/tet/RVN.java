package fnf.tet;

/**
 * Catalog of possible gameplay penalties and their user-facing descriptions.
 */
public enum RVN {
    ROTATION_LOCK("Rotation is locked temporarily"),
    GARBAGE_ROWS("Extra rows are added at the bottom"),
    HIDDEN_BOARD("The board is hidden temporarily"),
    INVERTED_CONTROLS("Controls are inverted temporarily"),
    FAST_DROP("Pieces fall faster temporarily"),
    SLOW_DROP("Pieces fall slower temporarily"),
    ONE_PIECE("All pieces set to one type temporarily"),
    HOLD_BLOCK("Disables the hold feature temporarily"),
    CLEAR_PIECE("Clears the board of one type of piece"),
    X_PIECE("Get on X shaped piece to placed"),
    NO_LINEUP("Lineing up will not make blocks dissapear temporarily"),
    TIMER_PRESSURE("Get three lines in a set time limit or game over");

    private final String description;
    
    private static final RVN[] ACTIVE_REVENEGEVAULE = {
    		ROTATION_LOCK,
    		//GARBAGE_ROWS,
    		HIDDEN_BOARD,
    		INVERTED_CONTROLS,
    		FAST_DROP,
    		SLOW_DROP,
    		//ONE_PIECE,
    		//HOLD_BLOCK,
    		//CLEAR_PIECE,
    		X_PIECE,
    		//NO_LINEUP,
    		//TIMER_PRESSURE
    };
    
    RVN(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    
    public static RVN[] activeRevengeVaules() {
    	 return ACTIVE_REVENEGEVAULE.clone();
    }
}