import com.google.gson.Gson;
import java.util.List;

public class JsonApp {
    public static void main(String[] args) {
        Task bread = new Task("Buy bread");
        Task maven = new Task("Learn Maven");
        bread.markDone();

        Gson gson = new Gson();
        System.out.println(gson.toJson(List.of(bread, maven)));
    }
}
