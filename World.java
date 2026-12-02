import java.util.ArrayList;

public class World {
	private Cell[][] grid = new Cell[6][6]; //2D grid of meadow cells
	private ArrayList<String> notes = new ArrayList<>(); //Tracks world milestones/events
	
	//Builds the 6x6 grid and fills every spot with a new Cell.
	public World() {
		for (int r=0; r < grid.length; r++) {
			for (int c = 0; c < grid[0].length; c++) {
				grid[r][c] = new Cell();
			}
		}
		notes.add("Week 7: created 6x6 cell grid");
	}
	
	// Returns the Cell at (row, col), or null if outside the grid.
	public Cell cellAt(int row, int col) {
		if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) {
			return null;
		}
		return grid[row][col];
	}
	
	// Advances the world by one step: grows grass in every cell.
	public void step() {
		for (int r=0; r < grid.length; r++) {
			for (int c= 0; c < grid[0].length; c++) {
				grid[r][c].grow();
			}
		}
	}
}