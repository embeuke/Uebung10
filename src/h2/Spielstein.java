package h2;

public class Spielstein {
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;
	
	public int getCurrentRow() {
		return currentRow;
	}
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}
	public int getCurrentCol() {
		return currentCol;
	}
	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}
	public Spielbrett getBrett() {
		return brett;
	}
	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}
	
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		currentRow = indexRow;
		currentCol = indexCol;
		this.brett = brett;
	}
	
	private boolean movesOut() {
		int i = this.getCurrentRow();
		int j = this.getCurrentCol();
		Feld a = this.getBrett().getBrett()[i][j];
		
		if(a.getDirection() == 'U' && i == 0) {
			return true;
		} else if(a.getDirection() == 'L' && j == 0) {
			return true;
		} else if(a.getDirection() == 'D' && this.getBrett().getDim()-1 == i) {
			return true;
		} else if(a.getDirection() == 'R' && this.getBrett().getDim()-1 == j) {
			return true;
		}
		
		return false;
		
	}
	
	public void go(int n) {
		while(n > 0) {
			n --;
			int i = this.getCurrentRow();
		    int j = this.getCurrentCol();
		    Feld b = this.getBrett().getBrett()[i][j];
		    
		    if (b.isBoese() == true) {
		    	continue;
		    }
		    
		    if(movesOut() == true) {
		    	continue;
		    }
			
		    switch (b.getDirection()) {
		    
		    case 'U':
		    	this.setCurrentRow(currentRow -1);
		    	break;
		    	
		    case 'D':
		    	this.setCurrentRow(currentRow +1);
		    	break;
		    	
		    case 'L':
		    	this.setCurrentCol(currentCol -1);
		    	break;
		    	
		    case 'R':
		    	this.setCurrentCol(currentCol +1);
		    	break;
		    }
		    
		}
	}
}
