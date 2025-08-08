import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatsCalculator extends JFrame {

    private JTextField inputField;
    private JTextArea outputArea;
    private JButton meanButton, medianButton, modeButton, clearButton;

    public StatsCalculator() {
    	setResizable(false);
        setTitle("Mean, Median, Mode Calculator");
        setSize(600, 600);  // Increased frame size
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Set layout
        getContentPane().setLayout(new BorderLayout(15, 15));  // More gaps
        getContentPane().setBackground(new Color(60, 63, 65)); // Dark background

        // Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(43, 43, 43));
        inputPanel.setLayout(new BorderLayout(10, 10));  // More spacing

        JLabel inputLabel = new JLabel("Enter numbers (comma or space separated): ");
        inputLabel.setForeground(Color.WHITE);
        inputLabel.setFont(new Font("Arial", Font.BOLD, 20));  // Bigger font
        inputPanel.add(inputLabel, BorderLayout.NORTH);

        inputField = new JTextField();
        inputField.setFont(new Font("Consolas", Font.PLAIN, 22));  // Bigger font
        inputField.setPreferredSize(new Dimension(500, 40)); // Bigger height
        inputPanel.add(inputField, BorderLayout.CENTER);

        getContentPane().add(inputPanel, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(60, 63, 65));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 20)); // More spacing and centered

        meanButton = new JButton("Mean");
        medianButton = new JButton("Median");
        modeButton = new JButton("Mode");
        clearButton = new JButton("Clear");

        Color btnColor = new Color(75, 110, 175);
        meanButton.setBackground(btnColor);
        medianButton.setBackground(btnColor);
        modeButton.setBackground(btnColor);
        clearButton.setBackground(new Color(200, 70, 70));

        meanButton.setForeground(Color.WHITE);
        medianButton.setForeground(Color.WHITE);
        modeButton.setForeground(Color.WHITE);
        clearButton.setForeground(Color.WHITE);

        meanButton.setFocusPainted(false);
        medianButton.setFocusPainted(false);
        modeButton.setFocusPainted(false);
        clearButton.setFocusPainted(false);

        Font btnFont = new Font("Arial", Font.BOLD, 20);  // Bigger font for buttons
        meanButton.setFont(btnFont);
        medianButton.setFont(btnFont);
        modeButton.setFont(btnFont);
        clearButton.setFont(btnFont);

        Dimension btnSize = new Dimension(130, 50);  // Bigger buttons
        meanButton.setPreferredSize(btnSize);
        medianButton.setPreferredSize(btnSize);
        modeButton.setPreferredSize(btnSize);
        clearButton.setPreferredSize(btnSize);

        buttonPanel.add(meanButton);
        buttonPanel.add(medianButton);
        buttonPanel.add(modeButton);
        buttonPanel.add(clearButton);

        getContentPane().add(buttonPanel, BorderLayout.CENTER);

        // Output panel
        outputArea = new JTextArea(8, 40);  // More rows and wider
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 20));  // Bigger font
        outputArea.setEditable(false);
        outputArea.setBackground(new Color(43, 43, 43));
        outputArea.setForeground(Color.WHITE);
        outputArea.setBorder(BorderFactory.createLineBorder(new Color(75, 110, 175), 3));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setPreferredSize(new Dimension(580, 150)); // Bigger scroll area
        getContentPane().add(scrollPane, BorderLayout.SOUTH);

        // Button Actions
        meanButton.addActionListener(e -> calculateMean());
        medianButton.addActionListener(e -> calculateMedian());
        modeButton.addActionListener(e -> calculateMode());
        clearButton.addActionListener(e -> clearFields());
    }

    private List<Double> parseInput() {
        String text = inputField.getText().trim();
        if (text.isEmpty())
            return null;

        String[] parts = text.split("[,\\s]+"); // split by comma or whitespace
        List<Double> numbers = new ArrayList<>();
        try {
            for (String part : parts) {
                numbers.add(Double.parseDouble(part));
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers separated by commas or spaces.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return numbers;
    }

    private void calculateMean() {
        List<Double> numbers = parseInput();
        if (numbers == null)
            return;

        double sum = 0;
        for (double num : numbers)
            sum += num;
        double mean = sum / numbers.size();

        outputArea.setText("Mean: " + String.format("%.3f", mean));
    }

    private void calculateMedian() {
        List<Double> numbers = parseInput();
        if (numbers == null)
            return;

        Collections.sort(numbers);
        double median;
        int n = numbers.size();
        if (n % 2 == 1) {
            median = numbers.get(n / 2);
        } else {
            median = (numbers.get(n / 2 - 1) + numbers.get(n / 2)) / 2;
        }

        outputArea.setText("Median: " + String.format("%.3f", median));
    }

    private void calculateMode() {
        List<Double> numbers = parseInput();
        if (numbers == null)
            return;

        Map<Double, Integer> freqMap = new HashMap<>();
        for (double num : numbers) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        int maxFreq = Collections.max(freqMap.values());
        List<Double> modes = new ArrayList<>();

        for (Map.Entry<Double, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() == maxFreq && maxFreq > 1) {
                modes.add(entry.getKey());
            }
        }

        if (modes.isEmpty()) {
            outputArea.setText("No mode (all numbers occur only once).");
        } else {
            outputArea.setText("Mode(s): " + modes);
        }
    }

    private void clearFields() {
        inputField.setText("");
        outputArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StatsCalculator calc = new StatsCalculator();
            calc.setVisible(true);
        });
    }
}
