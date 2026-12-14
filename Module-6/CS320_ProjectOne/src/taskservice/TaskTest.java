package taskservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TaskTest {

	@Test
	void testValidTask() {
        Task task = new Task("12345", "Test Task",
                "This is a test description.");

        assertEquals("12345", task.getTaskId());
        assertEquals("Test Task", task.getName());
        assertEquals("This is a test description.",
                task.getDescription());
    }

    @Test
    void testTaskIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "Test Task",
                    "Test Description");
        });
    }

    @Test
    void testTaskIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "Test Task", "Test Description");
        });
    }

    @Test
    void testTaskNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345", "This task name is too long",
                    "Test Description");
        });
    }

    @Test
    void testTaskNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345", null, "Test Description");
        });
    }

    @Test
    void testTaskDescriptionTooLong() {
        String description = "A".repeat(51);

        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345", "Test Task", description);
        });
    }

    @Test
    void testTaskDescriptionNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345", "Test Task", null);
        });
    }

    @Test
    void testUpdateTaskName() {
        Task task = new Task("12345", "Original Name",
                "Test Description");

        task.setName("Updated Name");

        assertEquals("Updated Name", task.getName());
    }

    @Test
    void testUpdateTaskDescription() {
        Task task = new Task("12345", "Test Task",
                "Original Description");

        task.setDescription("Updated Description");

        assertEquals("Updated Description",
                task.getDescription());
    }

    @Test
    void testMaximumFieldLengths() {
        Task task = new Task(
                "1234567890",
                "A".repeat(20),
                "B".repeat(50));

        assertEquals(10, task.getTaskId().length());
        assertEquals(20, task.getName().length());
        assertEquals(50, task.getDescription().length());
    }

    @Test
    void testInvalidNameUpdate() {
        Task task = new Task("12345", "Valid Name",
                "Valid Description");

        assertThrows(IllegalArgumentException.class,
                () -> task.setName(null));

        assertThrows(IllegalArgumentException.class,
                () -> task.setName("A".repeat(21)));
    }

    @Test
    void testInvalidDescriptionUpdate() {
        Task task = new Task("12345", "Valid Name",
                "Valid Description");

        assertThrows(IllegalArgumentException.class,
                () -> task.setDescription(null));

        assertThrows(IllegalArgumentException.class,
                () -> task.setDescription("B".repeat(51)));
    }
}