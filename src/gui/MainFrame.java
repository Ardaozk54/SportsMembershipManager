package gui;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;

import model.Coach;
import model.Membership;
import model.FootballMembership;
import model.BasketballMembership;
import model.TennisMembership;
import model.EliteFootballMembership;
import system.SportsManagementSystem;

public class MainFrame extends JFrame {

    private JPanel contentPane;
    private JTextField tfMemberId;
    private JTextField tfMemberName;
    private JTextField tfCoachName;
    private JTextField tfTeamName;
    
    private JRadioButton rbFootball;
    private JRadioButton rbBasketball;
    private JRadioButton rbTennis;
    private JRadioButton rbEliteFootball;
    
    private JPanel pnlFootball;
    private JPanel pnlTennis;
    private JPanel pnlEliteFootball;
    
    private JCheckBox chkCourtRes;
    private JCheckBox chkCleats;
    private JTextField tfEliteTeamName;
    
    private JComboBox<String> cbCoachSpecialization;
    private JComboBox<String> cbDuration; // YENİ
    private JLabel lblStatus;
    
    private DisplayFrame displayFrame;
    private final ButtonGroup buttonGroup = new ButtonGroup();

    private void clear() {
        tfMemberId.setText("");
        tfMemberName.setText("");
        tfCoachName.setText("");
        tfTeamName.setText("");
        tfEliteTeamName.setText("");
        chkCourtRes.setSelected(false);
        chkCleats.setSelected(false);
        cbCoachSpecialization.setSelectedIndex(0);
        cbDuration.setSelectedIndex(0); // YENİ
        rbFootball.setSelected(true);
        pnlFootball.setVisible(true);
        pnlTennis.setVisible(false);
        pnlEliteFootball.setVisible(false);
        lblStatus.setText("");
    }

    private String getSelectedSportType() {
        if (rbFootball.isSelected()) return "Football";
        if (rbBasketball.isSelected()) return "Basketball";
        if (rbTennis.isSelected()) return "Tennis";
        if (rbEliteFootball.isSelected()) return "EliteFootball";
        return "";
    }

    public MainFrame() {
        displayFrame = new DisplayFrame(this);
        
        setTitle("Sports Membership Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 420, 560); // Boyut biraz arttırıldı
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblMemberId = new JLabel("Member ID:");
        lblMemberId.setBounds(30, 20, 80, 20);
        contentPane.add(lblMemberId);

        tfMemberId = new JTextField();
        tfMemberId.setBounds(130, 20, 150, 25);
        tfMemberId.setColumns(10);
        contentPane.add(tfMemberId);
        
        tfMemberId.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
            @Override
            public void keyPressed(KeyEvent e) {}
            @Override
            public void keyReleased(KeyEvent e) {}
        });

        JLabel lblMemberName = new JLabel("Member Name:");
        lblMemberName.setBounds(30, 55, 100, 20);
        contentPane.add(lblMemberName);

        tfMemberName = new JTextField();
        tfMemberName.setBounds(130, 55, 150, 25);
        tfMemberName.setColumns(10);
        contentPane.add(tfMemberName);

        JLabel lblCoachName = new JLabel("Coach Name:");
        lblCoachName.setBounds(30, 90, 100, 20);
        contentPane.add(lblCoachName);

        tfCoachName = new JTextField();
        tfCoachName.setBounds(130, 90, 150, 25);
        tfCoachName.setColumns(10);
        contentPane.add(tfCoachName);

        JLabel lblSpecialization = new JLabel("Specialization:");
        lblSpecialization.setBounds(30, 125, 100, 20);
        contentPane.add(lblSpecialization);

        cbCoachSpecialization = new JComboBox<String>();
        cbCoachSpecialization.setModel(new DefaultComboBoxModel<String>(
            new String[] {"Football", "Basketball", "Tennis"}));
        cbCoachSpecialization.setBounds(130, 125, 150, 25);
        contentPane.add(cbCoachSpecialization);

        // YENİ: Duration (Süre) Seçimi
        JLabel lblDuration = new JLabel("Duration:");
        lblDuration.setBounds(30, 160, 100, 20);
        contentPane.add(lblDuration);

        cbDuration = new JComboBox<String>();
        cbDuration.setModel(new DefaultComboBoxModel<String>(
            new String[] {"1 Month", "6 Months (%10 Disc.)", "12 Months (%20 Disc.)"}));
        cbDuration.setBounds(130, 160, 180, 25);
        contentPane.add(cbDuration);


        JLabel lblMembershipType = new JLabel("Membership Type:");
        lblMembershipType.setBounds(30, 200, 120, 20);
        contentPane.add(lblMembershipType);

        rbFootball = new JRadioButton("Football");
        buttonGroup.add(rbFootball);
        rbFootball.setSelected(true);
        rbFootball.setBounds(30, 225, 90, 23);
        rbFootball.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pnlFootball.setVisible(true);
                pnlTennis.setVisible(false);
                pnlEliteFootball.setVisible(false);
            }
        });
        contentPane.add(rbFootball);

        rbBasketball = new JRadioButton("Basketball");
        buttonGroup.add(rbBasketball);
        rbBasketball.setBounds(120, 225, 100, 23);
        rbBasketball.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pnlFootball.setVisible(false);
                pnlTennis.setVisible(false);
                pnlEliteFootball.setVisible(false);
            }
        });
        contentPane.add(rbBasketball);

        rbTennis = new JRadioButton("Tennis");
        buttonGroup.add(rbTennis);
        rbTennis.setBounds(220, 225, 80, 23);
        rbTennis.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pnlFootball.setVisible(false);
                pnlTennis.setVisible(true);
                pnlEliteFootball.setVisible(false);
            }
        });
        contentPane.add(rbTennis);

        rbEliteFootball = new JRadioButton("Elite Football");
        buttonGroup.add(rbEliteFootball);
        rbEliteFootball.setBounds(300, 225, 110, 23);
        rbEliteFootball.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pnlFootball.setVisible(false);
                pnlTennis.setVisible(false);
                pnlEliteFootball.setVisible(true);
            }
        });
        contentPane.add(rbEliteFootball);

        // Panellerin yerleri biraz aşağı kaydırıldı
        int panelY = 255;

        pnlFootball = new JPanel();
        pnlFootball.setBorder(new TitledBorder(null, "Football Options", 
            TitledBorder.LEADING, TitledBorder.TOP, null, null));
        pnlFootball.setBounds(30, panelY, 350, 70);
        pnlFootball.setLayout(null);
        contentPane.add(pnlFootball);

        JLabel lblTeamName = new JLabel("Team Name:");
        lblTeamName.setBounds(15, 30, 80, 20);
        pnlFootball.add(lblTeamName);

        tfTeamName = new JTextField();
        tfTeamName.setBounds(100, 28, 200, 25);
        tfTeamName.setColumns(10);
        pnlFootball.add(tfTeamName);

        pnlTennis = new JPanel();
        pnlTennis.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, 
            new Color(255, 255, 255), new Color(160, 160, 160)), "Tennis Options", 
            TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
        pnlTennis.setBounds(30, panelY, 350, 70);
        pnlTennis.setLayout(null);
        pnlTennis.setVisible(false);
        contentPane.add(pnlTennis);

        chkCourtRes = new JCheckBox("Include Court Reservation (+150 TL)");
        chkCourtRes.setBounds(15, 28, 250, 23);
        pnlTennis.add(chkCourtRes);

        pnlEliteFootball = new JPanel();
        pnlEliteFootball.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, 
            new Color(255, 255, 255), new Color(160, 160, 160)), "Elite Football Options", 
            TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
        pnlEliteFootball.setBounds(30, panelY, 350, 100);
        pnlEliteFootball.setLayout(null);
        pnlEliteFootball.setVisible(false);
        contentPane.add(pnlEliteFootball);

        JLabel lblEliteTeam = new JLabel("Team Name:");
        lblEliteTeam.setBounds(15, 30, 80, 20);
        pnlEliteFootball.add(lblEliteTeam);

        tfEliteTeamName = new JTextField();
        tfEliteTeamName.setBounds(100, 28, 200, 25);
        tfEliteTeamName.setColumns(10);
        pnlEliteFootball.add(tfEliteTeamName);

        chkCleats = new JCheckBox("Include Cleats (+200 TL)");
        chkCleats.setBounds(15, 60, 200, 23);
        pnlEliteFootball.add(chkCleats);

        JButton btnAdd = new JButton("Add Member");
        btnAdd.setBounds(30, 440, 120, 30);
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(tfMemberId.getText().trim());
                    String memberName = tfMemberName.getText().trim();
                    String coachName = tfCoachName.getText().trim();
                    String specialization = cbCoachSpecialization.getSelectedItem().toString();
                    String sportType = getSelectedSportType();

                    // YENİ: Süre belirleme
                    int duration = 1;
                    int selectedIndex = cbDuration.getSelectedIndex();
                    if (selectedIndex == 1) duration = 6;
                    else if (selectedIndex == 2) duration = 12;

                    if (memberName.equals("") || coachName.equals("")) {
                        lblStatus.setText("Please fill all required fields!");
                        return;
                    }

                    if (SportsManagementSystem.isIdExists(id)) {
                        lblStatus.setText("Member ID already exists!");
                        return;
                    }

                    if (!SportsManagementSystem.validateCoachSpecialization(sportType, specialization)) {
                        lblStatus.setText("Error: " + sportType + " requires a " + sportType + " coach!");
                        return;
                    }

                    Coach coach = new Coach(coachName, specialization);
                    Membership member = null;

                    if (rbFootball.isSelected()) {
                        String teamName = tfTeamName.getText().trim();
                        if (teamName.equals("")) {
                            lblStatus.setText("Please enter team name!");
                            return;
                        }
                        member = new FootballMembership(id, memberName, coach, duration, teamName);
                    } else if (rbBasketball.isSelected()) {
                        member = new BasketballMembership(id, memberName, coach, duration);
                    } else if (rbTennis.isSelected()) {
                        boolean courtRes = chkCourtRes.isSelected();
                        member = new TennisMembership(id, memberName, coach, duration, courtRes);
                    } else if (rbEliteFootball.isSelected()) {
                        String teamName = tfEliteTeamName.getText().trim();
                        if (teamName.equals("")) {
                            lblStatus.setText("Please enter team name!");
                            return;
                        }
                        boolean cleats = chkCleats.isSelected();
                        member = new EliteFootballMembership(id, memberName, coach, duration, teamName, cleats);
                    }

                    boolean added = SportsManagementSystem.addMember(member);
                    if (added) {
                        lblStatus.setText("Member added! Fee: " + member.calculateMonthlyFee() + " TL");
                        displayFrame.updateMemberComboBox();
                    } else {
                        lblStatus.setText("Failed to add member!");
                    }

                } catch (NumberFormatException ex) {
                    lblStatus.setText("Please enter a valid Member ID!");
                }
            }
        });
        contentPane.add(btnAdd);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(160, 440, 100, 30);
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clear();
            }
        });
        contentPane.add(btnClear);

        JButton btnDisplay = new JButton("Display Frame");
        btnDisplay.setBounds(270, 440, 120, 30);
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayFrame.setVisible(true);
                setVisible(false);
                clear();
            }
        });
        contentPane.add(btnDisplay);

        lblStatus = new JLabel("");
        lblStatus.setBounds(30, 480, 360, 20);
        lblStatus.setForeground(Color.RED);
        contentPane.add(lblStatus);
    }
}