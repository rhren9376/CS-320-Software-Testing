package taskservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TaskServiceTest {

	@Test
	void testAddTask() {
        TaskService service = new TaskService();
        Task task = new Task("T001", "New Task",
                "Test description");

        service.addTask(task);

        assertEquals("New Task",
                service.getTask("T001").getName());
    }

    @Test
    void testAddDuplicateTask() {
        TaskService service = new TaskService();

        service.addTask(new Task("T001", "First Task",
                "First description"));

        assertThrows(IllegalArgumentException.class,
                () -> service.addTask(
                    new Task("T001", "Second Task",
                            "Second description")));
    }

    @Test
    void testAddNullTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class,
                () -> service.addTask(null));
    }

    @Test
    void testDeleteTask() {
        TaskService service = new TaskService();

        service.addTask(new Task("T001", "Test Task",
                "Test description"));

        service.deleteTask("T001");

        assertThrows(IllegalArgumentException.class,
                () -> service.getTask("T001"));
    }

    @Test
    void testDeleteNonexistentTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class,
                () -> service.deleteTask("T999"));
    }

    @Test
    void testUpdateTaskName() {
        TaskService service = new TaskService();

        service.addTask(new Task("T001", "Original Name",
                "Test description"));

        service.updateTaskName("T001", "Updated Name");

        assertEquals("Updated Name",
                service.getTask("T001").getName());
    }

    @Test
    void testUpdateTaskDescription() {
        TaskService service = new TaskService();

        service.addTask(new Task("T001", "Test Task",
                "Original description"));

        service.updateTaskDescription("T001",
                "Updated description");

        assertEquals("Updated description",
                service.getTask("T001").getDescription());
    }

    @Test
    void testUpdateNonexistentTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class,
                () -> service.updateTaskName(
                        "T999", "New Name"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateTaskDescription(
                        "T999", "New Description"));
    }

    @Test
    void testUpdateTaskWithInvalidName() {
        TaskService service = new TaskService();

        service.addTask(new Task("T001", "Valid Name",
                "Valid description"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateTaskName("T001", null));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateTaskName(
                        "T001", "A".repeat(21)));

        assertEquals("Valid Name",
                service.getTask("T001").getName());
    }

    @Test
    void testUpdateTaskWithInvalidDescription() {
        TaskService service = new TaskService();

        service.addTask(new Task("T001", "Valid Name",
                "Valid description"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateTaskDescription(
                        "T001", null));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateTaskDescription(
                        "T001", "B".repeat(51)));

        assertEquals("Valid description",
                service.getTask("T001").getDescription());
    }

    @Test
    void testTaskIdRemainsUnchanged() {
        TaskService service = new TaskService();

        service.addTask(new Task("T001", "Original Name",
                "Original description"));

        service.updateTaskName("T001", "Updated Name");
        service.updateTaskDescription("T001",
                "Updated description");

        assertEquals("T001",
                service.getTask("T001").getTaskId());
    }

    @Test
    void testMultipleTasks() {
        TaskService service = new TaskService();

        service.addTask(new Task("T001", "First Task",
                "First description"));

        service.addTask(new Task("T002", "Second Task",
                "Second description"));

        assertEquals("First Task",
                service.getTask("T001").getName());

        assertEquals("Second Task",
                service.getTask("T002").getName());
    }
}