
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class StudentGradeTrackerGUI extends JFrame implements ActionListener {

     JLabel label;
    JTextField marksField;
    JButton calculateButton;
    JTextArea resultArea;

    public StudentGradeTrackerGUI() {

        setTitle("Student Grade Tracker");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        label = new JLabel("Enter Marks (comma separated):");
        marksField = new JTextField(30);
        calculateButton = new JButton("Calculate");
        resultArea = new JTextArea(10, 35);

        calculateButton.addActionListener(this);

        add(label);
        add(marksField);
        add(calculateButton);
        add(new JScrollPane(resultArea));

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String input = marksField.getText();

        try {
            String[] marksArray = input.split(",");

            int sum = 0;
            int highest = Integer.MIN_VALUE;
            int lowest = Integer.MAX_VALUE;

            for (String mark : marksArray) {
                int value = Integer.parseInt(mark.trim());

                sum += value;

                if (value > highest)
                    highest = value;

                if (value < lowest)
                    lowest = value;
            }

            double average = (double) sum / marksArray.length;

            resultArea.setText("");
            resultArea.append("----- Student Report -----\n\n");
            resultArea.append("Total Students: " + marksArray.length + "\n");
            resultArea.append("Average Marks: " + average + "\n");
            resultArea.append("Highest Marks: " + highest + "\n");
            resultArea.append("Lowest Marks: " + lowest + "\n");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid marks separated by commas.");
        }
    }

    public static void main(String[] args) {
        new StudentGradeTrackerGUI();
    }
 
        
    }
    