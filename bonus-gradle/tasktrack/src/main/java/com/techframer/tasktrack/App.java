package com.techframer.tasktrack;

import com.google.gson.Gson;
import java.util.List;

/**
 * Prints two tasks as JSON text.
 */
public class App {
    public static void main(String[] args) {
        List<String> tasks = List.of("Buy bread", "Learn Maven");
        Gson gson = new Gson();
        System.out.println(gson.toJson(tasks));
    }
}
