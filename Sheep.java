public class Sheep extends Animal {

    // Creates a Sheep at (row, col) with starting energy 8.
    public Sheep(int row, int col) {
        super(8, row, col);
    }

    // Moves 1 step randomly, eats grass if in bounds, spends 1 energy, and can breed.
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

        if (this.energy >= 15) {
            this.energy = this.energy - 5;
            w.addAnimal(new Sheep(this.row, this.col));
        }
    }
}