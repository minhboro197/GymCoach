package org.example.Workout;

public enum DifficultyLevel {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced");

    private final String level;

    DifficultyLevel(String prettyName) {
        this.level = prettyName;
    }

    // OVERRIDE the default toString behavior
    @Override
    public String toString() {
        return this.level;
    }
}
