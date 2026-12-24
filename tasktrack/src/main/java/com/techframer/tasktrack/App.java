package com.techframer.tasktrack;

import com.google.gson.Gson;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        List<String> tasks = List.of("Buy bread", "Learn Maven");
        String json = new Gson().toJson(tasks);
        System.out.println(json);
    }
}
