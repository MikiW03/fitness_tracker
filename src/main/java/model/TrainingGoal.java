package model;

import java.time.LocalDate;

public class TrainingGoal {
    private String exerciseName;
    private LocalDate deadline;
    private String goalDescription;

    public TrainingGoal(String exerciseName, LocalDate deadline, String goalDescription) {
        this.exerciseName = exerciseName;
        this.deadline = deadline;
        this.goalDescription = goalDescription;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public String getGoalDescription() {
        return goalDescription;
    }
}
