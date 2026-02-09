/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package studentregistrationform;

/**
 *
 * @author mohamed
 */
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.*;
import java.time.*;
import java.util.Scanner;
import java.util.regex.Pattern;

public class StudentRegistrationForm extends JFrame {

    private JTextField tfFname, tfLname, tfEmail, tfEmail2;
    private JPasswordField pfPass, pfPass2;
    private JComboBox<String> cbYear, cbMonth, cbDay;
    private JTextArea outputArea;

    private JRadioButton rbMale, rbFemale;
    private JRadioButton rbCivil, rbCSE, rbElec, rbEC, rbMech;

    private ButtonGroup genderGroup, deptGroup;

    public StudentRegistrationForm() {

        setTitle("Student Registration System");
        setSize(1000, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color navy = new Color(0, 0, 120);
        Color bg = new Color(245, 245, 245);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(bg);
        root.setBorder(new CompoundBorder(
                new MatteBorder(35, 15, 10, 15, navy),
                new EmptyBorder(10, 10, 10, 10)
        ));

        JLabel title = new JLabel("NEW STUDENT REGISTRATION FORM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(navy);
        title.setBorder(new EmptyBorder(15, 0, 25, 0));
        root.add(title, BorderLayout.NORTH);

        // ================= LEFT PANEL =================
        JPanel left = new JPanel(new GridBagLayout());
        left.setBackground(bg);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 5, 6, 10);
        g.anchor = GridBagConstraints.WEST;

        int y = 0;

        tfFname = new JTextField(22);
        tfLname = new JTextField(22);
        tfEmail = new JTextField(22);
        tfEmail2 = new JTextField(22);
        pfPass = new JPasswordField(22);
        pfPass2 = new JPasswordField(22);

        addRow(left, g, y++, "Student First Name", tfFname);
        addRow(left, g, y++, "Student Last Name", tfLname);
        addRow(left, g, y++, "Email Address", tfEmail);
        addRow(left, g, y++, "Confirm Email Address", tfEmail2);
        addRow(left, g, y++, "Password", pfPass);
        addRow(left, g, y++, "Confirm Password", pfPass2);

        // DOB
        cbYear = new JComboBox<>();
        cbMonth = new JComboBox<>();
        cbDay = new JComboBox<>();

        cbYear.addItem("Select Year");
        for (int i = 2026; i >= 1960; i--) cbYear.addItem(String.valueOf(i));

        cbMonth.addItem("Select Month");
        for (int i = 1; i <= 12; i++) cbMonth.addItem(String.format("%02d", i));

        cbDay.addItem("Select Day");

        cbYear.addActionListener(e -> updateDays());
        cbMonth.addActionListener(e -> updateDays());

        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        dobPanel.setOpaque(false);
        dobPanel.add(cbYear);
        dobPanel.add(cbMonth);
        dobPanel.add(cbDay);

        addRow(left, g, y++, "Date of Birth", dobPanel);

        // Gender
        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        rbMale.setOpaque(false);
        rbFemale.setOpaque(false);

        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        genderPanel.setOpaque(false);
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);

        addRow(left, g, y++, "Gender", genderPanel);

        // Department
        rbCivil = new JRadioButton("Civil");
        rbCSE = new JRadioButton("Computer Science and Engineering");
        rbElec = new JRadioButton("Electrical");
        rbEC = new JRadioButton("Electronics and Communication");
        rbMech = new JRadioButton("Mechanical");

        deptGroup = new ButtonGroup();
        JPanel deptPanel = new JPanel(new GridLayout(5, 1, 0, 4));
        deptPanel.setOpaque(false);

        for (JRadioButton r : new JRadioButton[]{rbCivil, rbCSE, rbElec, rbEC, rbMech}) {
            r.setOpaque(false);
            deptGroup.add(r);
            deptPanel.add(r);
        }

        addRow(left, g, y++, "Department", deptPanel);

        JButton btnSubmit = new JButton("Submit");
        JButton btnCancel = new JButton("Cancel");

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnPanel.setOpaque(false);
        btnPanel.add(btnSubmit);
        btnPanel.add(btnCancel);

        g.gridx = 1;
        g.gridy = y++;
        left.add(btnPanel, g);

        // ================= RIGHT PANEL (FIXED) =================
        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(bg);
        GridBagConstraints rg = new GridBagConstraints();
        rg.insets = new Insets(6, 10, 6, 10);
        rg.anchor = GridBagConstraints.NORTHWEST;

        JLabel lblOut = new JLabel("Your Data is Below:");
        lblOut.setFont(new Font("Arial", Font.BOLD, 18));
        lblOut.setForeground(navy);

        rg.gridx = 0;
        rg.gridy = 7; // aligns with Gender
        right.add(lblOut, rg);

        outputArea = new JTextArea(14, 30);
        outputArea.setEditable(false);
        outputArea.setBorder(new LineBorder(Color.GRAY, 2));

        rg.gridy = 8;
        rg.fill = GridBagConstraints.BOTH;
        right.add(new JScrollPane(outputArea), rg);

        // ================= CENTER =================
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(bg);
        center.add(left, BorderLayout.CENTER);
        center.add(right, BorderLayout.EAST);

        root.add(center, BorderLayout.CENTER);
        setContentPane(root);

        btnSubmit.addActionListener(e -> submit());
        btnCancel.addActionListener(e -> reset());
    }

    // ---------- LOGIC (UNCHANGED & CORRECT) ----------

    private void updateDays() {
        cbDay.removeAllItems();
        cbDay.addItem("Select Day");

        if (cbYear.getSelectedIndex() > 0 && cbMonth.getSelectedIndex() > 0) {
            int year = Integer.parseInt(cbYear.getSelectedItem().toString());
            int month = Integer.parseInt(cbMonth.getSelectedItem().toString());
            int days = YearMonth.of(year, month).lengthOfMonth();
            for (int i = 1; i <= days; i++) cbDay.addItem(String.format("%02d", i));
        }
    }

    private void submit() {
        String fn = tfFname.getText().trim();
        String ln = tfLname.getText().trim();
        String email = tfEmail.getText().trim();
        String email2 = tfEmail2.getText().trim();
        String p1 = new String(pfPass.getPassword());
        String p2 = new String(pfPass2.getPassword());

        if (fn.isEmpty() || ln.isEmpty() || email.isEmpty() || email2.isEmpty()
                || p1.isEmpty() || p2.isEmpty()
                || cbDay.getSelectedIndex() == 0
                || genderGroup.getSelection() == null
                || deptGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "All fields are required.");
            return;
        }

        if (!Pattern.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$", email) || !email.equals(email2)) {
            JOptionPane.showMessageDialog(this, "Invalid or mismatched email.");
            return;
        }

        if (!p1.matches("(?=.*[A-Za-z])(?=.*\\d).{8,20}") || !p1.equals(p2)) {
            JOptionPane.showMessageDialog(this, "Password must be 8–20 characters and include letters & digits.");
            return;
        }

        LocalDate dob = LocalDate.of(
                Integer.parseInt(cbYear.getSelectedItem().toString()),
                Integer.parseInt(cbMonth.getSelectedItem().toString()),
                Integer.parseInt(cbDay.getSelectedItem().toString())
        );

        int age = Period.between(dob, LocalDate.now()).getYears();
        if (age < 16 || age > 60) {
            JOptionPane.showMessageDialog(this, "Age must be between 16 and 60.");
            return;
        }

        String record = buildRecord(fn, ln, email);
        outputArea.setText(record);
        save(record);

        JOptionPane.showMessageDialog(this, "Student Registered Successfully!");
    }

    private String buildRecord(String fn, String ln, String email) {
        int year = LocalDate.now().getYear();
        int count = 1;
        File f = new File("students.csv");

        if (f.exists()) {
            try (Scanner sc = new Scanner(f)) {
                while (sc.hasNextLine())
                    if (sc.nextLine().contains("ID: " + year)) count++;
            } catch (Exception ignored) {}
        }

        String id = year + "-" + String.format("%05d", count);
        String gender = rbMale.isSelected() ? "M" : "F";

        String dept =
                rbCivil.isSelected() ? "Civil" :
                rbCSE.isSelected() ? "CSE" :
                rbElec.isSelected() ? "Electrical" :
                rbEC.isSelected() ? "E&C" : "Mechanical";

        String dob = cbYear.getSelectedItem() + "-" +
                     cbMonth.getSelectedItem() + "-" +
                     cbDay.getSelectedItem();

        return "ID: " + id + " | " + fn + " " + ln + " | " + gender +
                " | " + dept + " | " + dob + " | " + email;
    }

    private void save(String r) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("students.csv", true))) {
            pw.println(r);
        } catch (IOException ignored) {}
    }

    private void reset() {
        tfFname.setText("");
        tfLname.setText("");
        tfEmail.setText("");
        tfEmail2.setText("");
        pfPass.setText("");
        pfPass2.setText("");
        cbYear.setSelectedIndex(0);
        cbMonth.setSelectedIndex(0);
        cbDay.setSelectedIndex(0);
        genderGroup.clearSelection();
        deptGroup.clearSelection();
        outputArea.setText("");
    }

    private void addRow(JPanel p, GridBagConstraints g, int y, String lbl, Component c) {
        g.gridx = 0;
        g.gridy = y;
        p.add(new JLabel(lbl), g);
        g.gridx = 1;
        p.add(c, g);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationForm().setVisible(true));
    }
}
