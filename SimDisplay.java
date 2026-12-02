import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class SimDisplay {
    private World world; // simulation model being displayed
    private JFrame frame; // main application window
    private JLabel[][] tiles = new JLabel[6][6]; // visual labels for the 6x6 grid
    private JLabel statusLabel; // shows step count and alive fraction
    private JTextField sheepInput; // starting sheep count chosen by user
    private JTextField wolfInput; // starting wolf count chosen by user
    private Timer timer; // runs automatic steps when playing
    private int stepCount = 0; // tracks how many steps have run

    // Builds the minimal Swing window, grid view, starting controls, and step/run/reset buttons.
    public SimDisplay() {
        frame = new JFrame("Sheep & Wolves (6x6)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(8, 8));

        // Top controls let the user pick starting sheep and wolves before resetting.
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Sheep:"));
        sheepInput = new JTextField("4", 3);
        topPanel.add(sheepInput);

        topPanel.add(new JLabel("Wolves:"));
        wolfInput = new JTextField("2", 3);
        topPanel.add(wolfInput);

        JButton applyBtn = new JButton("New World");
        topPanel.add(applyBtn);

        statusLabel = new JLabel("Step: 0 | Alive: 0.00");
        topPanel.add(statusLabel);
        frame.add(topPanel, BorderLayout.NORTH);

        // Center panel renders the 6x6 grid tiles.
        JPanel gridPanel = new JPanel(new GridLayout(6, 6, 4, 4));
        Font tileFont = new Font("Monospaced", Font.BOLD, 14);
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 6; c++) {
                JLabel cellLabel = new JLabel("", SwingConstants.CENTER);
                cellLabel.setOpaque(true);
                cellLabel.setFont(tileFont);
                cellLabel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                tiles[r][c] = cellLabel;
                gridPanel.add(cellLabel);
            }
        }
        frame.add(gridPanel, BorderLayout.CENTER);

        // Bottom controls let the user step manually, auto-run, or reset.
        JPanel bottomPanel = new JPanel();
        JButton stepBtn = new JButton("Step");
        JButton runBtn = new JButton("Run / Pause");
        JButton resetBtn = new JButton("Reset");
        bottomPanel.add(stepBtn);
        bottomPanel.add(runBtn);
        bottomPanel.add(resetBtn);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Timer advances one step every 500 ms when running automatically.
        timer = new Timer(500, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                advanceStep();
            }
        });

        stepBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                advanceStep();
            }
        });

        runBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (timer.isRunning()) {
                    timer.stop();
                } else {
                    timer.start();
                }
            }
        });

        resetBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                initWorld();
            }
        });

        applyBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                initWorld();
            }
        });

        initWorld();
        frame.setSize(520, 540);
        frame.setVisible(true);
    }

    // Creates a fresh World populated with the user's chosen sheep and wolf counts.
    private void initWorld() {
        world = new World();
        stepCount = 0;

        int sheepCount = parseNonNegative(sheepInput.getText(), 4);
        int wolfCount = parseNonNegative(wolfInput.getText(), 2);

        // Seed some initial grass so sheep have food right away.
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 6; c++) {
                Cell cell = world.cellAt(r, c);
                if (cell != null && Math.random() < 0.5) {
                    cell.grow();
                    cell.grow();
                }
            }
        }

        for (int i = 0; i < sheepCount; i++) {
            int r = (int) (Math.random() * 6);
            int c = (int) (Math.random() * 6);
            world.addAnimal(new Sheep(r, c));
        }

        for (int i = 0; i < wolfCount; i++) {
            int r = (int) (Math.random() * 6);
            int c = (int) (Math.random() * 6);
            world.addAnimal(new Wolf(r, c));
        }

        refreshView();
    }

    // Safely reads an integer input, falling back to a default if blank or invalid.
    private int parseNonNegative(String text, int fallback) {
        try {
            int val = Integer.parseInt(text.trim());
            if (val < 0) {
                return 0;
            }
            return val;
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }

    // Advances the simulation model by one step and updates the display.
    private void advanceStep() {
        world.step();
        stepCount = stepCount + 1;
        refreshView();
    }

    // Reads grass and animal positions from World and refreshes the 6x6 labels.
    private void refreshView() {
        ArrayList<Animal> pack = world.getPack();

        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 6; c++) {
                Cell cell = world.cellAt(r, c);
                int g = 0;
                if (cell != null) {
                    g = cell.getGrass();
                }

                // Shade background lightly based on grass amount (0 to 3).
                int greenTint = 215 + g * 12;
                if (greenTint > 255) {
                    greenTint = 255;
                }
                tiles[r][c].setBackground(new Color(185, greenTint, 185));
                tiles[r][c].setText("G" + g);
            }
        }

        // Overlay S for Sheep and W for Wolf on their current coordinates.
        for (int i = 0; i < pack.size(); i++) {
            Animal a = pack.get(i);
            if (!a.isDead() && a.row >= 0 && a.row < 6 && a.col >= 0 && a.col < 6) {
                if (a instanceof Wolf) {
                    tiles[a.row][a.col].setText("W");
                    tiles[a.row][a.col].setBackground(new Color(245, 195, 195));
                } else if (a instanceof Sheep) {
                    tiles[a.row][a.col].setText("S");
                    tiles[a.row][a.col].setBackground(new Color(255, 250, 200));
                }
            }
        }

        statusLabel.setText(String.format("Step: %d | Alive: %.2f", stepCount, world.fractionAlive()));
    }
}