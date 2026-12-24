package com.techframer.labs;

import com.techframer.labs.export.TaskExport;
import com.techframer.labs.report.TaskReport;

/**
 * Prints one task with the two small libraries of Section 10.
 */
public class App {

    public static String print() {
        String heading = TaskReport.heading("my tasks");
        String line = TaskExport.line(1, "buy bread");
        return heading + "\n" + line;
    }

    public static void main(String[] args) {
        System.out.println(print());
    }
}
