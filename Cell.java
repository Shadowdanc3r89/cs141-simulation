public class Cell {
	private int grass; // grass level in this cell (0 to 3)
	
	// Initializes a new cell with 0 grass.
	public Cell() {
		this.grass = 0;
	}
	
	public int getGrass() {
		return this.grass;
	}
	
	// Grows grass by 1 per step, capped at 3.
	public void grow() {
		if (this.grass < 3) {
			this.grass = this.grass + 1;
		}
	}
	
	// Resets grass to 0 when eaten and returns how much was there.
	public int eaten() {
		int taken = this.grass;
		this.grass = 0;
		return taken;
	}
}