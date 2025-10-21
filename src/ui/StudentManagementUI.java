package ui;

import model.Student;
import dao.StudentDAO;
import report.StudentReport;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class StudentManagementUI extends JFrame {
    private StudentDAO studentDAO;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JTextField idField, nameField, emailField, courseField, yearField, gpaField;
    private JTextField startIdField, endIdField;
    private Map<String, Color> themeColors;

    public StudentManagementUI() {
        studentDAO = new StudentDAO();
        initializeThemeColors();
        initializeUI();
        loadStudentData();
    }

    private void initializeThemeColors() {
        themeColors = new HashMap<>();
        themeColors.put("theme-blue", new Color(173, 216, 230)); // Light Blue
        themeColors.put("theme-green", new Color(144, 238, 144)); // Light Green
        themeColors.put("theme-purple", new Color(216, 191, 216)); // Light Purple
        themeColors.put("theme-orange", new Color(255, 218, 185)); // Light Orange
        themeColors.put("theme-red", new Color(255, 182, 193)); // Light Red
    }

    private void initializeUI() {
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);

        // Main panel with background image
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Create a gradient background
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(240, 248, 255);
                Color color2 = new Color(230, 240, 255);
                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));

        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center - Student Table
        JPanel tablePanel = createTablePanel();
        mainPanel.add(new JScrollPane(tablePanel), BorderLayout.CENTER);

        // Left - Form Panel
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.WEST);

        // Right - Report Panel
        JPanel reportPanel = createReportPanel();
        mainPanel.add(reportPanel, BorderLayout.EAST);

        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        
        JLabel titleLabel = new JLabel("STUDENT MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        headerPanel.add(titleLabel);
        return headerPanel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student Records"));
        panel.setBackground(Color.WHITE);

        // Table model
        String[] columns = {"ID", "Name", "Email", "Course", "Year", "GPA"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(30);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displaySelectedStudent();
            }
        });

        // Custom renderer for alternating row colors
        studentTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(new Color(240, 240, 240));
                    } else {
                        c.setBackground(Color.WHITE);
                    }
                }
                
                return c;
            }
        });

        panel.add(new JScrollPane(studentTable), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        panel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Form fields
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        idField = new JTextField(15);
        idField.setEditable(false);
        panel.add(idField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(15);
        panel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Course:"), gbc);
        gbc.gridx = 1;
        courseField = new JTextField(15);
        panel.add(courseField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Year:"), gbc);
        gbc.gridx = 1;
        yearField = new JTextField(15);
        panel.add(yearField, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(new JLabel("GPA:"), gbc);
        gbc.gridx = 1;
        gpaField = new JTextField(15);
        panel.add(gpaField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        buttonPanel.setBackground(new Color(245, 245, 245));

        JButton addButton = createStyledButton("Add", new Color(46, 204, 113));
        JButton updateButton = createStyledButton("Update", new Color(52, 152, 219));
        JButton deleteButton = createStyledButton("Delete", new Color(231, 76, 60));
        JButton clearButton = createStyledButton("Clear", new Color(149, 165, 166));

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        clearButton.addActionListener(e -> clearForm());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private JPanel createReportPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Generate Report"));
        panel.setBackground(new Color(245, 245, 245));
        panel.setPreferredSize(new Dimension(250, 200));

        JPanel rangePanel = new JPanel(new GridLayout(4, 1, 5, 5));
        rangePanel.setBackground(new Color(245, 245, 245));

        rangePanel.add(new JLabel("Start ID:"));
        startIdField = new JTextField();
        rangePanel.add(startIdField);

        rangePanel.add(new JLabel("End ID:"));
        endIdField = new JTextField();
        rangePanel.add(endIdField);

        JButton generateReportButton = createStyledButton("Generate PDF Report", new Color(155, 89, 182));
        generateReportButton.addActionListener(e -> generateReport());

        panel.add(rangePanel, BorderLayout.CENTER);
        panel.add(generateReportButton, BorderLayout.SOUTH);

        return panel;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }

    private void loadStudentData() {
        tableModel.setRowCount(0);
        List<Student> students = studentDAO.getAllStudents();
        for (Student student : students) {
            addStudentToTable(student);
        }
    }

    private void addStudentToTable(Student student) {
        tableModel.addRow(new Object[]{
            student.getId(),
            student.getName(),
            student.getEmail(),
            student.getCourse(),
            student.getYear(),
            student.getGpa()
        });
    }

    private void displaySelectedStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow >= 0) {
            idField.setText(tableModel.getValueAt(selectedRow, 0).toString());
            nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
            emailField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            courseField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            yearField.setText(tableModel.getValueAt(selectedRow, 4).toString());
            gpaField.setText(tableModel.getValueAt(selectedRow, 5).toString());
        }
    }

    private void addStudent() {
        try {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String course = courseField.getText().trim();
            int year = Integer.parseInt(yearField.getText().trim());
            double gpa = Double.parseDouble(gpaField.getText().trim());

            if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Student student = new Student(0, name, email, course, year, gpa);
            if (studentDAO.addStudent(student)) {
                addStudentToTable(student);
                clearForm();
                JOptionPane.showMessageDialog(this, "Student added successfully!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid year and GPA", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        try {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a student to update", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String course = courseField.getText().trim();
            int year = Integer.parseInt(yearField.getText().trim());
            double gpa = Double.parseDouble(gpaField.getText().trim());

            Student student = new Student(id, name, email, course, year, gpa);
            if (studentDAO.updateStudent(student)) {
                loadStudentData();
                clearForm();
                JOptionPane.showMessageDialog(this, "Student updated successfully!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid data", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id = Integer.parseInt(idField.getText());
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this student?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (studentDAO.deleteStudent(id)) {
                loadStudentData();
                clearForm();
                JOptionPane.showMessageDialog(this, "Student deleted successfully!");
            }
        }
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        courseField.setText("");
        yearField.setText("");
        gpaField.setText("");
        studentTable.clearSelection();
    }

    private void generateReport() {
        try {
            int startId = startIdField.getText().isEmpty() ? 1 : Integer.parseInt(startIdField.getText());
            int endId = endIdField.getText().isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(endIdField.getText());

            StudentReport report = new StudentReport();
            boolean success = report.generateStudentReport(studentDAO.getStudentsByIdRange(startId, endId));
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Report generated successfully!\nSaved as: student_report.pdf", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Error generating report. Please check if JasperReports is configured properly.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid ID numbers", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}