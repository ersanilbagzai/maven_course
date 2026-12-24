package com.techframer.labs.export;

import com.techframer.labs.text.TextUtils;

/** Needs text-utils 1.0 */
public class TaskExport {

    public static String line(int id, String task) {
        return id + "," + TextUtils.upper(task);
    }
}
