import java.util.*;

public class App {


    private static Map<Integer, String> tasks = new HashMap<>();
    private static int idCounter = 1;

    
    public static int addTask(String task) {
        tasks.put(idCounter, task);
        return idCounter++;
    }

    
    public static String getTask(int id) {
        return tasks.get(id);
    }

    
    public static boolean updateTask(int id, String newTask) {
        if (tasks.containsKey(id)) {
            tasks.put(id, newTask);
            return true;
        }
        return false;
    }

    
    public static boolean deleteTask(int id) {
        if (tasks.containsKey(id)) {
            tasks.remove(id);
            return true;
        }
        return false;
    }

    
    public static void displayTasks() {
        for (Map.Entry<Integer, String> entry : tasks.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void main(String[] args) {

        int id1 = addTask("Learn DevOps");
        int id2 = addTask("Write JUnit");

        displayTasks();

        updateTask(id1, "Learn CI/CD");
        deleteTask(id2);

        System.out.println("After update/delete:");
        displayTasks();
    }
}