package model;

import java.util.ArrayList;
import java.util.List;

public class Workout {
    private final String name;
    private final List<Exercise> exercises;
    private final int rounds;
    private final int repetitions;

    public Workout(String name, int rounds, int repetitions) {
        this.name = name;
        this.exercises = new ArrayList<>();
        this.rounds = rounds;
        this.repetitions = repetitions;
    }

    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
    }

    public void removeExercise(Exercise exercise) {
        exercises.remove(exercise);
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public String getName() {
        return name;
    }

    public int getRounds() {
        return rounds;
    }

    public int getRepetitions() {
        return repetitions;
    }
}