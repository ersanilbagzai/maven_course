package com.techframer.labs.text;

/** text-utils 2.0: the method title is new in this version */
public class TextUtils {

    public static String upper(String text) {
        return text.toUpperCase();
    }

    public static String title(String text) {
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }
}
