package h1;

public class Cell {
	
	private int indexRow;
	private int indexCol;
	private boolean alive;
	private int numLivingNeighbors;
	private boolean isAliveNextGen;
	
	public Cell(int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
	}
	
	public Cell(int indexRow, int indexCol) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
	}
	
	
	public int getIndexRow() {
		return indexRow;
	}

	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}

	public int getIndexCol() {
		return indexCol;
	}

	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}

	public boolean isAlive() {
		return alive;
	}

	public void setAlive(boolean alive) {
		this.alive = alive;
	}

	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}

	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}

	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}

	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
	
	private void decideNextStatus() {
		if (this.isAlive() && (this.getNumLivingNeighbors() == 2 || this.getNumLivingNeighbors() == 3)) {
            setAliveNextGen(true);
        }
        else if (!this.isAlive() && this.getNumLivingNeighbors() == 3) {
            setAliveNextGen(true);
        }
        else {
            setAliveNextGen(false);
        }
	}
	
	public void countLivingNeighbors(Cell [][] gridArray) {
		int count = 0;
		
		for(int i = -1; i <= 1; i ++) {
			for(int j = -1; j <= 1; j ++) {
				if (i == 0 && j == 0) {
		            continue;
		        }
				
				int checkRow = this.indexRow + i;
				int checkCol = this.indexCol + j;
				
				if (checkRow >= 0 && checkRow < gridArray.length && 
			        checkCol >= 0 && checkCol < gridArray[0].length) {
					if (gridArray[checkRow][checkCol].isAlive()) {
					    count++;
					}  
			    }
			}
		}
		this.setNumLivingNeighbors(count);
		this.decideNextStatus();
	}
	
}

















