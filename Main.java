import javax.swing.SwingUtilities;

public class Main {

    // Starts the Sheep and Wolves simulation UI on the Swing event thread.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new SimDisplay();
            }
        });
    }
}