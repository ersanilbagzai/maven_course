package com.techframer.labs.report;

import com.techframer.labs.text.TextUtils;

/** Needs text-utils 2.0 (the method title) */
public class TaskReport {

    public static String heading(String text) {
        return "== " + TextUtils.title(text) + " ==";
    }
}
