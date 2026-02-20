package controller;

import model.Exercise;
import model.TrainingGoal;
import model.TrainingSession;
import model.Workout;
import view.FitnessTrackerView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FitnessTrackerController {
    private Workout workout;
    private FitnessTrackerView view;

    public FitnessTrackerController(FitnessTrackerView view) {
        this.view = view;
        this.view.addWorkoutListener(new AddWorkoutListener());
        this.view.addSessionListener(new AddSessionListener());
        this.view.addGoalListener(new AddGoalListener());
    }

    class AddWorkoutListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String workoutName = view.getWorkoutName();
            workout = new Workout(workoutName, 3, 10);
            view.updateWorkoutList(workoutName);
        }
    }

    class AddSessionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (workout != null) {
                int weight = view.getWeight();
                int duration = view.getDuration();
                TrainingSession session = new TrainingSession(workout, LocalDateTime.now(), weight, duration);
                view.updateSessionList("Session: " + workout.getName() + ", Weight: " + weight + ", Duration: " + duration + " min");
            } else {
                JOptionPane.showMessageDialog(view.frame, "Please create a workout first.");
            }
        }
    }

    class AddGoalListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String goalDescription = view.getGoalDescription();
            TrainingGoal goal = new TrainingGoal(workout.getName(), LocalDate.now().plusDays(7), goalDescription);
            view.updateGoalList("Goal: " + goalDescription + " for " + workout.getName());
        }
    }
}
