public abstract class Animal {
    protected int energy; // shared energy level; dies when <= 0
    protected int row;    // current row position on the grid
    protected int col;    // current column position on the grid

    // Initializes shared fields for any animal at (row, col).
    public Animal(int energy, int row, int col) {
        this.energy = energy;
        this.row = row;
        this.col = col;
    }

    // Returns true if this animal has no energy left.
    public boolean isDead() {
        return this.energy <= 0;
    }

    // Subclasses define how they act during a simulation step.
    public abstract void act(World w);
}