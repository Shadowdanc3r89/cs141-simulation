public class Sheep {
    public int energy; // current energy level; dies when <= 0
    public int row;    // current row position on the grid
    public int col;    // current column position on the grid

    // Creates a sheep at (row, col) with starting energy.
    public Sheep(int row, int col) {
        this.energy = 8;
        this.row = row;
        this.col = col;
    }

    // Returns true if this sheep has run out of energy.
    public boolean isDead() {
        return this.energy <= 0;
    }

    // Moves 1 step randomly inside bounds, eats grass, and spends 1 energy.
    public void act(World w) {
        int nextRow = this.row + (int) (Math.random() * 3) - 1;
        int nextCol = this.col + (int) (Math.random() * 3) - 1;

        Cell target = w.cellAt(nextRow, nextCol);
        if (target != null) {
            this.row = nextRow;
            this.col = nextCol;
            this.energy = this.energy + target.eaten();
        }
        this.energy = this.energy - 1;
    }
}