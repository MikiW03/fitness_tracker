package model;

import java.time.LocalDateTime;

public class TrainingSession {
    private Workout workout;
    private LocalDateTime dateTime;
    private int weight;
    private int duration;

    public TrainingSession(Workout workout, LocalDateTime dateTime, int weight, int duration) {
        this.workout = workout;
        this.dateTime = dateTime;
        this.weight = weight;
        this.duration = duration;
    }

    public Workout getWorkout() {
        return workout;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public int getWeight() {
        return weight;
    }

    public int getDuration() {
        return duration;
    }
}
