import javax.swing.*;
import java.awt.*;
import java.io.IOException;


public class Main {

    private JTextArea OutputArea;
    private JButton LoadProductDataButton;
    private JButton SaveProductDataButton;



    public main(){
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,600);
        frame.setResizable(false);
        frame.setTitle("Product Sales Application");
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


    }

      import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

    public class ProductSalesApp extends JFrame {
        // UI Components
        private JTextArea textArea;
        private JLabel yearsProcessedLabel;
        private JButton loadButton;
        private JButton saveButton;
        private JButton clearButton;

        // Data storage
        private double[] salesData;
        private double salesLimit = 400; // Set your sales limit here
        private int yearsProcessed = 0;

        // Calculated values
        private double totalSales;
        private double averageSales;
        private int salesOverLimit;
        private int salesUnderLimit;

        public ProductSalesApp() {
            setTitle("Product Sales Data Manager");
            setSize(600, 500);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new BorderLayout());

            // Initialize sample sales data (replace with actual data source)
            initializeSalesData();

            // Create menu bar
            createMenuBar();

            // Create main panel
            JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // Create text area with scroll pane
            textArea = new JTextArea(15, 40);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            mainPanel.add(scrollPane, BorderLayout.CENTER);

            // Create button panel
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

            loadButton = new JButton("Load Products Data");
            saveButton = new JButton("Save Product Data");
            clearButton = new JButton("Clear");

            loadButton.addActionListener(e -> loadProductData());
            saveButton.addActionListener(e -> saveProductData());
            clearButton.addActionListener(e -> clearData());

            buttonPanel.add(loadButton);
            buttonPanel.add(saveButton);
            buttonPanel.add(clearButton);

            // Create status panel
            JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            yearsProcessedLabel = new JLabel("Years Processed: 0");
            statusPanel.add(yearsProcessedLabel);

            // Add components to main panel
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);

            // Add panels to frame
            add(mainPanel, BorderLayout.CENTER);
            add(statusPanel, BorderLayout.SOUTH);

            setLocationRelativeTo(null);
        }

        private void initializeSalesData() {
            // Sample data - replace with actual data loading from memory/file
            salesData = new double[]{250, 380, 450, 320, 490, 280, 410, 350};
        }

        private void createMenuBar() {
            JMenuBar menuBar = new JMenuBar();

            // File Menu
            JMenu fileMenu = new JMenu("File");
            JMenuItem exitItem = new JMenuItem("Exit");
            exitItem.addActionListener(e -> {
                int choice = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to exit?",
                        "Exit",
                        JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            });
            fileMenu.add(exitItem);

            // Tools Menu
            JMenu toolsMenu = new JMenu("Tools");

            JMenuItem loadItem = new JMenuItem("Load Product Data");
            loadItem.addActionListener(e -> loadProductData());

            JMenuItem saveItem = new JMenuItem("Save Product Data");
            saveItem.addActionListener(e -> saveProductData());

            JMenuItem clearItem = new JMenuItem("Clear");
            clearItem.addActionListener(e -> clearData());

            toolsMenu.add(loadItem);
            toolsMenu.add(saveItem);
            toolsMenu.addSeparator();
            toolsMenu.add(clearItem);

            menuBar.add(fileMenu);
            menuBar.add(toolsMenu);

            setJMenuBar(menuBar);
        }

        private void loadProductData() {
            if (salesData == null || salesData.length == 0) {
                JOptionPane.showMessageDialog(this,
                        "No sales data available in memory!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Calculate statistics
            calculateStatistics();

            // Display results in text area
            displayResults();

            // Update years processed label
            yearsProcessed = salesData.length;
            yearsProcessedLabel.setText("Years Processed: " + yearsProcessed);
        }

        private void calculateStatistics() {
            totalSales = 0;
            salesOverLimit = 0;
            salesUnderLimit = 0;

            for (double sale : salesData) {
                totalSales += sale;
                if (sale > salesLimit) {
                    salesOverLimit++;
                } else {
                    salesUnderLimit++;
                }
            }

            averageSales = (salesData.length > 0) ? totalSales / salesData.length : 0;
        }

        private void displayResults() {
            StringBuilder sb = new StringBuilder();
            sb.append("DATA LOG\n");
            sb.append("*".repeat(40)).append("\n");
            sb.append(String.format("Total Sales: %.0f\n", totalSales));
            sb.append(String.format("Average Sales: %.0f\n", averageSales));
            sb.append(String.format("Sales over limit: %d\n", salesOverLimit));
            sb.append(String.format("Sales under limit: %d\n", salesUnderLimit));
            sb.append("*".repeat(40)).append("\n");

            textArea.setText(sb.toString());
        }

        private void saveProductData() {
            if (textArea.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No data to save! Please load product data first.",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            try (FileWriter writer = new FileWriter("data.txt")) {
                writer.write(textArea.getText());
                JOptionPane.showMessageDialog(this,
                        "Data successfully saved to data.txt",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this,
                        "Error saving file: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        private void clearData() {
            textArea.setText("");
            yearsProcessedLabel.setText("Years Processed: 0");
            yearsProcessed = 0;
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {
                ProductSalesApp app = new ProductSalesApp();
                app.setVisible(true);
            });
        }
    }



        public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,600);
        frame.setResizable(false);
        frame.setTitle("Product Sales Application");
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);





    }
}