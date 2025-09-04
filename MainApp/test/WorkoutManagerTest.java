/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author dylan
 */
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class WorkoutManagerTest {
    WorkoutManager manager;

    @BeforeEach
    public void setup() {
        manager = new WorkoutManager();
    }

    @Test
    public void testAddWorkout() {
        manager.addWorkout("W001", "Cardio", 30);
        assertEquals("W001", manager.getWorkoutById("W001").getWorkoutId());
    }

    @Test
    public void testSearchWorkoutNotFound() {
        assertNull(manager.getWorkoutById("XYZ"));
    }

    @Test
    public void testSortWorkoutsByDuration() {
        manager.addWorkout("W001", "Cardio", 45);
        manager.addWorkout("W002", "Strength", 30, 100);
        manager.sortWorkoutsByDuration();
        assertEquals("W002", manager.getWorkoutById("W002").getWorkoutId());
    }
}