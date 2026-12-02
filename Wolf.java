public class Wolf extends Animal {

    // Creates a Wolf at (row, col) with starting energy 12.
    public Wolf(int row, int col) {
        super(12, row, col);
    }

    // Moves 1 step randomly, hunts a sheep on that cell if present, and spends 1 energy.
    public void act(World w) {
        int nextRow = this.row + (int) (Math.random() * 3) - 1;
        int nextCol = this.col + (int) (Math.random() * 3) - 1;

        if (w.cellAt(nextRow, nextCol) != null) {
            this.row = nextRow;
            this.col = nextCol;
            if (w.eatSheepAt(this.row, this.col)) {
                this.energy = this.energy + 6;
            }
        }
        this.energy = this.energy - 1;
    }
}