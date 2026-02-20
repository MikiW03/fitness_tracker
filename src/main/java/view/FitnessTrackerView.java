package view;

import java.awt.FlowLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class FitnessTrackerView {
    public JFrame frame;
    private JTextField workoutNameField, exerciseNameField, weightField, durationField, goalDescriptionField;
    private JTextArea workoutListArea, sessionListArea, goalListArea;
    private JButton addWorkoutButton, addSessionButton, addGoalButton;

    public FitnessTrackerView() {
        frame = new JFrame("Fitness Tracker");
        workoutNameField = new JTextField(20);
        exerciseNameField = new JTextField(20);
        weightField = new JTextField(5);
        durationField = new JTextField(5);
        goalDescriptionField = new JTextField(20);
        
        addWorkoutButton = new JButton("Add Workout");
        addSessionButton = new JButton("Add Session");
        addGoalButton = new JButton("Add Goal");

        workoutListArea = new JTextArea(10, 30);
        sessionListArea = new JTextArea(10, 30);
        goalListArea = new JTextArea(10, 30);
        
        workoutListArea.setEditable(false);
        sessionListArea.setEditable(false);
        goalListArea.setEditable(false);

        frame.setLayout(new FlowLayout());
        frame.add(new JLabel("Workout Name:"));
        frame.add(workoutNameField);
        frame.add(addWorkoutButton);
        
        frame.add(new JLabel("Exercise Name:"));
        frame.add(exerciseNameField);
        
        frame.add(new JLabel("Weight:"));
        frame.add(weightField);
        
        frame.add(new JLabel("Duration:"));
        frame.add(durationField);
        frame.add(addSessionButton);
        
        frame.add(new JLabel("Goal Description:"));
        frame.add(goalDescriptionField);
        frame.add(addGoalButton);
        
        frame.add(new JScrollPane(workoutListArea));
        frame.add(new JScrollPane(sessionListArea));
        frame.add(new JScrollPane(goalListArea));
        
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public String getWorkoutName() {
        return workoutNameField.getText();
    }

    public String getExerciseName() {
        return exerciseNameField.getText();
    }

    public int getWeight() {
        return Integer.parseInt(weightField.getText());
    }

    public int getDuration() {
        return Integer.parseInt(durationField.getText());
    }

    public String getGoalDescription() {
        return goalDescriptionField.getText();
    }

    public void addWorkoutListener(ActionListener listenForAddButton) {
        addWorkoutButton.addActionListener(listenForAddButton);
    }

    public void addSessionListener(ActionListener listenForAddButton) {
        addSessionButton.addActionListener(listenForAddButton);
    }

    public void addGoalListener(ActionListener listenForAddButton) {
        addGoalButton.addActionListener(listenForAddButton);
    }

    public void updateWorkoutList(String workoutName) {
        workoutListArea.append(workoutName + "\n");
    }

    public void updateSessionList(String sessionInfo) {
        sessionListArea.append(sessionInfo + "\n");
    }

    public void updateGoalList(String goalInfo) {
        goalListArea.append(goalInfo + "\n");
    }
}
