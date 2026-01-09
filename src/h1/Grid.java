package h1;

public class Grid {
	private Cell [][] gridArray;
	
	public Grid(Cell[] cells, int gridRows, int gridCols) {
		this.gridArray = new Cell [gridRows][gridCols];
		
		for(int i = 0; i < gridRows; i ++) {
			for(int j = 0; j < gridCols; j ++) {
				gridArray[i][j] = new Cell(i, j);
			}
		}
		
		for(int i = 0; i < cells.length; i ++) {
			int r = cells[i].getIndexRow();
			int c = cells[i].getIndexCol();
			
			if (r >= 0 && r < gridRows && c >= 0 && c < gridCols) {
				this.gridArray[r][c].setAlive(true);
			}
		}
		
		for (int i = 0; i < gridRows; i++) {
	        for (int j = 0; j < gridCols; j++) {
	            this.gridArray[i][j].countLivingNeighbors(this.gridArray);
	        }
	    }
	
	}
	
	public Cell[][] getGridArray() {
	    return gridArray;
	}

	public void setGridArray(Cell[][] gridArray) {
	    this.gridArray = gridArray;
	}
	
	public void computeNextGen() {
		for (int i = 0; i < gridArray.length; i++) {
	        for (int j = 0; j < gridArray[0].length; j++) {
	            Cell c = gridArray[i][j];
	            boolean nextState = c.isAliveNextGen(); 
	            c.setAlive(nextState);
	        }
	    }
		
		for (int i = 0; i < gridArray.length; i++) {
	        for (int j = 0; j < gridArray[0].length; j++) {
	        	gridArray[i][j].countLivingNeighbors(gridArray);
	        }
	    }
	}
	
	public void computeGeneration(int n) {
		for (int i = 0; i < n; i++) {
	        computeNextGen();
	    }
	}
	
}

