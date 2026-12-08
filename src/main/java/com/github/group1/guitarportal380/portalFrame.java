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
        fillImage(jLabel1, guitarBasicsPanel);
        fillImage(jLabel2, commonChordsPanel);
        fillImage(jLabel3, basicTheoryPanel);
        fillImage(jLabel4, scalesPanel);
        fillImage(jLabel5, barreChordsPanel);
        fillImage(jLabel6, intermediateTheoryPanel);
        fillImage(jLabel7, compositionPanel);
        fillImage(jLabel8, fingerstyleTechniques);
        fillImage(jLabel9, advancedTheoryPanel);
        
        centerCard(beginnerStudentList, "card4");
        centerCard(intermediateStudentList, "card5");
        centerCard(advancedStudentList, "card6");
        centerCard(studentLevelSelect, "card7");
        centerCard(beginnerClassSelection, "card8");
        centerCard(intermediateClassSelection, "card9");
        centerCard(advancedClassSelection, "card10");
        centerCard(instructorSelection, "card11");
        centerCard(cartPanel, "card12");
        centerCard(checkoutPanel, "card13");

setMinimumSize(new java.awt.Dimension(800, 600));
        
    // Staff class overview: center everything and stop the title being cut off.
    staffClassOverview.removeAll();
    staffClassOverview.setLayout(new java.awt.GridBagLayout());

    classOverviewLabel.setPreferredSize(null);
    classOverviewLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    selectClassToViewLabel.setPreferredSize(null);
    selectClassToViewLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    java.awt.Dimension levelBtn = new java.awt.Dimension(180, 42);
    beginnerButton.setPreferredSize(levelBtn);
    intermediateButton.setPreferredSize(levelBtn);
    advancedButton.setPreferredSize(levelBtn);
    logoutButton.setPreferredSize(levelBtn);

    java.awt.GridBagConstraints gc = new java.awt.GridBagConstraints();
    gc.gridx = 0;
    gc.insets = new java.awt.Insets(12, 0, 12, 0);

    gc.gridy = 0; staffClassOverview.add(classOverviewLabel, gc);
    gc.gridy = 1; staffClassOverview.add(selectClassToViewLabel, gc);

    gc.insets = new java.awt.Insets(14, 0, 14, 0);
    gc.gridy = 2; staffClassOverview.add(beginnerButton, gc);
    gc.gridy = 3; staffClassOverview.add(intermediateButton, gc);
    gc.gridy = 4; staffClassOverview.add(advancedButton, gc);

    gc.insets = new java.awt.Insets(40, 0, 12, 0);   // extra space above Logout
    gc.gridy = 5; staffClassOverview.add(logoutButton, gc);
        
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


        java.awt.Dimension size = new java.awt.Dimension(1000, 800);
        for (java.awt.Component c : getContentPane().getComponents()) {
            if (c instanceof javax.swing.JPanel) {
                c.setPreferredSize(size);
            }
        }
        
        setUpPanelClicks();
        showCard("card2");
        pack();
        setLocationRelativeTo(null); // optional: center the window
        
javax.swing.table.DefaultTableCellRenderer headerRenderer =
        new javax.swing.table.DefaultTableCellRenderer();

headerRenderer.setBackground(new java.awt.Color(185, 28, 28));
headerRenderer.setForeground(java.awt.Color.WHITE);
headerRenderer.setFont(new java.awt.Font("Segoe UI", 1, 14));
headerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
headerRenderer.setOpaque(true);

intermediateStudentTable.getTableHeader()
        .setDefaultRenderer(headerRenderer);

intermediateStudentTable.getTableHeader()
        .setPreferredSize(new java.awt.Dimension(0, 40)); 

advancedStudentTable.getTableHeader()
        .setDefaultRenderer(headerRenderer);

advancedStudentTable.getTableHeader()
        .setPreferredSize(new java.awt.Dimension(0, 40));
 
styleBeginnerCard();

    }
    
        private void styleBeginnerCard() {
    java.awt.Color red = new java.awt.Color(185, 28, 28);

    begnnerStudentListLabel.setFont(new java.awt.Font("Segoe UI", 1, 28));
    begnnerStudentListLabel.setForeground(red);
    begnnerStudentListLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    guitarTypeLabel.setText("Class:");
    backToClassOverview.setText("Back to overview");
    backToClassOverview.setFocusPainted(false);

    beginnerStudentListScrollPane.setBackground(java.awt.Color.WHITE);
    beginnerStudentListScrollPane.setBorder(javax.swing.BorderFactory.createLineBorder(red));
    studentTable.setBorder(javax.swing.BorderFactory.createLineBorder(red));
    studentTable.setFont(new java.awt.Font("Segoe UI", 0, 14));
    studentTable.setFillsViewportHeight(true);
    studentTable.setGridColor(new java.awt.Color(230, 230, 230));
    studentTable.setRowHeight(40);
    studentTable.setSelectionBackground(red);
    studentTable.setSelectionForeground(java.awt.Color.WHITE);
    studentTable.setShowHorizontalLines(true);

    javax.swing.table.DefaultTableCellRenderer headerRenderer =
            new javax.swing.table.DefaultTableCellRenderer();
    headerRenderer.setBackground(red);
    headerRenderer.setForeground(java.awt.Color.WHITE);
    headerRenderer.setFont(new java.awt.Font("Segoe UI", 1, 14));
    headerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
    headerRenderer.setOpaque(true);
    studentTable.getTableHeader().setDefaultRenderer(headerRenderer);
    studentTable.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 40));

    javax.swing.JPanel left = new javax.swing.JPanel(
            new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
    left.setOpaque(false);
    left.add(backToClassOverview);

    javax.swing.JPanel right = new javax.swing.JPanel(
            new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 6, 0));
    right.setOpaque(false);
    right.add(guitarTypeLabel);
    right.add(guitarTypeComboBox);

    javax.swing.JPanel topBar = new javax.swing.JPanel(new java.awt.BorderLayout());
    topBar.setBackground(java.awt.Color.WHITE);
    topBar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
    topBar.add(left, java.awt.BorderLayout.WEST);
    topBar.add(begnnerStudentListLabel, java.awt.BorderLayout.CENTER);
    topBar.add(right, java.awt.BorderLayout.EAST);

    beginnerStudentList.removeAll();
    beginnerStudentList.setLayout(new java.awt.BorderLayout());
    beginnerStudentList.add(topBar, java.awt.BorderLayout.NORTH);
    beginnerStudentList.add(beginnerStudentListScrollPane, java.awt.BorderLayout.CENTER);
}
        //Panel event listener
    
 private void loadClassStudents(
        javax.swing.JTable table,
        String level,
        javax.swing.JComboBox<String> dropdown) {

    javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(
                    new String[] {
                        "Student Name", "Username", "Class", "Instructor"
                    }, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    table.setModel(model);

    Object selected = dropdown.getSelectedItem();

    if (selected == null || selected.toString().trim().isEmpty()) {
        return;
    }

    String className = selected.toString().trim();

    try (java.io.InputStream input =
                 java.nio.file.Files.newInputStream(EXCEL_PATH);
         org.apache.poi.ss.usermodel.Workbook workbook =
                 org.apache.poi.ss.usermodel.WorkbookFactory.create(input)) {

        org.apache.poi.ss.usermodel.Sheet sheet =
                workbook.getSheet("Registrations");

        if (sheet == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Registrations worksheet was not found.");
            return;
        }

        org.apache.poi.ss.usermodel.DataFormatter formatter =
                new org.apache.poi.ss.usermodel.DataFormatter();

        // Skip the header row.
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            org.apache.poi.ss.usermodel.Row row = sheet.getRow(i);

            if (row == null) {
                continue;
            }

            String savedLevel =
                    formatter.formatCellValue(row.getCell(3)).trim();
            String savedClass =
                    formatter.formatCellValue(row.getCell(4)).trim();

            if (level.equalsIgnoreCase(savedLevel)
                    && className.equalsIgnoreCase(savedClass)) {

                model.addRow(new Object[] {
                    formatter.formatCellValue(row.getCell(1)),
                    formatter.formatCellValue(row.getCell(2)),
                    savedClass,
                    formatter.formatCellValue(row.getCell(5))
                });
            }
        }

    } catch (Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Could not load students:\n" + ex.getMessage());
    }
}

 // Paints its image to fill the whole label, cropping the overflow
// instead of stretching it.
private static class FillLabel extends javax.swing.JLabel {
    private final java.awt.Image img;

    FillLabel(javax.swing.Icon icon) {
        img = ((javax.swing.ImageIcon) icon).getImage();
    }

    @Override
    protected void paintComponent(java.awt.Graphics g) {
        int w = getWidth(), h = getHeight();
        int iw = img.getWidth(null), ih = img.getHeight(null);
        if (iw <= 0 || ih <= 0) return;
        double s = Math.min((double) w / iw, (double) h / ih);
        int dw = (int) Math.ceil(iw * s), dh = (int) Math.ceil(ih * s);
        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
        g2.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION,
                java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(img, (w - dw) / 2, (h - dh) / 2, dw, dh, this);
        g2.dispose();
    }
}

private void fillImage(javax.swing.JLabel old, javax.swing.JPanel panel) {
    FillLabel fill = new FillLabel(old.getIcon());
    fill.setAlignmentX(0.5F);
    fill.setPreferredSize(new java.awt.Dimension(10, 210));
    fill.setMinimumSize(new java.awt.Dimension(10, 100));
    fill.setMaximumSize(new java.awt.Dimension(
            Integer.MAX_VALUE, Integer.MAX_VALUE));
    int index = panel.getComponentZOrder(old);
    panel.remove(old);
    panel.add(fill, index);
}
        
private final java.util.Deque<String> history = new java.util.ArrayDeque<>();
private String currentCard = "";

private void showCard(String card) {
    if (card.equals(currentCard)) return;

    // Don't remember the login screen as somewhere to go back to.
    if (!currentCard.isEmpty() &&!"card2".equals(currentCard)) {
        history.push(currentCard);
    }
    currentCard = card;
    ((java.awt.CardLayout) getContentPane().getLayout())
            .show(getContentPane(), card);
}

private void goBack() {
    if (history.isEmpty()) return;
    currentCard = history.pop();
    ((java.awt.CardLayout) getContentPane().getLayout())
            .show(getContentPane(), currentCard);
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

    // Wraps a card so it stays centered when the window is resized.
    private void centerCard(javax.swing.JPanel panel, String name) {
    getContentPane().remove(panel);
    panel.setVisible(true);
    panel.setPreferredSize(new java.awt.Dimension(1000, 800));

    javax.swing.JPanel wrapper =
            new javax.swing.JPanel(new java.awt.GridBagLayout());
    wrapper.setBackground(panel.getBackground());
    wrapper.add(panel);

    getContentPane().add(wrapper, name);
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
        jLabel10 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        Beginner = new javax.swing.JToggleButton();
        beginnerIcon = new javax.swing.JLabel();
        years = new javax.swing.JLabel();
        beginnerDescription = new javax.swing.JLabel();
        beginnerLevelIcon = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jToggleButton3 = new javax.swing.JToggleButton();
        expertIcon = new javax.swing.JLabel();
        expertDescription = new javax.swing.JLabel();
        years2 = new javax.swing.JLabel();
        expertLevelIcon = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jToggleButton2 = new javax.swing.JToggleButton();
        intermediateIcon = new javax.swing.JLabel();
        intermediateDescription = new javax.swing.JLabel();
        years1 = new javax.swing.JLabel();
        intermediateLevelIcon = new javax.swing.JLabel();
        levelSelectLogout = new javax.swing.JButton();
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
        jLabel1 = new javax.swing.JLabel();
        guitarBasicsDescription = new javax.swing.JLabel();
        guitarBasicsPrice = new javax.swing.JLabel();
        commonChordsPanel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        commonChordsDescription = new javax.swing.JLabel();
        commonChordsPrice = new javax.swing.JLabel();
        basicTheoryPanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        basicTheoryDescription = new javax.swing.JLabel();
        basicTheoryPrice = new javax.swing.JLabel();
        commonChordsLabel = new javax.swing.JLabel();
        guitarBasicsLabel = new javax.swing.JLabel();
        basicTheoryLabel = new javax.swing.JLabel();
        basicBackButton = new javax.swing.JButton();
        intermediateClassSelection = new javax.swing.JPanel();
        intermediateCoursePanel = new javax.swing.JLabel();
        IntermediateClassContainer = new javax.swing.JPanel();
        scalesPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        scalesDescription = new javax.swing.JLabel();
        scalesPrices = new javax.swing.JLabel();
        barreChordsPanel = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        barrechordsDescription = new javax.swing.JLabel();
        barrechordsPrice = new javax.swing.JLabel();
        intermediateTheoryPanel = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        intermediateTheoryDescription = new javax.swing.JLabel();
        intermediateTheoryDescriptionPrice = new javax.swing.JLabel();
        barreChordsLabel = new javax.swing.JLabel();
        scalesLabel = new javax.swing.JLabel();
        intermediateTheoryLabel = new javax.swing.JLabel();
        intermediateBackButton = new javax.swing.JButton();
        advancedClassSelection = new javax.swing.JPanel();
        advancedCoursePanel = new javax.swing.JLabel();
        advancedClassContainer = new javax.swing.JPanel();
        compositionPanel = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        compositionDescription = new javax.swing.JLabel();
        compositionPrice = new javax.swing.JLabel();
        fingerstyleTechniques = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        fingerstyleDescription = new javax.swing.JLabel();
        fingerstylePrice = new javax.swing.JLabel();
        advancedTheoryPanel = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        advancedtheoryDescription = new javax.swing.JLabel();
        advancedtheoryPrice = new javax.swing.JLabel();
        fingerstyle = new javax.swing.JLabel();
        composition = new javax.swing.JLabel();
        advancedTheory = new javax.swing.JLabel();
        advancedBackButton = new javax.swing.JButton();
        instructorSelection = new javax.swing.JPanel();
        instructorLabel = new javax.swing.JLabel();
        cmbInstructor = new javax.swing.JComboBox<>();
        InstructorSelectBackButton = new javax.swing.JButton();
        lblResult = new javax.swing.JLabel();
        btnSelect1 = new javax.swing.JButton();
        cartPanel = new javax.swing.JPanel();
        checkoutButton2 = new javax.swing.JButton();
        reviewCartLabel2 = new javax.swing.JLabel();
        cartScrollPanel2 = new javax.swing.JScrollPane();
        checkoutBackButton = new javax.swing.JButton();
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
        confirmButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1226, Short.MAX_VALUE)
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
            .addGap(0, 1996, Short.MAX_VALUE)
            .addGroup(loginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(loginBackgroundPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(loginPanelLayout.createSequentialGroup()
                    .addComponent(loginBackgroundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        loginPanelLayout.setVerticalGroup(
            loginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1624, Short.MAX_VALUE)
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

        classOverviewLabel.setFont(new java.awt.Font("Berlin Sans FB", 1, 36)); // NOI18N
        classOverviewLabel.setText("Class Overview");
        classOverviewLabel.setPreferredSize(new java.awt.Dimension(257, 45));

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
        advancedButton.addActionListener(this::advancedButtonActionPerformed);

        logoutButton.setBackground(new java.awt.Color(185, 28, 28));
        logoutButton.setForeground(new java.awt.Color(255, 255, 255));
        logoutButton.setText("Logout");
        logoutButton.addActionListener(this::logoutButtonActionPerformed);

        javax.swing.GroupLayout staffClassOverviewLayout = new javax.swing.GroupLayout(staffClassOverview);
        staffClassOverview.setLayout(staffClassOverviewLayout);
        staffClassOverviewLayout.setHorizontalGroup(
            staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(staffClassOverviewLayout.createSequentialGroup()
                .addGroup(staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(staffClassOverviewLayout.createSequentialGroup()
                        .addGap(619, 619, 619)
                        .addGroup(staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(intermediateButton)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, staffClassOverviewLayout.createSequentialGroup()
                                .addComponent(logoutButton)
                                .addGap(11, 11, 11))
                            .addComponent(beginnerButton, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(advancedButton, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(staffClassOverviewLayout.createSequentialGroup()
                        .addGap(481, 481, 481)
                        .addGroup(staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(classOverviewLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(selectClassToViewLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(1258, Short.MAX_VALUE))
        );
        staffClassOverviewLayout.setVerticalGroup(
            staffClassOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(staffClassOverviewLayout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(classOverviewLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(selectClassToViewLabel)
                .addGap(52, 52, 52)
                .addComponent(beginnerButton)
                .addGap(59, 59, 59)
                .addComponent(intermediateButton)
                .addGap(67, 67, 67)
                .addComponent(advancedButton)
                .addGap(79, 79, 79)
                .addComponent(logoutButton)
                .addContainerGap(1142, Short.MAX_VALUE))
        );

        getContentPane().add(staffClassOverview, "card3");

        studentLevelSelect.setBackground(new java.awt.Color(255, 255, 255));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(185, 28, 28));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("SELECT YOUR LEVEL");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(185, 28, 28), 2));
        jPanel1.setEnabled(false);
        jPanel1.setMaximumSize(new java.awt.Dimension(300, 400));
        jPanel1.setMinimumSize(new java.awt.Dimension(300, 400));
        jPanel1.setPreferredSize(new java.awt.Dimension(300, 400));

        Beginner.setBackground(new java.awt.Color(185, 28, 28));
        Beginner.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Beginner.setForeground(new java.awt.Color(255, 255, 255));
        Beginner.setText("Select Beginner");

        beginnerIcon.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        beginnerIcon.setForeground(new java.awt.Color(185, 28, 28));
        beginnerIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        beginnerIcon.setText("BEGINNER");

        years.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        years.setForeground(new java.awt.Color(185, 28, 28));
        years.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        years.setText("0-1 Year of Experience");

        beginnerDescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        beginnerDescription.setForeground(new java.awt.Color(51, 51, 51));
        beginnerDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        beginnerDescription.setText("<html><center>Learn basic chords, strumming techniques,<br>guitar fundamentals and basic music theory.</center></html>");

        beginnerLevelIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/beginnerLevel.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Beginner, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(beginnerLevelIcon))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(beginnerIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(years))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(beginnerDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(10, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(beginnerIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(beginnerLevelIcon)
                .addGap(18, 18, 18)
                .addComponent(beginnerDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(years)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                .addComponent(Beginner)
                .addGap(37, 37, 37))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(185, 28, 28), 2));
        jPanel4.setMaximumSize(new java.awt.Dimension(300, 400));
        jPanel4.setMinimumSize(new java.awt.Dimension(300, 400));
        jPanel4.setPreferredSize(new java.awt.Dimension(300, 400));

        jToggleButton3.setBackground(new java.awt.Color(185, 28, 28));
        jToggleButton3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jToggleButton3.setForeground(new java.awt.Color(255, 255, 255));
        jToggleButton3.setText("Expert:");

        expertIcon.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        expertIcon.setForeground(new java.awt.Color(185, 28, 28));
        expertIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        expertIcon.setText("Expert");

        expertDescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        expertDescription.setForeground(new java.awt.Color(51, 51, 51));
        expertDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        expertDescription.setText("<html><center>Master complex guitar techniques,<br>improvisation, soloing and advanced theory.</center></html>");

        years2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        years2.setForeground(new java.awt.Color(185, 28, 28));
        years2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        years2.setText("4+ Years of Experience");

        expertLevelIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/advancedLevel.png"))); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(expertDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(77, 77, 77))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(expertLevelIcon)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(years2))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(expertIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jToggleButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addComponent(expertIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(expertLevelIcon)
                .addGap(18, 18, 18)
                .addComponent(expertDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(years2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addComponent(jToggleButton3)
                .addGap(38, 38, 38))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(185, 28, 28), 2));
        jPanel5.setMaximumSize(new java.awt.Dimension(300, 400));
        jPanel5.setMinimumSize(new java.awt.Dimension(300, 400));
        jPanel5.setPreferredSize(new java.awt.Dimension(300, 400));

        jToggleButton2.setBackground(new java.awt.Color(185, 28, 28));
        jToggleButton2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jToggleButton2.setForeground(new java.awt.Color(255, 255, 255));
        jToggleButton2.setText("Select Intermediate");

        intermediateIcon.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        intermediateIcon.setForeground(new java.awt.Color(185, 28, 28));
        intermediateIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateIcon.setText("INTERMEDIATE");

        intermediateDescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        intermediateDescription.setForeground(new java.awt.Color(51, 51, 51));
        intermediateDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateDescription.setText("<html><center>Develop chord progressions, scales,<br>fingerpicking and lead guitar techniques.</center></html>");

        years1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        years1.setForeground(new java.awt.Color(185, 28, 28));
        years1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        years1.setText("1-3 Years of Experience");

        intermediateLevelIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/intermediateLevel.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jToggleButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(intermediateLevelIcon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(intermediateDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(years1)))
                .addGap(0, 10, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(intermediateIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addComponent(intermediateIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(intermediateLevelIcon)
                .addGap(18, 18, 18)
                .addComponent(intermediateDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(years1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)
                .addComponent(jToggleButton2)
                .addGap(37, 37, 37))
        );

        levelSelectLogout.setBackground(new java.awt.Color(204, 0, 0));
        levelSelectLogout.setForeground(new java.awt.Color(255, 255, 255));
        levelSelectLogout.setText("Logout");
        levelSelectLogout.addActionListener(this::levelSelectLogoutActionPerformed);

        javax.swing.GroupLayout studentLevelSelectLayout = new javax.swing.GroupLayout(studentLevelSelect);
        studentLevelSelect.setLayout(studentLevelSelectLayout);
        studentLevelSelectLayout.setHorizontalGroup(
            studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, studentLevelSelectLayout.createSequentialGroup()
                .addContainerGap(1006, Short.MAX_VALUE)
                .addGroup(studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(levelSelectLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(studentLevelSelectLayout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addGroup(studentLevelSelectLayout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(54, 54, 54))
        );
        studentLevelSelectLayout.setVerticalGroup(
            studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(studentLevelSelectLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel10)
                .addGap(45, 45, 45)
                .addGroup(studentLevelSelectLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 526, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 526, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 526, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addComponent(levelSelectLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(911, Short.MAX_VALUE))
        );

        getContentPane().add(studentLevelSelect, "card7");

        beginnerStudentList.setBackground(new java.awt.Color(255, 255, 255));
        beginnerStudentList.setPreferredSize(new java.awt.Dimension(1000, 700));

        begnnerStudentListLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        begnnerStudentListLabel.setText("Beginner Student List");

        guitarTypeLabel.setText("Guitar Type:");

        guitarTypeComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Guitar Basics", "Common Chords", "Basic Theory", " " }));
        guitarTypeComboBox.addActionListener(this::guitarTypeComboBoxActionPerformed);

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
        backToClassOverview.addActionListener(this::backToClassOverviewActionPerformed);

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
                .addContainerGap(1307, Short.MAX_VALUE))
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

        intermediateStudentListLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        intermediateStudentListLabel.setForeground(new java.awt.Color(185, 28, 28));
        intermediateStudentListLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateStudentListLabel.setText("Intermediate Student List");

        intermediateStudentListScroll.setBackground(new java.awt.Color(255, 255, 255));
        intermediateStudentListScroll.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(185, 28, 28)));

        intermediateStudentTable.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(185, 28, 28)));
        intermediateStudentTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        intermediateStudentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "StudentID", "First Name", "Last Name", "Status"
            }
        ));
        intermediateStudentTable.setFillsViewportHeight(true);
        intermediateStudentTable.setGridColor(new java.awt.Color(230, 230, 230));
        intermediateStudentTable.setRowHeight(40);
        intermediateStudentTable.setSelectionBackground(new java.awt.Color(185, 28, 28));
        intermediateStudentTable.setSelectionForeground(new java.awt.Color(255, 255, 255));
        intermediateStudentTable.setShowHorizontalLines(true);
        intermediateStudentListScroll.setViewportView(intermediateStudentTable);

        boxClasses.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Scales", "Barre Chords", "Intermediate Theory", " ", " " }));
        boxClasses.addActionListener(this::boxClassesActionPerformed);

        intermediateClassLabel.setText("Class:");

        backToClassOverview1.setBackground(new java.awt.Color(185, 28, 28));
        backToClassOverview1.setForeground(new java.awt.Color(255, 255, 255));
        backToClassOverview1.setText("Back to overview");
        backToClassOverview1.setFocusPainted(false);
        backToClassOverview1.addActionListener(this::backToClassOverview1ActionPerformed);

        javax.swing.GroupLayout intermediateStudentListLayout = new javax.swing.GroupLayout(intermediateStudentList);
        intermediateStudentList.setLayout(intermediateStudentListLayout);
        intermediateStudentListLayout.setHorizontalGroup(
            intermediateStudentListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(intermediateStudentListLayout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(backToClassOverview1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 180, Short.MAX_VALUE)
                .addComponent(intermediateStudentListLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 837, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 182, Short.MAX_VALUE)
                .addComponent(intermediateClassLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boxClasses, 0, 508, Short.MAX_VALUE)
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
                .addComponent(intermediateStudentListScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 1574, Short.MAX_VALUE))
        );

        getContentPane().add(intermediateStudentList, "card5");

        advancedStudentList.setBackground(new java.awt.Color(255, 255, 255));

        boxClasses1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Composition", "Fingerstyle Techniques", "Advanced Theory" }));
        boxClasses1.addActionListener(this::boxClasses1ActionPerformed);

        backToClassOverview2.setBackground(new java.awt.Color(185, 28, 28));
        backToClassOverview2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        backToClassOverview2.setForeground(new java.awt.Color(255, 255, 255));
        backToClassOverview2.setText("Back to Overview");
        backToClassOverview2.setFocusPainted(false);
        backToClassOverview2.addActionListener(this::backToClassOverview2ActionPerformed);

        advancedClassLabel.setText("Class:");

        advancedStudentListLabel.setBackground(new java.awt.Color(255, 255, 255));
        advancedStudentListLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        advancedStudentListLabel.setForeground(new java.awt.Color(185, 28, 28));
        advancedStudentListLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        advancedStudentListLabel.setText("Advanced Student List");

        advancedStudentListScroll.setBackground(new java.awt.Color(255, 255, 255));
        advancedStudentListScroll.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(185, 28, 28)));

        advancedStudentTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        advancedStudentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Student ID", "First Name", "Last Name", "Status"
            }
        ));
        advancedStudentTable.setFillsViewportHeight(true);
        advancedStudentTable.setGridColor(new java.awt.Color(230, 230, 230));
        advancedStudentTable.setSelectionBackground(new java.awt.Color(185, 28, 28));
        advancedStudentTable.setSelectionForeground(new java.awt.Color(255, 255, 255));
        advancedStudentTable.setShowHorizontalLines(true);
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
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 342, Short.MAX_VALUE)
                        .addComponent(advancedStudentListLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 904, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 344, Short.MAX_VALUE)
                        .addComponent(advancedClassLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(boxClasses1, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        beginnerClassSelection.setPreferredSize(new java.awt.Dimension(1342, 1342));

        introCoursePanel.setFont(new java.awt.Font("Berlin Sans FB", 1, 36)); // NOI18N
        introCoursePanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        introCoursePanel.setText("<html><center>Introductory <br>Courses</center></html>");

        beginnerClassContainer.setPreferredSize(new java.awt.Dimension(760, 300));
        beginnerClassContainer.setLayout(new java.awt.GridLayout(1, 3, 30, 0));

        guitarBasicsPanel.setBackground(new java.awt.Color(0, 0, 0));
        guitarBasicsPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));
        guitarBasicsPanel.setLayout(new javax.swing.BoxLayout(guitarBasicsPanel, javax.swing.BoxLayout.Y_AXIS));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/istockphoto-596345112-612x612.jpg"))); // NOI18N
        jLabel1.setAlignmentX(0.5F);
        guitarBasicsPanel.add(jLabel1);

        guitarBasicsDescription.setForeground(new java.awt.Color(255, 255, 255));
        guitarBasicsDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        guitarBasicsDescription.setText("<html> <center> Learn proper guitar positioning,<br> tuning, picking, and fundamental<br> playing techniques. </center> </html>");
        guitarBasicsDescription.setAlignmentX(0.5F);
        guitarBasicsPanel.add(guitarBasicsDescription);

        guitarBasicsPrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        guitarBasicsPrice.setForeground(new java.awt.Color(255, 51, 51));
        guitarBasicsPrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        guitarBasicsPrice.setText("$49.99");
        guitarBasicsPrice.setAlignmentX(0.5F);
        guitarBasicsPanel.add(guitarBasicsPrice);

        beginnerClassContainer.add(guitarBasicsPanel);

        commonChordsPanel.setBackground(new java.awt.Color(0, 0, 0));
        commonChordsPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        commonChordsPanel.setLayout(new javax.swing.BoxLayout(commonChordsPanel, javax.swing.BoxLayout.Y_AXIS));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/images.jpg"))); // NOI18N
        jLabel2.setText("jLabel2");
        jLabel2.setAlignmentX(0.5F);
        jLabel2.setPreferredSize(new java.awt.Dimension(232, 140));
        commonChordsPanel.add(jLabel2);

        commonChordsDescription.setForeground(new java.awt.Color(255, 255, 255));
        commonChordsDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        commonChordsDescription.setText("<html> <center> Learn essential open chords,<br> smooth chord transitions, and<br> basic strumming patterns. </center> </html>");
        commonChordsDescription.setAlignmentX(0.5F);
        commonChordsPanel.add(commonChordsDescription);

        commonChordsPrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        commonChordsPrice.setForeground(new java.awt.Color(255, 51, 51));
        commonChordsPrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        commonChordsPrice.setText("$59.99");
        commonChordsPrice.setAlignmentX(0.5F);
        commonChordsPanel.add(commonChordsPrice);

        beginnerClassContainer.add(commonChordsPanel);

        basicTheoryPanel.setBackground(new java.awt.Color(0, 0, 0));
        basicTheoryPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));
        basicTheoryPanel.setLayout(new javax.swing.BoxLayout(basicTheoryPanel, javax.swing.BoxLayout.Y_AXIS));

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Screenshot-2024-11-03-at-4.40.44 PM.jpg"))); // NOI18N
        jLabel3.setText("jLabel3");
        jLabel3.setAlignmentX(0.5F);
        basicTheoryPanel.add(jLabel3);

        basicTheoryDescription.setForeground(new java.awt.Color(255, 255, 255));
        basicTheoryDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        basicTheoryDescription.setText("<html> <center> Understand musical notes,<br> rhythm, intervals, and the<br> fundamentals of music theory. </center> </html>");
        basicTheoryDescription.setAlignmentX(0.5F);
        basicTheoryPanel.add(basicTheoryDescription);

        basicTheoryPrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        basicTheoryPrice.setForeground(new java.awt.Color(255, 51, 51));
        basicTheoryPrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        basicTheoryPrice.setText("$59.99");
        basicTheoryPrice.setAlignmentX(0.5F);
        basicTheoryPanel.add(basicTheoryPrice);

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
                .addContainerGap(1132, Short.MAX_VALUE))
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
                .addContainerGap(930, Short.MAX_VALUE))
        );

        getContentPane().add(beginnerClassSelection, "card8");

        intermediateClassSelection.setBackground(new java.awt.Color(255, 255, 255));

        intermediateCoursePanel.setFont(new java.awt.Font("Berlin Sans FB", 1, 36)); // NOI18N
        intermediateCoursePanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateCoursePanel.setText("<html><center>Intermediate <br>Courses</center></html>");

        IntermediateClassContainer.setPreferredSize(new java.awt.Dimension(760, 300));
        IntermediateClassContainer.setLayout(new java.awt.GridLayout(1, 3, 30, 0));

        scalesPanel.setBackground(new java.awt.Color(0, 0, 0));
        scalesPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));
        scalesPanel.setLayout(new javax.swing.BoxLayout(scalesPanel, javax.swing.BoxLayout.Y_AXIS));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/images.png"))); // NOI18N
        jLabel4.setText("jLabel4");
        jLabel4.setAlignmentX(0.5F);
        scalesPanel.add(jLabel4);

        scalesDescription.setForeground(new java.awt.Color(255, 255, 255));
        scalesDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        scalesDescription.setText("<html> <center> Explore major, minor, and<br> pentatonic scales for soloing<br> and improvisation. </center> </html>");
        scalesDescription.setAlignmentX(0.5F);
        scalesPanel.add(scalesDescription);

        scalesPrices.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        scalesPrices.setForeground(new java.awt.Color(255, 51, 51));
        scalesPrices.setText("$59.99");
        scalesPrices.setAlignmentX(0.5F);
        scalesPanel.add(scalesPrices);

        IntermediateClassContainer.add(scalesPanel);

        barreChordsPanel.setBackground(new java.awt.Color(0, 0, 0));
        barreChordsPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        barreChordsPanel.setLayout(new javax.swing.BoxLayout(barreChordsPanel, javax.swing.BoxLayout.Y_AXIS));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/E-major-barre-shape-1.jpg"))); // NOI18N
        jLabel5.setText("jLabel5");
        jLabel5.setAlignmentX(0.5F);
        barreChordsPanel.add(jLabel5);

        barrechordsDescription.setForeground(new java.awt.Color(255, 255, 255));
        barrechordsDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        barrechordsDescription.setText("<html> <center> Develop finger strength and<br> master movable chord shapes<br> across the guitar fretboard. </center> </html>");
        barrechordsDescription.setAlignmentX(0.5F);
        barreChordsPanel.add(barrechordsDescription);

        barrechordsPrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        barrechordsPrice.setForeground(new java.awt.Color(255, 51, 51));
        barrechordsPrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        barrechordsPrice.setText("$59.99");
        barrechordsPrice.setAlignmentX(0.5F);
        barreChordsPanel.add(barrechordsPrice);

        IntermediateClassContainer.add(barreChordsPanel);

        intermediateTheoryPanel.setBackground(new java.awt.Color(0, 0, 0));
        intermediateTheoryPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));
        intermediateTheoryPanel.setLayout(new javax.swing.BoxLayout(intermediateTheoryPanel, javax.swing.BoxLayout.Y_AXIS));

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/images (1).jpg"))); // NOI18N
        jLabel6.setText("jLabel6");
        jLabel6.setAlignmentX(0.5F);
        intermediateTheoryPanel.add(jLabel6);

        intermediateTheoryDescription.setForeground(new java.awt.Color(255, 255, 255));
        intermediateTheoryDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateTheoryDescription.setText("<html>\n<center>\nExplore chord progressions,<br>\nkey signatures, and the<br>\nprinciples of harmonization.\n</center>\n</html>");
        intermediateTheoryDescription.setAlignmentX(0.5F);
        intermediateTheoryPanel.add(intermediateTheoryDescription);

        intermediateTheoryDescriptionPrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        intermediateTheoryDescriptionPrice.setForeground(new java.awt.Color(255, 51, 51));
        intermediateTheoryDescriptionPrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intermediateTheoryDescriptionPrice.setText("$59.99");
        intermediateTheoryDescriptionPrice.setAlignmentX(0.5F);
        intermediateTheoryPanel.add(intermediateTheoryDescriptionPrice);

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
                .addContainerGap(1132, Short.MAX_VALUE))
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
                .addContainerGap(930, Short.MAX_VALUE))
        );

        getContentPane().add(intermediateClassSelection, "card9");

        advancedClassSelection.setBackground(new java.awt.Color(255, 255, 255));

        advancedCoursePanel.setFont(new java.awt.Font("Berlin Sans FB", 1, 36)); // NOI18N
        advancedCoursePanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        advancedCoursePanel.setText("<html><center>Advanced <br>Courses</center></html>");

        advancedClassContainer.setPreferredSize(new java.awt.Dimension(760, 300));
        advancedClassContainer.setLayout(new java.awt.GridLayout(1, 3, 30, 0));

        compositionPanel.setBackground(new java.awt.Color(0, 0, 0));
        compositionPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));
        compositionPanel.setLayout(new javax.swing.BoxLayout(compositionPanel, javax.swing.BoxLayout.Y_AXIS));

        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/musicComposition.jpg"))); // NOI18N
        jLabel7.setText("jLabel7");
        jLabel7.setAlignmentX(0.5F);
        compositionPanel.add(jLabel7);

        compositionDescription.setBackground(new java.awt.Color(255, 255, 255));
        compositionDescription.setForeground(new java.awt.Color(255, 255, 255));
        compositionDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        compositionDescription.setText("<html> <center> Develop original musical pieces<br> using melody, harmony, and<br> effective song structure. </center> </html>");
        compositionDescription.setAlignmentX(0.5F);
        compositionPanel.add(compositionDescription);

        compositionPrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        compositionPrice.setForeground(new java.awt.Color(255, 51, 51));
        compositionPrice.setText("$69.99");
        compositionPrice.setAlignmentX(0.5F);
        compositionPanel.add(compositionPrice);

        advancedClassContainer.add(compositionPanel);

        fingerstyleTechniques.setBackground(new java.awt.Color(0, 0, 0));
        fingerstyleTechniques.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        fingerstyleTechniques.setLayout(new javax.swing.BoxLayout(fingerstyleTechniques, javax.swing.BoxLayout.Y_AXIS));

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fingerstyle.jpg"))); // NOI18N
        jLabel8.setText("jLabel8");
        jLabel8.setAlignmentX(0.5F);
        fingerstyleTechniques.add(jLabel8);

        fingerstyleDescription.setForeground(new java.awt.Color(255, 255, 255));
        fingerstyleDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        fingerstyleDescription.setText("<html> <center> Master independent fingerpicking,<br> complex picking patterns, and<br> advanced fingerstyle arrangements. </center> </html>");
        fingerstyleDescription.setAlignmentX(0.5F);
        fingerstyleTechniques.add(fingerstyleDescription);

        fingerstylePrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        fingerstylePrice.setForeground(new java.awt.Color(255, 51, 51));
        fingerstylePrice.setText("$69.99");
        fingerstylePrice.setAlignmentX(0.5F);
        fingerstyleTechniques.add(fingerstylePrice);

        advancedClassContainer.add(fingerstyleTechniques);

        advancedTheoryPanel.setBackground(new java.awt.Color(0, 0, 0));
        advancedTheoryPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 2, true));
        advancedTheoryPanel.setLayout(new javax.swing.BoxLayout(advancedTheoryPanel, javax.swing.BoxLayout.Y_AXIS));

        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/advguitar.jpg"))); // NOI18N
        jLabel9.setText("jLabel9");
        jLabel9.setAlignmentX(0.5F);
        advancedTheoryPanel.add(jLabel9);

        advancedtheoryDescription.setForeground(new java.awt.Color(255, 255, 255));
        advancedtheoryDescription.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        advancedtheoryDescription.setText("<html> <center> Explore musical modes,<br> extended chords, and complex<br> harmonic structures. </center> </html>");
        advancedtheoryDescription.setAlignmentX(0.5F);
        advancedTheoryPanel.add(advancedtheoryDescription);

        advancedtheoryPrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        advancedtheoryPrice.setForeground(new java.awt.Color(255, 51, 51));
        advancedtheoryPrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        advancedtheoryPrice.setText("$69.99");
        advancedtheoryPrice.setAlignmentX(0.5F);
        advancedTheoryPanel.add(advancedtheoryPrice);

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
                .addContainerGap(1132, Short.MAX_VALUE))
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
                .addContainerGap(930, Short.MAX_VALUE))
        );

        getContentPane().add(advancedClassSelection, "card10");

        instructorSelection.setBackground(new java.awt.Color(255, 255, 255));

        instructorLabel.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 36)); // NOI18N
        instructorLabel.setText("Please select your Instructor");

        cmbInstructor.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 24)); // NOI18N
        cmbInstructor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dr. Smith", "Prof. Lee", "Ms. Garcia", " " }));
        cmbInstructor.addActionListener(this::cmbInstructorActionPerformed);

        InstructorSelectBackButton.setBackground(new java.awt.Color(185, 28, 28));
        InstructorSelectBackButton.setForeground(new java.awt.Color(255, 255, 255));
        InstructorSelectBackButton.setText("Go Back");
        InstructorSelectBackButton.addActionListener(this::InstructorSelectBackButtonActionPerformed);

        lblResult.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 12)); // NOI18N
        lblResult.setText("Instructor Details");

        btnSelect1.setBackground(new java.awt.Color(185, 28, 28));
        btnSelect1.setForeground(new java.awt.Color(255, 255, 255));
        btnSelect1.setText("OK");
        btnSelect1.addActionListener(this::btnSelect1ActionPerformed);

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
                        .addGap(441, 441, 441)
                        .addGroup(instructorSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblResult)
                            .addGroup(instructorSelectionLayout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addComponent(btnSelect1, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(InstructorSelectBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(instructorSelectionLayout.createSequentialGroup()
                        .addGap(400, 400, 400)
                        .addComponent(cmbInstructor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(1281, Short.MAX_VALUE))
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
                .addGap(163, 163, 163)
                .addComponent(btnSelect1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(InstructorSelectBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(1048, Short.MAX_VALUE))
        );

        getContentPane().add(instructorSelection, "card11");

        cartPanel.setBackground(new java.awt.Color(255, 255, 255));
        cartPanel.setMinimumSize(new java.awt.Dimension(800, 600));
        cartPanel.setPreferredSize(new java.awt.Dimension(1024, 768));

        checkoutButton2.setBackground(new java.awt.Color(185, 28, 28));
        checkoutButton2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkoutButton2.setForeground(new java.awt.Color(255, 255, 255));
        checkoutButton2.setText("Checkout");
        checkoutButton2.addActionListener(this::checkoutButton2ActionPerformed);

        reviewCartLabel2.setBackground(new java.awt.Color(185, 28, 28));
        reviewCartLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        reviewCartLabel2.setForeground(new java.awt.Color(255, 255, 255));
        reviewCartLabel2.setText("   Review Your Cart");
        reviewCartLabel2.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        reviewCartLabel2.setOpaque(true);

        cartScrollPanel2.setBackground(new java.awt.Color(255, 0, 51));
        cartScrollPanel2.addMouseWheelListener(this::cartScrollPanel2MouseWheelMoved);

        checkoutBackButton.setBackground(new java.awt.Color(185, 28, 28));
        checkoutBackButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkoutBackButton.setForeground(new java.awt.Color(255, 255, 255));
        checkoutBackButton.setText("Go Back");
        checkoutBackButton.addActionListener(this::checkoutBackButtonActionPerformed);

        javax.swing.GroupLayout cartPanelLayout = new javax.swing.GroupLayout(cartPanel);
        cartPanel.setLayout(cartPanelLayout);
        cartPanelLayout.setHorizontalGroup(
            cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cartPanelLayout.createSequentialGroup()
                .addGap(294, 294, 294)
                .addGroup(cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(cartPanelLayout.createSequentialGroup()
                            .addComponent(checkoutBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(checkoutButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(cartScrollPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 562, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(cartPanelLayout.createSequentialGroup()
                        .addComponent(reviewCartLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(388, 388, 388)))
                .addGap(1140, 1140, 1140))
        );
        cartPanelLayout.setVerticalGroup(
            cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cartPanelLayout.createSequentialGroup()
                .addGap(119, 119, 119)
                .addComponent(reviewCartLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cartScrollPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(checkoutButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(checkoutBackButton, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(1070, Short.MAX_VALUE))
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

        confirmButton1.setBackground(new java.awt.Color(185, 28, 28));
        confirmButton1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        confirmButton1.setForeground(new java.awt.Color(255, 255, 255));
        confirmButton1.setText("Go Back");
        confirmButton1.addActionListener(this::confirmButton1ActionPerformed);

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
                            .addComponent(emailTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 1612, Short.MAX_VALUE)))
                    .addGroup(checkoutPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(confirmButton1)
                        .addGap(26, 26, 26)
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
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1183, Short.MAX_VALUE)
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
                .addGroup(checkoutPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(confirmButton)
                    .addComponent(confirmButton1))
                .addGap(12, 12, 12))
        );

        getContentPane().add(checkoutPanel, "card13");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void basicBackButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_basicBackButtonActionPerformed
        // TODO add your handling code here:
        showCard("card7");
    }//GEN-LAST:event_basicBackButtonActionPerformed

    private void intermediateBackButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_intermediateBackButtonActionPerformed
        // TODO add your handling code here:
        showCard("card7");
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

    private void InstructorSelectBackButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_InstructorSelectBackButtonActionPerformed
        // TODO add your handling code here:
        // Forget the half-finished pick so a re-login doesn't jump back here.
        selectedClass = "";
        selectedInstructor = "";
        try {
            saveDraft();
        } catch (Exception ex) {
            showError(ex);
        }

        // Back to Beginner / Intermediate / Advanced class selection.
        showCard(difficulty.isBlank() ? "card7" : levelCard(difficulty));


    }//GEN-LAST:event_InstructorSelectBackButtonActionPerformed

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
       showCard("card7");

    }//GEN-LAST:event_advancedBackButtonActionPerformed

    private void advancedButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_advancedButtonActionPerformed
        // TODO add your handling code here:
        java.awt.CardLayout layout =
        (java.awt.CardLayout) getContentPane().getLayout();

    layout.show(getContentPane(), "card6");
    }//GEN-LAST:event_advancedButtonActionPerformed

    private void backToClassOverviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backToClassOverviewActionPerformed
        // TODO add your handling code here:
        java.awt.CardLayout layout =
        (java.awt.CardLayout) getContentPane().getLayout();

    layout.show(getContentPane(), "card3");
    }//GEN-LAST:event_backToClassOverviewActionPerformed

    private void backToClassOverview2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backToClassOverview2ActionPerformed
        // TODO add your handling code here:
    java.awt.CardLayout layout =
        (java.awt.CardLayout) getContentPane().getLayout();

    layout.show(getContentPane(), "card3");
    }//GEN-LAST:event_backToClassOverview2ActionPerformed

    private void boxClasses1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boxClasses1ActionPerformed
        // TODO add your handling code here:
    loadClassStudents(advancedStudentTable, "Advanced", boxClasses1);
    }//GEN-LAST:event_boxClasses1ActionPerformed

    private void guitarTypeComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guitarTypeComboBoxActionPerformed
        // TODO add your handling code here:
        loadClassStudents(studentTable, "Beginner", guitarTypeComboBox);
    }//GEN-LAST:event_guitarTypeComboBoxActionPerformed

    private void checkoutBackButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkoutBackButtonActionPerformed
    showCard(difficulty.isBlank() ? "card7" : levelCard(difficulty));        // TODO add your handling code here:
    }//GEN-LAST:event_checkoutBackButtonActionPerformed

    private void levelSelectLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_levelSelectLogoutActionPerformed
        // TODO add your handling code here:
    registrationId = "";
    loggedInStaff = "";
    newLoginView.clearCredentials();
    showCard("card2");
    }//GEN-LAST:event_levelSelectLogoutActionPerformed

    private void cartScrollPanel2MouseWheelMoved(java.awt.event.MouseWheelEvent evt) {//GEN-FIRST:event_cartScrollPanel2MouseWheelMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_cartScrollPanel2MouseWheelMoved

    private void btnSelect1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelect1ActionPerformed
        // TODO add your handling code here:
        confirmCourseInstructor();
    }//GEN-LAST:event_btnSelect1ActionPerformed

    private void confirmButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmButton1ActionPerformed
        // TODO add your handling code here:
        showCard("card12");
    }//GEN-LAST:event_confirmButton1ActionPerformed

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
    private javax.swing.JButton InstructorSelectBackButton;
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
    private javax.swing.JLabel advancedtheoryDescription;
    private javax.swing.JLabel advancedtheoryPrice;
    private javax.swing.JButton backToClassOverview;
    private javax.swing.JButton backToClassOverview1;
    private javax.swing.JButton backToClassOverview2;
    private javax.swing.JLabel barreChordsLabel;
    private javax.swing.JPanel barreChordsPanel;
    private javax.swing.JLabel barrechordsDescription;
    private javax.swing.JLabel barrechordsPrice;
    private javax.swing.JButton basicBackButton;
    private javax.swing.JLabel basicTheoryDescription;
    private javax.swing.JLabel basicTheoryLabel;
    private javax.swing.JPanel basicTheoryPanel;
    private javax.swing.JLabel basicTheoryPrice;
    private javax.swing.JButton beginnerButton;
    private javax.swing.JPanel beginnerClassContainer;
    private javax.swing.JPanel beginnerClassSelection;
    private javax.swing.JLabel beginnerDescription;
    private javax.swing.JLabel beginnerIcon;
    private javax.swing.JLabel beginnerLevelIcon;
    private javax.swing.JPanel beginnerStudentList;
    private javax.swing.JScrollPane beginnerStudentListScrollPane;
    private javax.swing.JLabel begnnerStudentListLabel;
    private javax.swing.JLabel billingAddressLabel;
    private javax.swing.JTextField billingAddressTextField;
    private javax.swing.JComboBox<String> boxClasses;
    private javax.swing.JComboBox<String> boxClasses1;
    private javax.swing.JButton btnSelect1;
    private javax.swing.JLabel cardLabel;
    private javax.swing.JTextField cardTextField;
    private javax.swing.JPanel cartPanel;
    private javax.swing.JScrollPane cartScrollPanel2;
    private javax.swing.JButton checkoutBackButton;
    private javax.swing.JButton checkoutButton2;
    private javax.swing.JPanel checkoutPanel;
    private javax.swing.JLabel classOverviewLabel;
    private javax.swing.JComboBox<String> cmbInstructor;
    private javax.swing.JLabel commonChordsDescription;
    private javax.swing.JLabel commonChordsLabel;
    private javax.swing.JPanel commonChordsPanel;
    private javax.swing.JLabel commonChordsPrice;
    private javax.swing.JScrollPane companyNameScroll;
    private javax.swing.JLabel composition;
    private javax.swing.JLabel compositionDescription;
    private javax.swing.JPanel compositionPanel;
    private javax.swing.JLabel compositionPrice;
    private javax.swing.JButton confirmButton;
    private javax.swing.JButton confirmButton1;
    private javax.swing.JLabel cvvLabel;
    private javax.swing.JTextField cvvTextField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailTextField;
    private javax.swing.JLabel expertDescription;
    private javax.swing.JLabel expertIcon;
    private javax.swing.JLabel expertLevelIcon;
    private javax.swing.JLabel fNameLabel;
    private javax.swing.JTextField fNameTextField;
    private javax.swing.JLabel fingerstyle;
    private javax.swing.JLabel fingerstyleDescription;
    private javax.swing.JLabel fingerstylePrice;
    private javax.swing.JPanel fingerstyleTechniques;
    private javax.swing.JLabel guitarBasicsDescription;
    private javax.swing.JLabel guitarBasicsLabel;
    private javax.swing.JPanel guitarBasicsPanel;
    private javax.swing.JLabel guitarBasicsPrice;
    private javax.swing.JComboBox<String> guitarTypeComboBox;
    private javax.swing.JLabel guitarTypeLabel;
    private javax.swing.JLabel instructorLabel;
    private javax.swing.JPanel instructorSelection;
    private javax.swing.JButton intermediateBackButton;
    private javax.swing.JButton intermediateButton;
    private javax.swing.JLabel intermediateClassLabel;
    private javax.swing.JPanel intermediateClassSelection;
    private javax.swing.JLabel intermediateCoursePanel;
    private javax.swing.JLabel intermediateDescription;
    private javax.swing.JLabel intermediateIcon;
    private javax.swing.JLabel intermediateLevelIcon;
    private javax.swing.JPanel intermediateStudentList;
    private javax.swing.JLabel intermediateStudentListLabel;
    private javax.swing.JScrollPane intermediateStudentListScroll;
    private javax.swing.JTable intermediateStudentTable;
    private javax.swing.JLabel intermediateTheoryDescription;
    private javax.swing.JLabel intermediateTheoryDescriptionPrice;
    private javax.swing.JLabel intermediateTheoryLabel;
    private javax.swing.JPanel intermediateTheoryPanel;
    private javax.swing.JLabel introCoursePanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea3;
    private javax.swing.JTextArea jTextArea5;
    private javax.swing.JToggleButton jToggleButton2;
    private javax.swing.JToggleButton jToggleButton3;
    private javax.swing.JLabel lNameLabel;
    private javax.swing.JTextField lNameTextField;
    private javax.swing.JLabel lblResult;
    private javax.swing.JButton levelSelectLogout;
    private javax.swing.JPanel loginBackgroundPanel;
    private javax.swing.JPanel loginBackgroundPanel1;
    private javax.swing.JButton loginButton;
    private javax.swing.JPanel loginPanel;
    private javax.swing.JButton logoutButton;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JScrollPane passwordScroll;
    private javax.swing.JLabel reviewCartLabel2;
    private javax.swing.JLabel scalesDescription;
    private javax.swing.JLabel scalesLabel;
    private javax.swing.JPanel scalesPanel;
    private javax.swing.JLabel scalesPrices;
    private javax.swing.JLabel selectClassToViewLabel;
    private javax.swing.JPanel staffClassOverview;
    private javax.swing.JPanel studentLevelSelect;
    private javax.swing.JTable studentTable;
    private javax.swing.JPasswordField userField;
    private javax.swing.JScrollPane userScroll;
    private javax.swing.JLabel years;
    private javax.swing.JLabel years1;
    private javax.swing.JLabel years2;
    private javax.swing.JLabel zipCodeLabel;
    private javax.swing.JTextField zipCodeTextField;
    // End of variables declaration//GEN-END:variables
}

