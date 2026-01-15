package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JRadioButton;

import model.Membership;
import system.SportsManagementSystem;

public class DisplayFrame extends JFrame {

    private JPanel contentPane;
    private JComboBox<String> cbMembers;
    private JTextArea taDisplay;
    private JTextField tfSearch;
    
    private JRadioButton rbAll;
    private JRadioButton rbFootball;
    private JRadioButton rbBasketball;
    private JRadioButton rbTennis;
    private JRadioButton rbEliteFootball;
    
    private JLabel lblTotalRevenue;
    private JLabel lblTotalMembers;
    
    private MainFrame mainFrame;
    private final ButtonGroup buttonGroup = new ButtonGroup();

    public void updateMemberComboBox() {
        cbMembers.removeAllItems();
        for (Membership m : SportsManagementSystem.getMemberList()) {
            cbMembers.addItem(m.getMemberId() + " - " + m.getMemberName());
        }
        updateStats();
    }

    private void updateStats() {
        lblTotalMembers.setText("Total Members: " + SportsManagementSystem.getMemberCount());
        lblTotalRevenue.setText("Total Monthly Revenue: " + SportsManagementSystem.calculateTotalRevenue() + " TL");
    }

    public DisplayFrame(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setTitle("Display & Manage Members");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 580, 650);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel pnlFile = new JPanel();
        pnlFile.setBorder(new TitledBorder(null, "File Operations", 
            TitledBorder.LEADING, TitledBorder.TOP, null, null));
        pnlFile.setBounds(20, 15, 530, 60);
        pnlFile.setLayout(null);
        contentPane.add(pnlFile);

        JButton btnReadFile = new JButton("Read members.txt");
        btnReadFile.setBounds(15, 22, 150, 25);
        btnReadFile.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String result = SportsManagementSystem.readFromFile("members.txt");
                taDisplay.setText(result);
                updateMemberComboBox();
            }
        });
        pnlFile.add(btnReadFile);
        
        // YENİ: Save Button
        JButton btnSaveFile = new JButton("Save to File");
        btnSaveFile.setBounds(175, 22, 150, 25);
        btnSaveFile.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String result = SportsManagementSystem.saveToFile("members.txt");
                taDisplay.setText(result);
            }
        });
        pnlFile.add(btnSaveFile);

        JLabel lblFileInfo = new JLabel("Load/Save data");
        lblFileInfo.setBounds(340, 26, 150, 17);
        pnlFile.add(lblFileInfo);

        JPanel pnlDelete = new JPanel();
        pnlDelete.setBorder(new TitledBorder(null, "Delete Member", 
            TitledBorder.LEADING, TitledBorder.TOP, null, null));
        pnlDelete.setBounds(20, 85, 530, 70);
        pnlDelete.setLayout(null);
        contentPane.add(pnlDelete);

        cbMembers = new JComboBox<String>();
        cbMembers.setBounds(15, 30, 380, 25);
        pnlDelete.add(cbMembers);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(410, 29, 100, 25);
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (cbMembers.getSelectedItem() != null) {
                    String selected = cbMembers.getSelectedItem().toString();
                    int id = Integer.parseInt(selected.split(" - ")[0]);
                    
                    boolean deleted = SportsManagementSystem.deleteMember(id);
                    if (deleted) {
                        updateMemberComboBox();
                        taDisplay.setText("Member deleted successfully!");
                    } else {
                        taDisplay.setText("Failed to delete member!");
                    }
                }
            }
        });
        pnlDelete.add(btnDelete);

        JPanel pnlSearch = new JPanel();
        pnlSearch.setBorder(new TitledBorder(null, "Search Member", 
            TitledBorder.LEADING, TitledBorder.TOP, null, null));
        pnlSearch.setBounds(20, 165, 530, 70);
        pnlSearch.setLayout(null);
        contentPane.add(pnlSearch);

        tfSearch = new JTextField();
        tfSearch.setBounds(15, 30, 380, 25);
        tfSearch.setColumns(10);
        pnlSearch.add(tfSearch);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(410, 29, 100, 25);
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String keyword = tfSearch.getText().trim();
                if (!keyword.equals("")) {
                    String result = SportsManagementSystem.search(keyword);
                    taDisplay.setText(result);
                }
            }
        });
        pnlSearch.add(btnSearch);

        JPanel pnlDisplay = new JPanel();
        pnlDisplay.setBorder(new TitledBorder(null, "Display Members", 
            TitledBorder.LEADING, TitledBorder.TOP, null, null));
        pnlDisplay.setBounds(20, 245, 530, 300);
        pnlDisplay.setLayout(null);
        contentPane.add(pnlDisplay);

        rbAll = new JRadioButton("All");
        buttonGroup.add(rbAll);
        rbAll.setSelected(true);
        rbAll.setBounds(15, 25, 50, 23);
        pnlDisplay.add(rbAll);

        rbFootball = new JRadioButton("Football");
        buttonGroup.add(rbFootball);
        rbFootball.setBounds(70, 25, 85, 23);
        pnlDisplay.add(rbFootball);

        rbBasketball = new JRadioButton("Basketball");
        buttonGroup.add(rbBasketball);
        rbBasketball.setBounds(155, 25, 95, 23);
        pnlDisplay.add(rbBasketball);

        rbTennis = new JRadioButton("Tennis");
        buttonGroup.add(rbTennis);
        rbTennis.setBounds(250, 25, 75, 23);
        pnlDisplay.add(rbTennis);

        rbEliteFootball = new JRadioButton("Elite");
        buttonGroup.add(rbEliteFootball);
        rbEliteFootball.setBounds(325, 25, 60, 23);
        pnlDisplay.add(rbEliteFootball);

        JButton btnShow = new JButton("Show");
        btnShow.setBounds(395, 25, 90, 23);
        btnShow.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String output = "";
                if (rbAll.isSelected()) {
                    output = SportsManagementSystem.displayAllMembers();
                } else if (rbFootball.isSelected()) {
                    output = SportsManagementSystem.displayByType("Football");
                } else if (rbBasketball.isSelected()) {
                    output = SportsManagementSystem.displayByType("Basketball");
                } else if (rbTennis.isSelected()) {
                    output = SportsManagementSystem.displayByType("Tennis");
                } else if (rbEliteFootball.isSelected()) {
                    output = SportsManagementSystem.displayByType("EliteFootball");
                }
                taDisplay.setText(output);
                updateStats();
            }
        });
        pnlDisplay.add(btnShow);

        JButton btnSortById = new JButton("Sort by ID");
        btnSortById.setBounds(15, 55, 120, 23);
        btnSortById.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                SportsManagementSystem.sortById();
                taDisplay.setText("Sorted by ID!\n\n" + SportsManagementSystem.displayAllMembers());
                updateMemberComboBox();
            }
        });
        pnlDisplay.add(btnSortById);

        JButton btnSortByName = new JButton("Sort by Name");
        btnSortByName.setBounds(145, 55, 120, 23);
        btnSortByName.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                SportsManagementSystem.sortByName();
                taDisplay.setText("Sorted by Name!\n\n" + SportsManagementSystem.displayAllMembers());
                updateMemberComboBox();
            }
        });
        pnlDisplay.add(btnSortByName);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(15, 85, 500, 200);
        pnlDisplay.add(scrollPane);

        taDisplay = new JTextArea();
        taDisplay.setLineWrap(true);
        taDisplay.setEditable(false);
        scrollPane.setViewportView(taDisplay);
        
        taDisplay.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    taDisplay.setText("");
                    updateStats();
                }
            }
            @Override
            public void mousePressed(MouseEvent e) {}
            @Override
            public void mouseReleased(MouseEvent e) {}
            @Override
            public void mouseEntered(MouseEvent e) {}
            @Override
            public void mouseExited(MouseEvent e) {}
        });

        lblTotalMembers = new JLabel("Total Members: 0");
        lblTotalMembers.setBounds(20, 555, 200, 20);
        contentPane.add(lblTotalMembers);

        lblTotalRevenue = new JLabel("Total Monthly Revenue: 0 TL");
        lblTotalRevenue.setBounds(280, 555, 250, 20);
        contentPane.add(lblTotalRevenue);

        JButton btnBack = new JButton("Back to Main");
        btnBack.setBounds(220, 580, 130, 25);
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mainFrame.setVisible(true);
                taDisplay.setText("");
                tfSearch.setText("");
                rbAll.setSelected(true);
                setVisible(false);
            }
        });
        contentPane.add(btnBack);
    }
}