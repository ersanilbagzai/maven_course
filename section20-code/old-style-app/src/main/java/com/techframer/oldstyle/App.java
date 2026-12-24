package com.techframer.oldstyle;

import com.google.gson.Gson;
import java.util.List;

public class App {

    public static String tasksAsJson() {
        return new Gson().toJson(List.of("Buy bread", "Learn Maven"));
    }

    public static void main(String[] args) {
        System.out.println(tasksAsJson());
    }
}
