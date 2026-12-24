import java.util.List;

public class App {
    public static void main(String[] args) {
        Task bread = new Task("Buy bread");
        Task maven = new Task("Learn Maven");
        bread.markDone();

        for (Task task : List.of(bread, maven)) {
            String box = task.isDone() ? "[x] " : "[ ] ";
            System.out.println(box + task.getTitle());
        }
    }
}
