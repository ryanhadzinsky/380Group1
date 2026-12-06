/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.github.group1.guitarportal380;

/**
 *
 * @author imart
 */
public class portalFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(portalFrame.class.getName());

    
    
    
private LoginPage newLoginView;

private final javax.swing.JTextArea cartSummary =
        new javax.swing.JTextArea();

private String registrationId = "";
private String studentName = "";
private String loginUsername = "";
private String difficulty = "";
private String selectedClass = "";
private String selectedInstructor = "";

private static final java.nio.file.Path EXCEL_PATH =
        java.nio.file.Paths.get(
                System.getProperty("user.home"),
                "GuitarPortalData",
                "students.xlsx");

    
    /**
     * Creates new form portalFrame
     */
    public portalFrame() {
        initComponents();
        
        
// Replace the OLD login panel with the NEW LoginPage UI.
newLoginView = new LoginPage();

javax.swing.JPanel loginScreen =
        newLoginView.attachToPortal(this);

// Remove the old login screen permanently from CardLayout.
getContentPane().remove(loginPanel);

// Add the new login screen with the original card name.
getContentPane().add(loginScreen, "card2");

// The separate JFrame is no longer needed.
newLoginView.dispose();

// Configure the shopping cart's existing scroll pane.
cartSummary.setEditable(false);
cartSummary.setFont(new java.awt.Font(
        "Monospaced", java.awt.Font.PLAIN, 16));

setupCart();

// Add navigation to the difficulty buttons.
Beginner.addActionListener(
        e -> chooseDifficulty("Beginner", "card8"));

jToggleButton2.addActionListener(
        e -> chooseDifficulty("Intermediate", "card9"));

jToggleButton3.addActionListener(
        e -> chooseDifficulty("Advanced", "card10"));



// Staff navigation and class lists.
advancedButton.addActionListener(e -> showStaffList("Advanced"));
backToClassOverview.addActionListener(e -> showCard("card3"));
backToClassOverview2.addActionListener(e -> showCard("card3"));

boxClasses.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
    "All Classes", "Scales", "Barre Chords", "Intermediate Theory"
}));

boxClasses1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
    "All Classes", "Composition", "Fingerstyle Techniques", "Advanced Theory"
}));

boxClasses1.addActionListener(e -> {
    if (!loggedInStaff.isBlank()) showStaffList("Advanced");
});

// The three instructor accounts.
cmbInstructor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
    "Select Instructor", "Dr. Smith", "Prof. Lee", "Ms. Garcia"
}));

// Payment processing is NOT implemented: don't accept card data.
cardTextField.setEnabled(false);
cvvTextField.setEnabled(false);
billingAddressTextField.setEnabled(false);
zipCodeTextField.setEnabled(false);

cardTextField.setToolTipText("Registration demo: no payment processed");
cvvTextField.setToolTipText("Registration demo: no payment processed");

// Create staff accounts if they do not already exist.
try {
    java.util.Map<String, String> created = PortalStore.seedStaff();

    if (!created.isEmpty()) {
        StringBuilder credentials = new StringBuilder(
             "GUITAR HUB LOGIN CREDENTIALS\n"
    + "--------------------------------\n\n"
    + "STUDENT LOGIN\n"
    + "Username: Any student username\n"
    + "Password: student123\n\n"
    + "STAFF LOGIN\n");

        created.forEach((u, p) -> credentials.append(u)
            .append(" : ").append(p).append("\n"));

        java.awt.EventQueue.invokeLater(() ->
            javax.swing.JOptionPane.showMessageDialog(this,
                credentials.toString(),
                "Staff credentials",
                javax.swing.JOptionPane.INFORMATION_MESSAGE));
    }
} catch (Exception ex) {
    showError(ex);
}


        java.awt.Dimension size = new java.awt.Dimension(1000, 700);
        for (java.awt.Component c : getContentPane().getComponents()) {
            if (c instanceof javax.swing.JPanel) {
                c.setPreferredSize(size);
            }
        }
        
        setUpPanelClicks();
        showCard("card2");
        pack();
        setLocationRelativeTo(null); // optional: center the window
 
    }
    
        
        //Panel event listener
        
private void showCard(String card) {
    ((java.awt.CardLayout) getContentPane().getLayout())
            .show(getContentPane(), card);
}

// Clicking a course records it before showing instructors.
private void makeClickable(
        java.awt.Component component, String className) {

    component.addMouseListener(
            new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            chooseClass(className);
        }
    });

    component.setCursor(
            java.awt.Cursor.getPredefinedCursor(
                    java.awt.Cursor.HAND_CURSOR));
}

private void setUpPanelClicks() {

    // Beginner classes
    makeClickable(guitarBasicsPanel, "Guitar Basics");
    makeClickable(guitarBasicsLabel, "Guitar Basics");

    makeClickable(commonChordsPanel, "Common Chords");
    makeClickable(commonChordsLabel, "Common Chords");

    makeClickable(basicTheoryPanel, "Basic Theory");
    makeClickable(basicTheoryLabel, "Basic Theory");

    // Intermediate classes
    makeClickable(scalesPanel, "Scales");
    makeClickable(scalesLabel, "Scales");

    makeClickable(barreChordsPanel, "Barre Chords");
    makeClickable(barreChordsLabel, "Barre Chords");

    makeClickable(
            intermediateTheoryPanel, "Intermediate Theory");
    makeClickable(
            intermediateTheoryLabel, "Intermediate Theory");

    // Advanced classes
    makeClickable(compositionPanel, "Composition");
    makeClickable(composition, "Composition");

    makeClickable(fingerstyleTechniques, "Fingerstyle Techniques");
    makeClickable(fingerstyle, "Fingerstyle Techniques");

    makeClickable(advancedTheoryPanel, "Advanced Theory");
    makeClickable(advancedTheory, "Advanced Theory");
}



// Fields and methods belong inside portalFrame, OUTSIDE its constructor.
private javax.swing.JTable cartTable;
private javax.swing.JLabel cartTotalLabel;
private java.util.List<PortalStore.Course> cartRows = new java.util.ArrayList<>();
private String studentEmail = "";
private String studentStatus = "DRAFT";
private String loggedInStaff = "";

private void showError(Exception ex) {
    javax.swing.JOptionPane.showMessageDialog(this,
        ex.getMessage(), "Portal Error", javax.swing.JOptionPane.ERROR_MESSAGE);
}

private String money(int cents) {
    return java.text.NumberFormat.getCurrencyInstance(java.util.Locale.US)
        .format(cents / 100.0);
}

private void setupCart() {
    javax.swing.table.DefaultTableModel model =
        new javax.swing.table.DefaultTableModel(
            new Object[] {"Class", "Level", "Instructor", "Price"}, 0) {
                @Override public boolean isCellEditable(int row, int col) {
                    return false;
                }
            };
    cartTable = new javax.swing.JTable(model);
    cartTable.setRowHeight(27);
    cartTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

    javax.swing.JButton add = new javax.swing.JButton("Add Another Class");
    javax.swing.JButton remove = new javax.swing.JButton("Remove Selected Class");
    add.addActionListener(e -> showCard("card7"));
    remove.addActionListener(e -> removeSelectedClass());

    javax.swing.JPanel buttonRow = new javax.swing.JPanel();
    buttonRow.add(add);
    buttonRow.add(remove);
    cartTotalLabel = new javax.swing.JLabel("Total: $0.00 (demo prices)");

    javax.swing.JPanel bottom = new javax.swing.JPanel(
        new java.awt.BorderLayout());
    bottom.add(buttonRow, java.awt.BorderLayout.CENTER);
    bottom.add(cartTotalLabel, java.awt.BorderLayout.SOUTH);

    javax.swing.JPanel whole = new javax.swing.JPanel(
        new java.awt.BorderLayout());
    whole.add(new javax.swing.JScrollPane(cartTable),
        java.awt.BorderLayout.CENTER);
    whole.add(bottom, java.awt.BorderLayout.SOUTH);
    cartScrollPanel2.setViewportView(whole);
}

private void refreshCart() throws Exception {
    cartRows = PortalStore.courses(registrationId);
    javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel) cartTable.getModel();
    model.setRowCount(0);
    int total = 0;
    for (PortalStore.Course c : cartRows) {
        model.addRow(new Object[]{c.title(), c.level(),
            c.instructor(), money(c.cents())});
        total += c.cents();
    }
    cartTotalLabel.setText("Total: " + money(total) + " (demo prices)");
    checkoutButton2.setEnabled(!cartRows.isEmpty());
}

private void removeSelectedClass() {
    int viewRow = cartTable.getSelectedRow();
    if (viewRow < 0) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Select a class in the table first.");
        return;
    }
    try {
        int modelRow = cartTable.convertRowIndexToModel(viewRow);
        PortalStore.removeCourse(registrationId,
            cartRows.get(modelRow).title());
        studentStatus = "DRAFT";
        refreshCart();
    } catch (Exception ex) {
        showError(ex);
    }
}

private String levelCard(String level) {
    return switch (level) {
        case "Beginner" -> "card8";
        case "Intermediate" -> "card9";
        case "Advanced" -> "card10";
        default -> "card7";
    };
}

private void saveDraft() throws Exception {
    PortalStore.saveProgress(new PortalStore.Student(
        registrationId, studentName, loginUsername,
        difficulty, selectedClass, selectedInstructor,
        studentEmail, studentStatus));
}

public void startStudentSession(String name, String username) {
    try {
        PortalStore.Student s = PortalStore.loginStudent(name, username);
        registrationId = s.id();
        studentName = s.name();
        loginUsername = s.username();
        difficulty = s.level();
        selectedClass = s.pendingClass();
        selectedInstructor = s.pendingInstructor();
        studentEmail = s.email();
        studentStatus = s.status();
        emailTextField.setText(studentEmail);
        newLoginView.clearCredentials();

        if (difficulty.isBlank()) {
            showCard("card7");
        } else if (!selectedClass.isBlank()) {
            cmbInstructor.setSelectedIndex(0);
            showCard("card11");
        } else if (!PortalStore.courses(registrationId).isEmpty()) {
            refreshCart();
            showCard("CHECKOUT".equals(studentStatus) ? "card13" : "card12");
        } else {
            showCard(levelCard(difficulty));
        }
    } catch (Exception ex) {
        showError(ex);
    }
}

public boolean startStaffSession(String username, String password) {
    try {
        String teacher = PortalStore.authenticateStaff(username, password);
        if (teacher == null) return false;
        loggedInStaff = teacher;
        newLoginView.clearCredentials();
        classOverviewLabel.setText("Class Overview — " + teacher);
        showCard("card3");
        return true;
    } catch (Exception ex) {
        showError(ex);
        return false;
    }
}

private void chooseDifficulty(String level, String card) {
    difficulty = level;
    selectedClass = "";
    selectedInstructor = "";
    studentStatus = "DRAFT";
    try {
        saveDraft();
        Beginner.setSelected(false);
        jToggleButton2.setSelected(false);
        jToggleButton3.setSelected(false);
        showCard(card);
    } catch (Exception ex) {
        showError(ex);
    }
}

private void chooseClass(String title) {
    selectedClass = title;
    selectedInstructor = "";
    studentStatus = "DRAFT";
    try {
        saveDraft();
        cmbInstructor.setSelectedIndex(0);
        lblResult.setText("Select your instructor");
        showCard("card11");
    } catch (Exception ex) {
        showError(ex);
    }
}

private void confirmCourseInstructor() {
    if (selectedClass.isBlank() || cmbInstructor.getSelectedIndex() <= 0) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Select a course and an instructor first.");
        return;
    }
    try {
        String teacher = String.valueOf(cmbInstructor.getSelectedItem());
        boolean added = PortalStore.addCourse(registrationId,
            difficulty, selectedClass, teacher);
        selectedClass = "";
        selectedInstructor = "";
        studentStatus = "DRAFT";
        if (!added) {
            saveDraft(); // Clear pending selection for duplicate classes.
            javax.swing.JOptionPane.showMessageDialog(this,
                "That class is already in your cart.");
        }
        refreshCart();
        showCard("card12");
    } catch (Exception ex) {
        showError(ex);
    }
}

private void showStaffList(String level) {
    try {
        String filter = switch (level) {
            case "Intermediate" -> String.valueOf(boxClasses.getSelectedItem());
            case "Advanced" -> String.valueOf(boxClasses1.getSelectedItem());
            default -> "All Classes";
        };
        javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(
                new Object[]{"Student", "Username", "Class", "Email", "Status"}, 0) {
                    @Override public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                };
        for (PortalStore.StaffStudent s :
                PortalStore.studentsForStaff(loggedInStaff, level)) {
            if (!"All Classes".equals(filter) && !filter.equals(s.course())) {
                continue;
            }
            model.addRow(new Object[]{s.name(), s.username(), s.course(),
                s.email(), s.status()});
        }
        switch (level) {
            case "Beginner" -> {
                studentTable.setModel(model);
                showCard("card4");
            }
            case "Intermediate" -> {
                intermediateStudentTable.setModel(model);
                showCard("card5");
            }
            case "Advanced" -> {
                advancedStudentTable.setModel(model);
                showCard("card6");
            }
        }
    } catch (Exception ex) {
        showError(ex);
    }
}

private String receiptBody() {
    StringBuilder receipt = new StringBuilder();
    receipt.append("Student: ").append(studentName)
        .append("\nRegistration ID: ").append(registrationId)
        .append("\n\nCourses:\n");
    int total = 0;
    for (PortalStore.Course c : cartRows) {
        receipt.append("- ").append(c.title()).append(" (")
            .append(c.level()).append(") — ").append(c.instructor())
            .append(" — ").append(money(c.cents())).append("\n");
        total += c.cents();
    }
    receipt.append("\nTOTAL (demo prices): ").append(money(total));
    return receipt.toString();
}

private void sendReceipt() {
    String email = emailTextField.getText().trim();
    if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Enter a valid email address.");
        return;
    }
    try {
        refreshCart();
        if (cartRows.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Add at least one class first.");
            return;
        }
        if ("RECEIPT_SENT".equals(studentStatus)
                && email.equalsIgnoreCase(studentEmail)) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "The confirmation was already sent to that email.");
            return;
        }
        PortalStore.setStatus(registrationId, email, "CHECKOUT");
        studentEmail = email;
        studentStatus = "CHECKOUT";
    } catch (Exception ex) {
        showError(ex);
        return;
    }

    final String student = studentName;
    final String receipt = receiptBody();
    final String id = registrationId;
    confirmButton.setEnabled(false);

    new javax.swing.SwingWorker<Void, Void>() {
        @Override protected Void doInBackground() throws Exception {
            ReceiptEmail.send(email, student, receipt);
            return null;
        }
        @Override protected void done() {
            confirmButton.setEnabled(true);
            try {
                get();
                PortalStore.setStatus(id, email, "RECEIPT_SENT");
                studentStatus = "RECEIPT_SENT";
                javax.swing.JOptionPane.showMessageDialog(portalFrame.this,
                    "EmailJS accepted the confirmation for " + email);
                refreshCart();
                showCard("card12");
            } catch (Exception ex) {
                showError(ex);
            }
        }
    }.execute();
}




    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        loginPanel = new javax.swing.JPanel();
        loginBackgroundPanel = new javax.swing.JPanel();
        companyNameScroll = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        userField = new javax.swing.JPasswordField();
        passwordField = new javax.swing.JPasswordField();
        userScroll = new javax.swing.JScrollPane();
        jTextArea3 = new javax.swing.JTextArea();
        passwordScroll = new javax.swing.JScrollPane();
        jTextArea5 = new javax.swing.JTextArea();
        loginButton = new javax.swing.JButton();
        loginBackgroundPanel1 = new javax.swing.JPanel();
        staffClassOverview = new javax.swing.JPanel();
        classOverviewLabel = new javax.swing.JLabel();
        selectClassToViewLabel = new javax.swing.JLabel();
        beginnerButton = new javax.swing.JButton();
        intermediateButton = new javax.swing.JButton();
        advancedButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        studentLevelSelect = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextArea4 = new javax.swing.JTextArea();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTextArea6 = new javax.swing.JTextArea();
        jPanel4 = new javax.swing.JPanel();
        jToggleButton3 = new javax.swing.JToggleButton();
        jPanel5 = new javax.swing.JPanel();
        jToggleButton2 = new javax.swing.JToggleButton();
        jPanel1 = new javax.swing.JPanel();
        Beginner = new javax.swing.JToggleButton();
        beginnerStudentList = new javax.swing.JPanel();
        begnnerStudentListLabel = new javax.swing.JLabel();
        guitarTypeLabel = new javax.swing.JLabel();
        guitarTypeComboBox = new javax.swing.JComboBox<>();
        beginnerStudentListScrollPane = new javax.swing.JScrollPane();
        studentTable = new javax.swing.JTable();
        backToClassOverview = new javax.swing.JButton();
        intermediateStudentList = new javax.swing.JPanel();
        intermediateStudentListLabel = new javax.swing.JLabel();
        intermediateStudentListScroll = new javax.swing.JScrollPane();
        intermediateStudentTable = new javax.swing.JTable();
        boxClasses = new javax.swing.JComboBox<>();
        intermediateClassLabel = new javax.swing.JLabel();
        backToClassOverview1 = new javax.swing.JButton();
        advancedStudentList = new javax.swing.JPanel();
        boxClasses1 = new javax.swing.JComboBox<>();
        backToClassOverview2 = new javax.swing.JButton();
        advancedClassLabel = new javax.swing.JLabel();
        advancedStudentListLabel = new javax.swing.JLabel();
        advancedStudentListScroll = new javax.swing.JScrollPane();
        advancedStudentTable = new javax.swing.JTable();
        beginnerClassSelection = new javax.swing.JPanel();
        introCoursePanel = new javax.swing.JLabel();
        beginnerClassContainer = new javax.swing.JPanel();
        guitarBasicsPanel = new javax.swing.JPanel();
        commonChordsPanel = new javax.swing.JPanel();
        basicTheoryPanel = new javax.swing.JPanel();
        commonChordsLabel = new javax.swing.JLabel();
        guitarBasicsLabel = new javax.swing.JLabel();
        basicTheoryLabel = new javax.swing.JLabel();
        basicBackButton = new javax.swing.JButton();
        intermediateClassSelection = new javax.swing.JPanel();
        intermediateCoursePanel = new javax.swing.JLabel();
        IntermediateClassContainer = new javax.swing.JPanel();
        scalesPanel = new javax.swing.JPanel();
        barreChordsPanel = new javax.swing.JPanel();
        intermediateTheoryPanel = new javax.swing.JPanel();
        barreChordsLabel = new javax.swing.JLabel();
        scalesLabel = new javax.swing.JLabel();
        intermediateTheoryLabel = new javax.swing.JLabel();
        intermediateBackButton = new javax.swing.JButton();
        advancedClassSelection = new javax.swing.JPanel();
        advancedCoursePanel = new javax.swing.JLabel();
        advancedClassContainer = new javax.swing.JPanel();
        compositionPanel = new javax.swing.JPanel();
        fingerstyleTechniques = new javax.swing.JPanel();
        advancedTheoryPanel = new javax.swing.JPanel();
        fingerstyle = new javax.swing.JLabel();
        composition = new javax.swing.JLabel();
        advancedTheory = new javax.swing.JLabel();
        advancedBackButton = new javax.swing.JButton();
        instructorSelection = new javax.swing.JPanel();
        instructorLabel = new javax.swing.JLabel();
        cmbInstructor = new javax.swing.JComboBox<>();
        btnSelect = new javax.swing.JButton();
        lblResult = new javax.swing.JLabel();
        cartPanel = new javax.swing.JPanel();
        checkoutButton2 = new javax.swing.JButton();
        reviewCartLabel2 = new javax.swing.JLabel();
        cartScrollPanel2 = new javax.swing.JScrollPane();
        checkoutPanel = new javax.swing.JPanel();
        cvvLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        confirmButton = new javax.swing.JButton();
        fNameTextField = new javax.swing.JTextField();
        cvvTextField = new javax.swing.JTextField();
        lNameTextField = new javax.swing.JTextField();
        billingAddressTextField = new javax.swing.JTextField();
        cardTextField = new javax.swing.JTextField();
        zipCodeTextField = new javax.swing.JTextField();
        fNameLabel = new javax.swing.JLabel();
        emailTextField = new javax.swing.JTextField();
        lNameLabel = new javax.swing.JLabel();
        cardLabel = new javax.swing.JLabel();
        billingAddressLabel = new javax.swing.JLabel();
        zipCodeLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(1000, 700));
        setSize(new java.awt.Dimension(1000, 700));
        getContentPane().setLayout(new java.awt.CardLayout());

        loginPanel.setPreferredSize(new java.awt.Dimension(1000, 700));
        loginPanel.setRequestFocusEnabled(false);

        jTextArea1.setBackground(new java.awt.Color(242, 242, 242));
        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jTextArea1.setText("-Company Name-");
        jTextArea1.setToolTipText("");
        jTextArea1.setMaximumSize(new java.awt.Dimension(147483647, 2147483647));
        jTextArea1.setName(""); // NOI18N
        companyNameScroll.setViewportView(jTextArea1);

        userField.setText("jPasswordField1");
        userField.addActionListener(this::userFieldActionPerformed);

        passwordField.setText("jPasswordField2");

        jTextArea3.setColumns(20);
        jTextArea3.setRows(5);
        jTextArea3.setText("Username:");
        userScroll.setViewportView(jTextArea3);

        jTextArea5.setColumns(20);
        jTextArea5.setRows(5);
        jTextArea5.setText("Password:");
        passwordScroll.setViewportView(jTextArea5);

        loginButton.setBackground(new java.awt.Color(185, 28, 28));
        loginButton.setForeground(new java.awt.Color(255, 255, 255));
        loginButton.setText("Login");
        loginButton.addActionListener(this::loginButtonActionPerformed);

        javax.swing.GroupLayout loginBackgroundPanelLayout = new javax.swing.GroupLayout(loginBackgroundPanel);
        loginBackgroundPanel.setLayout(loginBackgroundPanelLayout);
        loginBackgroundPanelLayout.setHorizontalGroup(
            loginBackgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginBackgroundPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(companyNameScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(loginBackgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(passwordScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
                    .addComponent(userScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 254, Short.MAX_VALUE)
                .addGroup(loginBackgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(loginBackgroundPanelLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(loginButton)))
                .addGap(313, 313, 313))
        );
        loginBackgroundPanelLayout.setVerticalGroup(
            loginBackgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(companyNameScroll)
            .addGroup(loginBackgroundPanelLayout.createSequentialGroup()
                .addGroup(loginBackgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(loginBackgroundPanelLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(userField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(loginBackgroundPanelLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(userScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(loginBackgroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(loginBackgroundPanelLayout.createSequentialGroup()
                        .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(loginButton))
                    .addComponent(passwordScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(236, Short.MAX_VALUE))
        );

        loginBackgroundPanel1.setBackground(new java.awt.Color(185, 28, 28));

        javax.swing.GroupLayout loginBackgroundPanel1Layout = new javax.swing.GroupLayout(loginBackgroundPanel1);
        loginBackgroundPanel1.setLayout(loginBackgroundPanel1Layout);
        loginBackgroundPanel1Layout.setHorizontalGroup(
            loginBackgroundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        loginBackgroundPanel1Layout.setVerticalGroup(
            loginBackgroundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 569, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout loginPanelLayout = new javax.swing.GroupLayout(loginPanel);
        loginPanel.setLayout(loginPanelLayout);
        loginPanelLayout.setHorizontalGroup(
            loginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1024, Short.MAX_VALUE)
            .addGroup(loginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(loginBackgroundPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(loginPanelLayout.createSequentialGroup()
                    .addComponent(loginBackgroundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        loginPanelLayout.setVerticalGroup(
            loginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 925, Short.MAX_VALUE)
            .addGroup(loginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(loginPanelLayout.createSequentialGroup()
                    .addComponent(loginBackgroundPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(loginBackgroundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        getContentPane().add(loginPanel, "card2");

        staffClassOverview.setBackground(new java.awt.Color(255, 255, 255));
        staffClassOverview.setPreferredSize(new java.awt.Dimension(1000, 700));

        classOverviewLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        classOverviewLabel.setText("Class Overview");

        selectClassToViewLabel.setText("Select a class level to view:");

        beginnerButton.setBackground(new java.awt.Color(185, 28, 28));
        beginnerButton.setForeground(new java.awt.Color(255, 255, 255));
        beginnerButton.setText("Beginner");
        beginnerButton.addActionListener(this::beginnerButtonActionPerformed);

        intermediateButton.setBackground(new java.awt.Color(185, 28, 28));
        intermediateButton.setForeground(new java.awt.Color(255, 255, 255));
        intermediateButton.setText("Intermediate");
        intermediateButton.addActionListener(this::intermediateButtonActionPerformed);

        advancedButton.setBackground(new java.awt.Color(185, 28, 28));
        advancedButton.setForeground(new java.awt.Color(255, 255, 255));
        advancedButton.setText("Advanced");

        logoutButton.setBackground(new java.awt.Color(185, 28, 28));
        logoutButton.setForeground(new java.awt.Color(255, 255, 255));
        logoutButton.setText("Logout");
        logoutButton.addActionListener(this::logoutButtonActionPerformed);

        javax.swing.GroupLayout staffClassOverviewLayout = new javax.swing.GroupLayout(staffClassOverview);
        staffClassOverview.setLayout(staffClassOverviewLayout);
        staffClassOverviewLayout.setHorizontalGroup(
            staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, staffClassOverviewLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(selectClassToViewLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72))
            .addGroup(staffClassOverviewLayout.createSequentialGroup()
                .addGroup(staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(staffClassOverviewLayout.createSequentialGroup()
                        .addGap(196, 196, 196)
                        .addComponent(advancedButton))
                    .addGroup(staffClassOverviewLayout.createSequentialGroup()
                        .addGap(189, 189, 189)
                        .addGroup(staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(intermediateButton)
                            .addGroup(staffClassOverviewLayout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(logoutButton))))
                    .addGroup(staffClassOverviewLayout.createSequentialGroup()
                        .addGap(199, 199, 199)
                        .addComponent(beginnerButton))
                    .addGroup(staffClassOverviewLayout.createSequentialGroup()
                        .addGap(179, 179, 179)
                        .addComponent(classOverviewLabel)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        staffClassOverviewLayout.setVerticalGroup(
            staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(staffClassOverviewLayout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(classOverviewLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(selectClassToViewLabel)
                .addGap(37, 37, 37)
                .addComponent(beginnerButton)
                .addGap(22, 22, 22)
                .addComponent(intermediateButton)
                .addGap(18, 18, 18)
                .addComponent(advancedButton)
                .addGap(22, 22, 22)
                .addComponent(logoutButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(staffClassOverview, "card3");

        studentLevelSelect.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane2.setBackground(new java.awt.Color(51, 0, 51));
        jScrollPane2.setForeground(new java.awt.Color(51, 0, 51));

        jTextArea2.setBackground(new java.awt.Color(185, 28, 28));
        jTextArea2.setColumns(20);
        jTextArea2.setForeground(new java.awt.Color(255, 255, 255));
        jTextArea2.setRows(5);
        jTextArea2.setText("\n\t                  -______\n\tBeginner :  -______\n\t                  -______");
        jScrollPane2.setViewportView(jTextArea2);

        jScrollPane4.setBackground(new java.awt.Color(51, 0, 51));
        jScrollPane4.setForeground(new java.awt.Color(51, 0, 51));

        jTextArea4.setBackground(new java.awt.Color(185, 28, 28));
        jTextArea4.setColumns(20);
        jTextArea4.setForeground(new java.awt.Color(255, 255, 255));
        jTextArea4.setRows(5);
        jTextArea4.setText("\n                                             -_____\n                      Intermediate : -_____\n                                             -_____");
        jScrollPane4.setViewportView(jTextArea4);

        jScrollPane6.setForeground(new java.awt.Color(51, 0, 51));

        jTextArea6.setBackground(new java.awt.Color(185, 28, 28));
        jTextArea6.setColumns(20);
        jTextArea6.setForeground(new java.awt.Color(255, 255, 255));
        jTextArea6.setRows(5);
        jTextArea6.setText("\n\t            -_____\n\tExpert: - _____\n\t            -_____");
        jScrollPane6.setViewportView(jTextArea6);

        jPanel4.setBackground(new java.awt.Color(185, 28, 28));

        jToggleButton3.setText("Expert:");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jToggleButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 101, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jToggleButton3)
                .addGap(36, 36, 36))
        );

        jPanel5.setBackground(new java.awt.Color(185, 28, 28));

        jToggleButton2.setText("Intermediate:");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jToggleButton2))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(40, Short.MAX_VALUE)
                .addComponent(jToggleButton2)
                .addGap(37, 37, 37))
        );

        jPanel1.setBackground(new java.awt.Color(185, 28, 28));

        Beginner.setText("Beginner:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Beginner, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(40, Short.MAX_VALUE)
                .addComponent(Beginner)
                .addGap(37, 37, 37))
        );

        javax.swing.GroupLayout studentLevelSelectLayout = new javax.swing.GroupLayout(studentLevelSelect);
        studentLevelSelect.setLayout(studentLevelSelectLayout);
        studentLevelSelectLayout.setHorizontalGroup(
            studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, studentLevelSelectLayout.createSequentialGroup()
                .addContainerGap(297, Short.MAX_VALUE)
                .addGroup(studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, studentLevelSelectLayout.createSequentialGroup()
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(studentLevelSelectLayout.createSequentialGroup()
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(studentLevelSelectLayout.createSequentialGroup()
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(386, 386, 386))
        );
        studentLevelSelectLayout.setVerticalGroup(
            studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, studentLevelSelectLayout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addGroup(studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addGap(96, 96, 96)
                .addGroup(studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane4))
                .addGap(122, 122, 122)
                .addGroup(studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(349, Short.MAX_VALUE))
        );

        getContentPane().add(studentLevelSelect, "card7");

        beginnerStudentList.setBackground(new java.awt.Color(255, 255, 255));
        beginnerStudentList.setPreferredSize(new java.awt.Dimension(1000, 700));

        begnnerStudentListLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        begnnerStudentListLabel.setText("Beginner Student List");

        guitarTypeLabel.setText("Guitar Type:");

        guitarTypeComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Acoustic Guitar", "Electric Guitar", "Classical Guitar", " " }));

        studentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Student Name", "Email", "Instructor"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        beginnerStudentListScrollPane.setViewportView(studentTable);

        backToClassOverview.setBackground(new java.awt.Color(185, 28, 28));
        backToClassOverview.setForeground(new java.awt.Color(255, 255, 255));
        backToClassOverview.setText("Back to Class Overview");

        javax.swing.GroupLayout beginnerStudentListLayout = new javax.swing.GroupLayout(beginnerStudentList);
        beginnerStudentList.setLayout(beginnerStudentListLayout);
        beginnerStudentListLayout.setHorizontalGroup(
            beginnerStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(beginnerStudentListLayout.createSequentialGroup()
                .addGroup(beginnerStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(beginnerStudentListLayout.createSequentialGroup()
                        .addGap(369, 369, 369)
                        .addComponent(begnnerStudentListLabel))
                    .addGroup(beginnerStudentListLayout.createSequentialGroup()
                        .addGap(320, 320, 320)
                        .addComponent(guitarTypeLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(guitarTypeComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(beginnerStudentListLayout.createSequentialGroup()
                        .addGap(384, 384, 384)
                        .addComponent(backToClassOverview, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(beginnerStudentListLayout.createSequentialGroup()
                        .addGap(237, 237, 237)
                        .addComponent(beginnerStudentListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(335, Short.MAX_VALUE))
        );
        beginnerStudentListLayout.setVerticalGroup(
            beginnerStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(beginnerStudentListLayout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addComponent(begnnerStudentListLabel)
                .addGap(46, 46, 46)
                .addGroup(beginnerStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(guitarTypeLabel)
                    .addComponent(guitarTypeComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(beginnerStudentListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(backToClassOverview, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(342, 342, 342))
        );

        getContentPane().add(beginnerStudentList, "card4");

        intermediateStudentList.setBackground(new java.awt.Color(255, 255, 255));

        intermediateStudentListLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateStudentListLabel.setText("Intermediate Student List");

        intermediateStudentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "StudentID", "First Name", "Last Name", "Status"
            }
        ));
        intermediateStudentListScroll.setViewportView(intermediateStudentTable);

        boxClasses.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Lead Techniques", "Ear Training", "Major And Minor Scales", "Rhythm, Groove & Time Signatures", " ", " ", " " }));
        boxClasses.addActionListener(this::boxClassesActionPerformed);

        intermediateClassLabel.setText("Class:");

        backToClassOverview1.setText("Back to overview");
        backToClassOverview1.addActionListener(this::backToClassOverview1ActionPerformed);

        javax.swing.GroupLayout intermediateStudentListLayout = new javax.swing.GroupLayout(intermediateStudentList);
        intermediateStudentList.setLayout(intermediateStudentListLayout);
        intermediateStudentListLayout.setHorizontalGroup(
            intermediateStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(intermediateStudentListLayout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(backToClassOverview1)
                .addGap(116, 116, 116)
                .addComponent(intermediateStudentListLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 438, Short.MAX_VALUE)
                .addGap(73, 73, 73)
                .addComponent(intermediateClassLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boxClasses, 0, 108, Short.MAX_VALUE)
                .addGap(20, 20, 20))
            .addComponent(intermediateStudentListScroll)
        );
        intermediateStudentListLayout.setVerticalGroup(
            intermediateStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(intermediateStudentListLayout.createSequentialGroup()
                .addGroup(intermediateStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(boxClasses, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(intermediateClassLabel)
                    .addComponent(intermediateStudentListLabel)
                    .addComponent(backToClassOverview1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(intermediateStudentListScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 883, Short.MAX_VALUE))
        );

        getContentPane().add(intermediateStudentList, "card5");

        advancedStudentList.setBackground(new java.awt.Color(255, 255, 255));

        boxClasses1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Modal Theory & Improvisation", "Virtuoso Technique & Speed Mechanics", "Advanced Chord Chemistry", "Solo Jazz Guitar Arrangement " }));

        backToClassOverview2.setText("Back to Overview");

        advancedClassLabel.setText("Class:");

        advancedStudentListLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        advancedStudentListLabel.setText("Advanced Student List");

        advancedStudentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Student ID", "First Name", "Last Name", "Status"
            }
        ));
        advancedStudentListScroll.setViewportView(advancedStudentTable);

        javax.swing.GroupLayout advancedStudentListLayout = new javax.swing.GroupLayout(advancedStudentList);
        advancedStudentList.setLayout(advancedStudentListLayout);
        advancedStudentListLayout.setHorizontalGroup(
            advancedStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(advancedStudentListLayout.createSequentialGroup()
                .addGroup(advancedStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(advancedStudentListLayout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addComponent(backToClassOverview2)
                        .addGap(277, 277, 277)
                        .addComponent(advancedStudentListLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(238, 238, 238)
                        .addComponent(advancedClassLabel)
                        .addGap(38, 38, 38)
                        .addComponent(boxClasses1, 0, 86, Short.MAX_VALUE))
                    .addGroup(advancedStudentListLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(advancedStudentListScroll)))
                .addContainerGap())
        );
        advancedStudentListLayout.setVerticalGroup(
            advancedStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(advancedStudentListLayout.createSequentialGroup()
                .addGroup(advancedStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(advancedStudentListLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(backToClassOverview2))
                    .addGroup(advancedStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(boxClasses1, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                        .addComponent(advancedClassLabel)
                        .addComponent(advancedStudentListLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(advancedStudentListScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 839, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(advancedStudentList, "card6");

        beginnerClassSelection.setBackground(new java.awt.Color(255, 255, 255));

        introCoursePanel.setFont(new java.awt.Font("Berlin Sans FB", 1, 36)); // NOI18N
        introCoursePanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        introCoursePanel.setText("<html><center>Introductory <br>Courses</center></html>");

        beginnerClassContainer.setLayout(new java.awt.GridLayout(1, 3, 30, 0));

        guitarBasicsPanel.setBackground(new java.awt.Color(0, 0, 0));
        guitarBasicsPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));

        javax.swing.GroupLayout guitarBasicsPanelLayout = new javax.swing.GroupLayout(guitarBasicsPanel);
        guitarBasicsPanel.setLayout(guitarBasicsPanelLayout);
        guitarBasicsPanelLayout.setHorizontalGroup(
            guitarBasicsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        guitarBasicsPanelLayout.setVerticalGroup(
            guitarBasicsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        beginnerClassContainer.add(guitarBasicsPanel);

        commonChordsPanel.setBackground(new java.awt.Color(0, 0, 0));
        commonChordsPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));

        javax.swing.GroupLayout commonChordsPanelLayout = new javax.swing.GroupLayout(commonChordsPanel);
        commonChordsPanel.setLayout(commonChordsPanelLayout);
        commonChordsPanelLayout.setHorizontalGroup(
            commonChordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        commonChordsPanelLayout.setVerticalGroup(
            commonChordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        beginnerClassContainer.add(commonChordsPanel);

        basicTheoryPanel.setBackground(new java.awt.Color(0, 0, 0));
        basicTheoryPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));

        javax.swing.GroupLayout basicTheoryPanelLayout = new javax.swing.GroupLayout(basicTheoryPanel);
        basicTheoryPanel.setLayout(basicTheoryPanelLayout);
        basicTheoryPanelLayout.setHorizontalGroup(
            basicTheoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        basicTheoryPanelLayout.setVerticalGroup(
            basicTheoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        beginnerClassContainer.add(basicTheoryPanel);

        commonChordsLabel.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        commonChordsLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        commonChordsLabel.setText("Common Chords");

        guitarBasicsLabel.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        guitarBasicsLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        guitarBasicsLabel.setText("Guitar Basics");

        basicTheoryLabel.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        basicTheoryLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        basicTheoryLabel.setText("Basic Theory");

        basicBackButton.setBackground(new java.awt.Color(204, 0, 0));
        basicBackButton.setFont(new java.awt.Font("Berlin Sans FB", 0, 14)); // NOI18N
        basicBackButton.setForeground(new java.awt.Color(255, 255, 255));
        basicBackButton.setText("Go Back");
        basicBackButton.addActionListener(this::basicBackButtonActionPerformed);

        javax.swing.GroupLayout beginnerClassSelectionLayout = new javax.swing.GroupLayout(beginnerClassSelection);
        beginnerClassSelection.setLayout(beginnerClassSelectionLayout);
        beginnerClassSelectionLayout.setHorizontalGroup(
            beginnerClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(beginnerClassSelectionLayout.createSequentialGroup()
                .addGroup(beginnerClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(beginnerClassSelectionLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(basicBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(232, 232, 232)
                        .addComponent(introCoursePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(beginnerClassSelectionLayout.createSequentialGroup()
                        .addGap(141, 141, 141)
                        .addComponent(guitarBasicsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(139, 139, 139)
                        .addComponent(commonChordsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(144, 144, 144)
                        .addComponent(basicTheoryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(beginnerClassSelectionLayout.createSequentialGroup()
                        .addGap(94, 94, 94)
                        .addComponent(beginnerClassContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 770, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(160, Short.MAX_VALUE))
        );
        beginnerClassSelectionLayout.setVerticalGroup(
            beginnerClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(beginnerClassSelectionLayout.createSequentialGroup()
                .addGroup(beginnerClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(beginnerClassSelectionLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(basicBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(beginnerClassSelectionLayout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(introCoursePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(106, 106, 106)
                .addComponent(beginnerClassContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(beginnerClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(commonChordsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(basicTheoryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(guitarBasicsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(387, Short.MAX_VALUE))
        );

        getContentPane().add(beginnerClassSelection, "card8");

        intermediateClassSelection.setBackground(new java.awt.Color(255, 255, 255));

        intermediateCoursePanel.setFont(new java.awt.Font("Berlin Sans FB", 1, 36)); // NOI18N
        intermediateCoursePanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateCoursePanel.setText("<html><center>Intermediate <br>Courses</center></html>");

        IntermediateClassContainer.setLayout(new java.awt.GridLayout(1, 3, 30, 0));

        scalesPanel.setBackground(new java.awt.Color(0, 0, 0));
        scalesPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));

        javax.swing.GroupLayout scalesPanelLayout = new javax.swing.GroupLayout(scalesPanel);
        scalesPanel.setLayout(scalesPanelLayout);
        scalesPanelLayout.setHorizontalGroup(
            scalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        scalesPanelLayout.setVerticalGroup(
            scalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        IntermediateClassContainer.add(scalesPanel);

        barreChordsPanel.setBackground(new java.awt.Color(0, 0, 0));
        barreChordsPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));

        javax.swing.GroupLayout barreChordsPanelLayout = new javax.swing.GroupLayout(barreChordsPanel);
        barreChordsPanel.setLayout(barreChordsPanelLayout);
        barreChordsPanelLayout.setHorizontalGroup(
            barreChordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        barreChordsPanelLayout.setVerticalGroup(
            barreChordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        IntermediateClassContainer.add(barreChordsPanel);

        intermediateTheoryPanel.setBackground(new java.awt.Color(0, 0, 0));
        intermediateTheoryPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));

        javax.swing.GroupLayout intermediateTheoryPanelLayout = new javax.swing.GroupLayout(intermediateTheoryPanel);
        intermediateTheoryPanel.setLayout(intermediateTheoryPanelLayout);
        intermediateTheoryPanelLayout.setHorizontalGroup(
            intermediateTheoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        intermediateTheoryPanelLayout.setVerticalGroup(
            intermediateTheoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        IntermediateClassContainer.add(intermediateTheoryPanel);

        barreChordsLabel.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        barreChordsLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        barreChordsLabel.setText("Barre Chords");

        scalesLabel.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        scalesLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        scalesLabel.setText("Scales");

        intermediateTheoryLabel.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        intermediateTheoryLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateTheoryLabel.setText("Intermediate Theory");

        intermediateBackButton.setBackground(new java.awt.Color(204, 0, 0));
        intermediateBackButton.setFont(new java.awt.Font("Berlin Sans FB", 0, 14)); // NOI18N
        intermediateBackButton.setForeground(new java.awt.Color(255, 255, 255));
        intermediateBackButton.setText("Go Back");
        intermediateBackButton.addActionListener(this::intermediateBackButtonActionPerformed);

        javax.swing.GroupLayout intermediateClassSelectionLayout = new javax.swing.GroupLayout(intermediateClassSelection);
        intermediateClassSelection.setLayout(intermediateClassSelectionLayout);
        intermediateClassSelectionLayout.setHorizontalGroup(
            intermediateClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(intermediateClassSelectionLayout.createSequentialGroup()
                .addGroup(intermediateClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(intermediateClassSelectionLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(intermediateBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(224, 224, 224)
                        .addComponent(intermediateCoursePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(intermediateClassSelectionLayout.createSequentialGroup()
                        .addGap(94, 94, 94)
                        .addComponent(IntermediateClassContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 770, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(intermediateClassSelectionLayout.createSequentialGroup()
                        .addGap(141, 141, 141)
                        .addComponent(scalesLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(139, 139, 139)
                        .addComponent(barreChordsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(117, 117, 117)
                        .addComponent(intermediateTheoryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(160, Short.MAX_VALUE))
        );
        intermediateClassSelectionLayout.setVerticalGroup(
            intermediateClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(intermediateClassSelectionLayout.createSequentialGroup()
                .addGroup(intermediateClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(intermediateClassSelectionLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(intermediateBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(intermediateClassSelectionLayout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(intermediateCoursePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(101, 101, 101)
                .addComponent(IntermediateClassContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(intermediateClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(barreChordsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(intermediateTheoryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scalesLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(387, Short.MAX_VALUE))
        );

        getContentPane().add(intermediateClassSelection, "card9");

        advancedClassSelection.setBackground(new java.awt.Color(255, 255, 255));

        advancedCoursePanel.setFont(new java.awt.Font("Berlin Sans FB", 1, 36)); // NOI18N
        advancedCoursePanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        advancedCoursePanel.setText("<html><center>Advanced <br>Courses</center></html>");

        advancedClassContainer.setLayout(new java.awt.GridLayout(1, 3, 30, 0));

        compositionPanel.setBackground(new java.awt.Color(0, 0, 0));
        compositionPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));

        javax.swing.GroupLayout compositionPanelLayout = new javax.swing.GroupLayout(compositionPanel);
        compositionPanel.setLayout(compositionPanelLayout);
        compositionPanelLayout.setHorizontalGroup(
            compositionPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        compositionPanelLayout.setVerticalGroup(
            compositionPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        advancedClassContainer.add(compositionPanel);

        fingerstyleTechniques.setBackground(new java.awt.Color(0, 0, 0));
        fingerstyleTechniques.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));

        javax.swing.GroupLayout fingerstyleTechniquesLayout = new javax.swing.GroupLayout(fingerstyleTechniques);
        fingerstyleTechniques.setLayout(fingerstyleTechniquesLayout);
        fingerstyleTechniquesLayout.setHorizontalGroup(
            fingerstyleTechniquesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        fingerstyleTechniquesLayout.setVerticalGroup(
            fingerstyleTechniquesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        advancedClassContainer.add(fingerstyleTechniques);

        advancedTheoryPanel.setBackground(new java.awt.Color(0, 0, 0));
        advancedTheoryPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));

        javax.swing.GroupLayout advancedTheoryPanelLayout = new javax.swing.GroupLayout(advancedTheoryPanel);
        advancedTheoryPanel.setLayout(advancedTheoryPanelLayout);
        advancedTheoryPanelLayout.setHorizontalGroup(
            advancedTheoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 232, Short.MAX_VALUE)
        );
        advancedTheoryPanelLayout.setVerticalGroup(
            advancedTheoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );

        advancedClassContainer.add(advancedTheoryPanel);

        fingerstyle.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        fingerstyle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        fingerstyle.setText("Fingerstyle Techniques");

        composition.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        composition.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        composition.setText("Composition");

        advancedTheory.setFont(new java.awt.Font("Berlin Sans FB", 0, 18)); // NOI18N
        advancedTheory.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        advancedTheory.setText("Advanced Theory");

        advancedBackButton.setBackground(new java.awt.Color(204, 0, 0));
        advancedBackButton.setFont(new java.awt.Font("Berlin Sans FB", 0, 14)); // NOI18N
        advancedBackButton.setForeground(new java.awt.Color(255, 255, 255));
        advancedBackButton.setText("Go Back");
        advancedBackButton.addActionListener(this::advancedBackButtonActionPerformed);

        javax.swing.GroupLayout advancedClassSelectionLayout = new javax.swing.GroupLayout(advancedClassSelection);
        advancedClassSelection.setLayout(advancedClassSelectionLayout);
        advancedClassSelectionLayout.setHorizontalGroup(
            advancedClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(advancedClassSelectionLayout.createSequentialGroup()
                .addGroup(advancedClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(advancedClassSelectionLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(advancedBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(224, 224, 224)
                        .addComponent(advancedCoursePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(advancedClassSelectionLayout.createSequentialGroup()
                        .addGap(94, 94, 94)
                        .addComponent(advancedClassContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 770, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(advancedClassSelectionLayout.createSequentialGroup()
                        .addGap(141, 141, 141)
                        .addComponent(composition, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(129, 129, 129)
                        .addComponent(fingerstyle)
                        .addGap(94, 94, 94)
                        .addComponent(advancedTheory, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(160, Short.MAX_VALUE))
        );
        advancedClassSelectionLayout.setVerticalGroup(
            advancedClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(advancedClassSelectionLayout.createSequentialGroup()
                .addGroup(advancedClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(advancedClassSelectionLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(advancedBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(advancedClassSelectionLayout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(advancedCoursePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(101, 101, 101)
                .addComponent(advancedClassContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(advancedClassSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fingerstyle, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(advancedTheory, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(composition, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(387, Short.MAX_VALUE))
        );

        getContentPane().add(advancedClassSelection, "card10");

        instructorSelection.setBackground(new java.awt.Color(255, 255, 255));

        instructorLabel.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 36)); // NOI18N
        instructorLabel.setText("Please select your Instructor");

        cmbInstructor.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 24)); // NOI18N
        cmbInstructor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dr. Smith", "Prof. Lee", "Ms. Garcia", " " }));
        cmbInstructor.addActionListener(this::cmbInstructorActionPerformed);

        btnSelect.setBackground(new java.awt.Color(185, 28, 28));
        btnSelect.setForeground(new java.awt.Color(255, 255, 255));
        btnSelect.setText("OK");
        btnSelect.addActionListener(this::btnSelectActionPerformed);

        lblResult.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 12)); // NOI18N
        lblResult.setText("Instructor Details");

        javax.swing.GroupLayout instructorSelectionLayout = new javax.swing.GroupLayout(instructorSelection);
        instructorSelection.setLayout(instructorSelectionLayout);
        instructorSelectionLayout.setHorizontalGroup(
            instructorSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(instructorSelectionLayout.createSequentialGroup()
                .addGroup(instructorSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(instructorSelectionLayout.createSequentialGroup()
                        .addGap(272, 272, 272)
                        .addComponent(instructorLabel))
                    .addGroup(instructorSelectionLayout.createSequentialGroup()
                        .addGap(414, 414, 414)
                        .addComponent(cmbInstructor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(instructorSelectionLayout.createSequentialGroup()
                        .addGap(441, 441, 441)
                        .addComponent(lblResult))
                    .addGroup(instructorSelectionLayout.createSequentialGroup()
                        .addGap(455, 455, 455)
                        .addComponent(btnSelect, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(309, Short.MAX_VALUE))
        );
        instructorSelectionLayout.setVerticalGroup(
            instructorSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(instructorSelectionLayout.createSequentialGroup()
                .addGap(154, 154, 154)
                .addComponent(instructorLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(cmbInstructor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblResult, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(151, 151, 151)
                .addComponent(btnSelect, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(447, Short.MAX_VALUE))
        );

        getContentPane().add(instructorSelection, "card11");

        cartPanel.setBackground(new java.awt.Color(255, 255, 255));
        cartPanel.setMinimumSize(new java.awt.Dimension(800, 600));
        cartPanel.setPreferredSize(new java.awt.Dimension(1024, 768));

        checkoutButton2.setBackground(new java.awt.Color(185, 28, 28));
        checkoutButton2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkoutButton2.setForeground(new java.awt.Color(255, 255, 255));
        checkoutButton2.setText("Checkout");
        checkoutButton2.setOpaque(true);
        checkoutButton2.addActionListener(this::checkoutButton2ActionPerformed);

        reviewCartLabel2.setBackground(new java.awt.Color(185, 28, 28));
        reviewCartLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        reviewCartLabel2.setForeground(new java.awt.Color(255, 255, 255));
        reviewCartLabel2.setText("   Review Your Cart");
        reviewCartLabel2.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        reviewCartLabel2.setOpaque(true);

        cartScrollPanel2.setBackground(new java.awt.Color(255, 0, 51));

        javax.swing.GroupLayout cartPanelLayout = new javax.swing.GroupLayout(cartPanel);
        cartPanel.setLayout(cartPanelLayout);
        cartPanelLayout.setHorizontalGroup(
            cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cartPanelLayout.createSequentialGroup()
                .addContainerGap(225, Short.MAX_VALUE)
                .addGroup(cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(checkoutButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cartScrollPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 562, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(reviewCartLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(237, Short.MAX_VALUE))
        );
        cartPanelLayout.setVerticalGroup(
            cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cartPanelLayout.createSequentialGroup()
                .addGap(119, 119, 119)
                .addComponent(reviewCartLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cartScrollPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(checkoutButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(371, Short.MAX_VALUE))
        );

        getContentPane().add(cartPanel, "card12");

        checkoutPanel.setBackground(new java.awt.Color(255, 255, 255));

        cvvLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cvvLabel.setText("CVV (3 Digits On Back Of Card) :");

        emailLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        emailLabel.setText("Enter Email Address :");

        confirmButton.setBackground(new java.awt.Color(185, 28, 28));
        confirmButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        confirmButton.setForeground(new java.awt.Color(255, 255, 255));
        confirmButton.setText("Confirm");
        confirmButton.addActionListener(this::confirmButtonActionPerformed);

        fNameTextField.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        fNameTextField.addActionListener(this::fNameTextFieldActionPerformed);

        cvvTextField.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lNameTextField.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lNameTextField.addActionListener(this::lNameTextFieldActionPerformed);

        billingAddressTextField.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        cardTextField.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cardTextField.addActionListener(this::cardTextFieldActionPerformed);

        zipCodeTextField.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        fNameLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        fNameLabel.setText("Enter First Name :");

        emailTextField.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        emailTextField.addActionListener(this::emailTextFieldActionPerformed);

        lNameLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lNameLabel.setText("Enter Last Name :");

        cardLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cardLabel.setText("Enter Credit/Debit Card Number :");

        billingAddressLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        billingAddressLabel.setText("Enter Billing Address :");

        zipCodeLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        zipCodeLabel.setText("Enter Zip Code :");

        javax.swing.GroupLayout checkoutPanelLayout = new javax.swing.GroupLayout(checkoutPanel);
        checkoutPanel.setLayout(checkoutPanelLayout);
        checkoutPanelLayout.setHorizontalGroup(
            checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, checkoutPanelLayout.createSequentialGroup()
                .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, checkoutPanelLayout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(cvvLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(fNameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lNameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cardLabel))
                            .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(emailLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(billingAddressLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(zipCodeLabel))
                        .addGap(25, 25, 25)
                        .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(fNameTextField)
                            .addComponent(lNameTextField)
                            .addComponent(cardTextField)
                            .addComponent(cvvTextField)
                            .addComponent(billingAddressTextField)
                            .addComponent(zipCodeTextField)
                            .addComponent(emailTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)))
                    .addGroup(checkoutPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(confirmButton)))
                .addGap(48, 48, 48))
        );
        checkoutPanelLayout.setVerticalGroup(
            checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(checkoutPanelLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fNameLabel)
                    .addComponent(fNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lNameLabel))
                .addGap(32, 32, 32)
                .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cardTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cardLabel))
                .addGap(57, 57, 57)
                .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cvvTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cvvLabel))
                .addGap(32, 32, 32)
                .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(billingAddressTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(billingAddressLabel))
                .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(checkoutPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 484, Short.MAX_VALUE)
                        .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(emailTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(emailLabel)))
                    .addGroup(checkoutPanelLayout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(zipCodeTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(zipCodeLabel))
                        .addGap(70, 70, 70)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(confirmButton)
                .addGap(12, 12, 12))
        );

        getContentPane().add(checkoutPanel, "card13");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void basicBackButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_basicBackButtonActionPerformed
        // TODO add your handling code here:
        ((java.awt.CardLayout) getContentPane().getLayout()).show(getContentPane(), "card7");
    }//GEN-LAST:event_basicBackButtonActionPerformed

    private void intermediateBackButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_intermediateBackButtonActionPerformed
        // TODO add your handling code here:
        ((java.awt.CardLayout) getContentPane().getLayout()).show(getContentPane(), "card7");
    }//GEN-LAST:event_intermediateBackButtonActionPerformed

    private void boxClassesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boxClassesActionPerformed
        // TODO add your handling code here:
        if (!loggedInStaff.isBlank()) {
    showStaffList("Intermediate");
}
    }//GEN-LAST:event_boxClassesActionPerformed

    private void backToClassOverview1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backToClassOverview1ActionPerformed
        // TODO add your handling code here:
        showCard("card3");
    }//GEN-LAST:event_backToClassOverview1ActionPerformed

    private void beginnerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_beginnerButtonActionPerformed
        // TODO add your handling code here:
        showStaffList("Beginner");
    }//GEN-LAST:event_beginnerButtonActionPerformed

    private void intermediateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_intermediateButtonActionPerformed
        // TODO add your handling code here:
        showStaffList("Intermediate");
    }//GEN-LAST:event_intermediateButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        // TODO add your handling code here:

registrationId = "";
loggedInStaff = "";
newLoginView.clearCredentials();
showCard("card2");

    }//GEN-LAST:event_logoutButtonActionPerformed

    private void cmbInstructorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbInstructorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbInstructorActionPerformed

    private void btnSelectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelectActionPerformed
        // TODO add your handling code here:
        confirmCourseInstructor();



    }//GEN-LAST:event_btnSelectActionPerformed

    private void confirmButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmButtonActionPerformed
        // TODO add your handling code here:
        sendReceipt();
    }//GEN-LAST:event_confirmButtonActionPerformed

    private void fNameTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fNameTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fNameTextFieldActionPerformed

    private void lNameTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lNameTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lNameTextFieldActionPerformed

    private void cardTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cardTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cardTextFieldActionPerformed

    private void emailTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailTextFieldActionPerformed

    private void userFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_userFieldActionPerformed

    private void loginButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_loginButtonActionPerformed

    private void checkoutButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkoutButton2ActionPerformed
        // TODO add your handling code here:

try {
    refreshCart();

    if (cartRows.isEmpty()) {
        return;
    }

    if (!"RECEIPT_SENT".equals(studentStatus)) {
        PortalStore.setStatus(
                registrationId, studentEmail, "CHECKOUT");
        studentStatus = "CHECKOUT";
    }

    showCard("card13");

} catch (Exception ex) {
    showError(ex);
}

    }//GEN-LAST:event_checkoutButton2ActionPerformed

    private void advancedBackButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_advancedBackButtonActionPerformed
        // TODO add your handling code here:
       ((java.awt.CardLayout) getContentPane().getLayout()).show(getContentPane(), "card7");

    }//GEN-LAST:event_advancedBackButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new portalFrame().setVisible(true));
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton Beginner;
    private javax.swing.JPanel IntermediateClassContainer;
    private javax.swing.JButton advancedBackButton;
    private javax.swing.JButton advancedButton;
    private javax.swing.JPanel advancedClassContainer;
    private javax.swing.JLabel advancedClassLabel;
    private javax.swing.JPanel advancedClassSelection;
    private javax.swing.JLabel advancedCoursePanel;
    private javax.swing.JPanel advancedStudentList;
    private javax.swing.JLabel advancedStudentListLabel;
    private javax.swing.JScrollPane advancedStudentListScroll;
    private javax.swing.JTable advancedStudentTable;
    private javax.swing.JLabel advancedTheory;
    private javax.swing.JPanel advancedTheoryPanel;
    private javax.swing.JButton backToClassOverview;
    private javax.swing.JButton backToClassOverview1;
    private javax.swing.JButton backToClassOverview2;
    private javax.swing.JLabel barreChordsLabel;
    private javax.swing.JPanel barreChordsPanel;
    private javax.swing.JButton basicBackButton;
    private javax.swing.JLabel basicTheoryLabel;
    private javax.swing.JPanel basicTheoryPanel;
    private javax.swing.JButton beginnerButton;
    private javax.swing.JPanel beginnerClassContainer;
    private javax.swing.JPanel beginnerClassSelection;
    private javax.swing.JPanel beginnerStudentList;
    private javax.swing.JScrollPane beginnerStudentListScrollPane;
    private javax.swing.JLabel begnnerStudentListLabel;
    private javax.swing.JLabel billingAddressLabel;
    private javax.swing.JTextField billingAddressTextField;
    private javax.swing.JComboBox<String> boxClasses;
    private javax.swing.JComboBox<String> boxClasses1;
    private javax.swing.JButton btnSelect;
    private javax.swing.JLabel cardLabel;
    private javax.swing.JTextField cardTextField;
    private javax.swing.JPanel cartPanel;
    private javax.swing.JScrollPane cartScrollPanel2;
    private javax.swing.JButton checkoutButton2;
    private javax.swing.JPanel checkoutPanel;
    private javax.swing.JLabel classOverviewLabel;
    private javax.swing.JComboBox<String> cmbInstructor;
    private javax.swing.JLabel commonChordsLabel;
    private javax.swing.JPanel commonChordsPanel;
    private javax.swing.JScrollPane companyNameScroll;
    private javax.swing.JLabel composition;
    private javax.swing.JPanel compositionPanel;
    private javax.swing.JButton confirmButton;
    private javax.swing.JLabel cvvLabel;
    private javax.swing.JTextField cvvTextField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailTextField;
    private javax.swing.JLabel fNameLabel;
    private javax.swing.JTextField fNameTextField;
    private javax.swing.JLabel fingerstyle;
    private javax.swing.JPanel fingerstyleTechniques;
    private javax.swing.JLabel guitarBasicsLabel;
    private javax.swing.JPanel guitarBasicsPanel;
    private javax.swing.JComboBox<String> guitarTypeComboBox;
    private javax.swing.JLabel guitarTypeLabel;
    private javax.swing.JLabel instructorLabel;
    private javax.swing.JPanel instructorSelection;
    private javax.swing.JButton intermediateBackButton;
    private javax.swing.JButton intermediateButton;
    private javax.swing.JLabel intermediateClassLabel;
    private javax.swing.JPanel intermediateClassSelection;
    private javax.swing.JLabel intermediateCoursePanel;
    private javax.swing.JPanel intermediateStudentList;
    private javax.swing.JLabel intermediateStudentListLabel;
    private javax.swing.JScrollPane intermediateStudentListScroll;
    private javax.swing.JTable intermediateStudentTable;
    private javax.swing.JLabel intermediateTheoryLabel;
    private javax.swing.JPanel intermediateTheoryPanel;
    private javax.swing.JLabel introCoursePanel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JTextArea jTextArea3;
    private javax.swing.JTextArea jTextArea4;
    private javax.swing.JTextArea jTextArea5;
    private javax.swing.JTextArea jTextArea6;
    private javax.swing.JToggleButton jToggleButton2;
    private javax.swing.JToggleButton jToggleButton3;
    private javax.swing.JLabel lNameLabel;
    private javax.swing.JTextField lNameTextField;
    private javax.swing.JLabel lblResult;
    private javax.swing.JPanel loginBackgroundPanel;
    private javax.swing.JPanel loginBackgroundPanel1;
    private javax.swing.JButton loginButton;
    private javax.swing.JPanel loginPanel;
    private javax.swing.JButton logoutButton;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JScrollPane passwordScroll;
    private javax.swing.JLabel reviewCartLabel2;
    private javax.swing.JLabel scalesLabel;
    private javax.swing.JPanel scalesPanel;
    private javax.swing.JLabel selectClassToViewLabel;
    private javax.swing.JPanel staffClassOverview;
    private javax.swing.JPanel studentLevelSelect;
    private javax.swing.JTable studentTable;
    private javax.swing.JPasswordField userField;
    private javax.swing.JScrollPane userScroll;
    private javax.swing.JLabel zipCodeLabel;
    private javax.swing.JTextField zipCodeTextField;
    // End of variables declaration//GEN-END:variables
}
