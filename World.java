import java.util.ArrayList;

public class World {
    private Cell[][] grid = new Cell[6][6]; // 2D grid of meadow cells
    private ArrayList<Animal> pack = new ArrayList<>(); // all active sheep and wolves
    private ArrayList<String> notes = new ArrayList<>(); // tracks world milestones/events

    // Builds the 6x6 grid and fills every spot with a new Cell.
    public World() {
        for (int r = 0; r < grid.length; r++) {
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

    // Adds a Sheep or Wolf to the simulation list.
    public void addAnimal(Animal a) {
        pack.add(a);
    }

    // Returns the list of animals in the world for display rendering.
    public ArrayList<Animal> getPack() {
        return pack;
    }

    // Eats and removes one living Sheep at (row, col) if present; returns true if eaten.
    public boolean eatSheepAt(int row, int col) {
        for (int i = 0; i < pack.size(); i++) {
            Animal a = pack.get(i);
            if (a instanceof Sheep && !a.isDead() && a.row == row && a.col == col) {
                pack.remove(i);
                return true;
            }
        }
        return false;
    }

    // Returns the fraction of animals currently alive as a double.
    public double fractionAlive() {
        if (pack.size() == 0) {
            return 0.0;
        }
        int alive = 0;
        for (int i = 0; i < pack.size(); i++) {
            if (!pack.get(i).isDead()) {
                alive = alive + 1;
            }
        }
        return (double) alive / pack.size();
    }

    // Advances the world by one step: grows grass, lets animals act, and removes dead ones.
    public void step() {
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                grid[r][c].grow();
            }
        }

        // Snapshot initial count and check i < pack.size() in case a wolf removes a sheep mid-loop.
        int startSize = pack.size();
        for (int i = 0; i < startSize && i < pack.size(); i++) {
            pack.get(i).act(this);
        }

        // Walk backward when removing dead animals so shifting indices are never skipped.
        for (int i = pack.size() - 1; i >= 0; i--) {
            if (pack.get(i).isDead()) {
                pack.remove(i);
            }
        }
    }
}