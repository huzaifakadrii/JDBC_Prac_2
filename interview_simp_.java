//ROLL NO 69
// HUZAIFA KADRI

import javax.swing.*;
import java.sql.*;

public class interview_simp_ {

    static JTextField candidate = new JTextField();
    static JTextField jobTitle = new JTextField();
    static JTextField date = new JTextField("2026-12-28");
    static JTextField time = new JTextField("11:00:00");
    static JTextField venue = new JTextField();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Interview Schedule");
        frame.setLayout(null);

        JLabel candidateLabel = new JLabel("Candidate:");
        candidateLabel.setBounds(20, 20, 100, 30);
        candidate.setBounds(130, 20, 200, 30);
        frame.add(candidateLabel);
        frame.add(candidate);

        JLabel jobTitleLabel = new JLabel("Job Title:");
        jobTitleLabel.setBounds(20, 60, 100, 30);
        jobTitle.setBounds(130, 60, 200, 30);
        frame.add(jobTitleLabel);
        frame.add(jobTitle);

        JLabel dateLabel = new JLabel("Interview Date:");
        dateLabel.setBounds(20, 100, 100, 30);
        date.setBounds(130, 100, 200, 30);
        frame.add(dateLabel);
        frame.add(date);

        JLabel timeLabel = new JLabel("Interview Time:");
        timeLabel.setBounds(20, 140, 100, 30);
        time.setBounds(130, 140, 200, 30);
        frame.add(timeLabel);
        frame.add(time);

        JLabel venueLabel = new JLabel("Venue:");
        venueLabel.setBounds(20, 180, 100, 30);
        venue.setBounds(130, 180, 200, 30);
        frame.add(venueLabel);
        frame.add(venue);

        JButton schedule = new JButton("Schedule");
        JButton reset = new JButton("Reset");
        schedule.setBounds(60, 240, 120, 30);
        reset.setBounds(200, 240, 120, 30);
        frame.add(schedule);
        frame.add(reset);

        schedule.addActionListener(e -> save());

        reset.addActionListener(e -> {
            candidate.setText("");
            jobTitle.setText("");
            date.setText("");
            time.setText("");
            venue.setText("");
        });

        frame.setSize(400, 340);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    //ROLL NO 69
    // HUZAIFA KADRI

    static void save() {
        String url = "jdbc:mysql://127.0.0.1:3306/recruitment";

        try (Connection con = DriverManager.getConnection(url, "root", "root");
             Statement st = con.createStatement()) {

            String query = String.format(
                    "INSERT INTO interview VALUES('%s', '%s', '%s', '%s', '%s')",
                    value(candidate), value(jobTitle), value(date), value(time), value(venue));

            st.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Interview Scheduled");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    // reads a text field and handles the ' character
    static String value(JTextField field) {
        return field.getText().replace("'", "''");
    }
}

//ROLL NO 69
// HUZAIFA KADRI