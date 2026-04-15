import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void testAddTask() {
        int id = App.addTask("Test Task");
        assertEquals("Test Task", App.getTask(id));
    }

    @Test
    void testUpdateTask() {
        int id = App.addTask("Old Task");
        App.updateTask(id, "New Task");
        assertEquals("New Task", App.getTask(id));
    }

    @Test
    void testDeleteTask() {
        int id = App.addTask("Delete Task");
        App.deleteTask(id);
        assertNull(App.getTask(id));
    }
}