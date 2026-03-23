import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class ComplaintApp extends JFrame {
    private static final String DATA_FILE = "complaints.dat";
    private List<ComplaintBean> complaints;
    
    private DefaultTableModel tableModel;
    private JTable complaintTable;
    
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<String> categoryChoice; 
    
    public ComplaintApp() {
        // 2. Data Persistence (Deserialization)
        complaints = loadComplaints(); 
        
        // 3. Graphical User Interface (JFC/AWT & Swing)
        setTitle("Crowd-Sourced Campus Complaint Management Application (VIT Bhopal)");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Set up the User Interface components
        initUI();
        
        // 5. Multithreading
        startBackgroundRefresher();
    }
    
    private void initUI() {
        // Main Dashboard: Table displaying active complaints
        String[] columns = {"ID", "Title", "Category", "Upvotes", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Prevent cells from being modified directly
            }
        };
        complaintTable = new JTable(tableModel);
        complaintTable.setRowHeight(25);
        updateTableData();
        
        JScrollPane tableScrollPane = new JScrollPane(complaintTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("Active Complaints Feed"));
        add(tableScrollPane, BorderLayout.CENTER);
        
        // Upvote Section
        JPanel topPanel = new JPanel();
        JButton upvoteButton = new JButton("👍 Upvote Selected Complaint");
        upvoteButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        // 4. Event Handling (Upvote)
        upvoteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = complaintTable.getSelectedRow();
                if (selectedRow != -1) {
                    String id = (String) tableModel.getValueAt(selectedRow, 0);
                    upvoteComplaint(id);
                } else {
                    JOptionPane.showMessageDialog(ComplaintApp.this, "Please select a complaint to upvote.", "No Selection", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        topPanel.add(upvoteButton);
        add(topPanel, BorderLayout.NORTH);
        
        // Submission Panel
        JPanel submissionPanel = new JPanel(new GridBagLayout());
        submissionPanel.setBorder(BorderFactory.createTitledBorder("Submit a New Campus Complaint"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        submissionPanel.add(new JLabel("Complaint Title:"), gbc);
        
        titleField = new JTextField(25);
        gbc.gridx = 1; gbc.gridy = 0;
        submissionPanel.add(titleField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        submissionPanel.add(new JLabel("Detailed Description:"), gbc);
        
        descriptionArea = new JTextArea(4, 25);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        gbc.gridx = 1; gbc.gridy = 1;
        submissionPanel.add(descScroll, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        submissionPanel.add(new JLabel("Category:"), gbc);
        
        // Choice Dropdown equivalent
        String[] categories = {"General", "Hostel issues", "Academics", "Electronics/Vitronix Lab"};
        categoryChoice = new JComboBox<>(categories);
        gbc.gridx = 1; gbc.gridy = 2;
        submissionPanel.add(categoryChoice, gbc);
        
        JButton submitButton = new JButton("Submit Complaint");
        submitButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        submitButton.setBackground(new Color(0, 122, 255));
        submitButton.setForeground(Color.WHITE);
        
        // 4. Event Handling (Submit)
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitComplaint();
            }
        });
        
        gbc.gridx = 1; gbc.gridy = 3;
        submissionPanel.add(submitButton, gbc);
        
        add(submissionPanel, BorderLayout.SOUTH);
    }
    
    private void submitComplaint() {
        String title = titleField.getText().trim();
        String desc = descriptionArea.getText().trim();
        String category = (String) categoryChoice.getSelectedItem();
        
        if (title.isEmpty() || desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title and Description cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Creating a new ComplaintBean object
        ComplaintBean newComplaint = new ComplaintBean();
        newComplaint.setComplaintId("VIT-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        newComplaint.setTitle(title);
        newComplaint.setDescription(desc);
        newComplaint.setCategory(category);
        newComplaint.setStatus("Unresolved");
        newComplaint.setUpvoteCount(0);
        
        complaints.add(newComplaint);
        
        // Serialize data and update UI
        saveComplaints(); 
        updateTableData();
        
        // Reset form
        titleField.setText("");
        descriptionArea.setText("");
        categoryChoice.setSelectedIndex(0);
        
        JOptionPane.showMessageDialog(this, "Your complaint has been successfully recorded!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void upvoteComplaint(String id) {
        for (ComplaintBean c : complaints) {
            if (c.getComplaintId().equals(id)) {
                c.setUpvoteCount(c.getUpvoteCount() + 1);
                break;
            }
        }
        saveComplaints();
        updateTableData();
    }
    
    // Refresh table mapping sorted by upvoteCount
    private void updateTableData() {
        SwingUtilities.invokeLater(() -> {
            tableModel.setRowCount(0);
            
            // Sort list by Upvotes (Descending)
            Collections.sort(complaints, new Comparator<ComplaintBean>() {
                @Override
                public int compare(ComplaintBean c1, ComplaintBean c2) {
                    return Integer.compare(c2.getUpvoteCount(), c1.getUpvoteCount());
                }
            });
            
            for (ComplaintBean c : complaints) {
                Object[] rowData = {
                        c.getComplaintId(),
                        c.getTitle(),
                        c.getCategory(),
                        c.getUpvoteCount(),
                        c.getStatus()
                };
                tableModel.addRow(rowData);
            }
        });
    }
    
    // 2. Data Persistence (Serialization)
    private void saveComplaints() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(complaints);
        } catch (IOException e) {
            System.err.println("Error saving complaints data: " + e.getMessage());
        }
    }
    
    // 2. Data Persistence (Deserialization)
    @SuppressWarnings("unchecked")
    private List<ComplaintBean> loadComplaints() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (List<ComplaintBean>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading complaints data: " + e.getMessage());
            }
        }
        return new ArrayList<>(); // Return empty list if no file exists
    }
    
    // 5. Multithreading
    private void startBackgroundRefresher() {
        // Implement a background Thread using the Runnable interface
        Thread refresherThread = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        // Periodically refresh the complaint list every 10 seconds
                        Thread.sleep(10000); 
                        
                        // Reload data from file to sync changes made by potentially other instances
                        List<ComplaintBean> reloadedData = loadComplaints();
                        if (reloadedData != null) {
                            complaints = reloadedData;
                        }
                        
                        System.out.println("Background Thread: Refreshed UI feed...");
                        updateTableData(); // Update the JTable UI without freezing Main GUI Thread
                        
                    } catch (InterruptedException e) {
                        System.out.println("Refresher thread interrupted.");
                        break;
                    }
                }
            }
        });
        
        refresherThread.setDaemon(true); // Ensures the thread doesn't prevent JVM exit
        refresherThread.start();
    }
    
    public static void main(String[] args) {
        // Apply Nimbus Look-and-Feel for a modern UI (Pluggable Look-and-Feel)
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Nimbus LookAndFeel not natively available. Falling back to default.");
        }
        
        // Safely launch GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            ComplaintApp app = new ComplaintApp();
            app.setLocationRelativeTo(null); // Center on screen
            app.setVisible(true);
        });
    }
}
