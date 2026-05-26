import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentGradeTrackerGUI extends JFrame {

    JLabel nameLabel, marksLabel;
    JTextField nameField, marksField;
    JButton addButton, reportButton;
    JTextArea outputArea;

    ArrayList<String> names = new ArrayList<>();
    ArrayList<Integer> marks = new ArrayList<>();

    public StudentGradeTrackerGUI() {

        setTitle("Student Grade Tracker");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        nameLabel = new JLabel("Student Name:");
        nameField = new JTextField(15);

        marksLabel = new JLabel("Marks:");
        marksField = new JTextField(15);

        addButton = new JButton("Add Student");
        reportButton = new JButton("Show Report");

        outputArea = new JTextArea(15, 40);
        outputArea.setEditable(false);

        add(nameLabel);
        add(nameField);

        add(marksLabel);
        add(marksField);

        add(addButton);
        add(reportButton);

        add(new JScrollPane(outputArea));

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                int mark = Integer.parseInt(marksField.getText());

                names.add(name);
                marks.add(mark);

                outputArea.append("Added: " + name + " - " + mark + "\n");

                nameField.setText("");
                marksField.setText("");
            }
        });

        reportButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if(marks.size() == 0) {
                    outputArea.setText("No student data available.");
                    return;
                }

                int total = 0;
                int highest = marks.get(0);
                int lowest = marks.get(0);

                String report = "\n--- Student Report ---\n";

                for(int i = 0; i < names.size(); i++) {

                    report += names.get(i) + " : " + marks.get(i) + "\n";

                    total += marks.get(i);

                    if(marks.get(i) > highest) {
                        highest = marks.get(i);
                    }

                    if(marks.get(i) < lowest) {
                        lowest = marks.get(i);
                    }
                }

                double average = (double) total / marks.size();

                report += "\nAverage Marks: " + average;
                report += "\nHighest Marks: " + highest;
                report += "\nLowest Marks: " + lowest;

                outputArea.setText(report);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentGradeTrackerGUI();
    }
}