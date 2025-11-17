package com.example.str;

// intentionally messy method for RepoAI
public class StringUtils {

    public String repeatText(String text, int times) {
        if (times <= 0) return "";
        String result = "";
        for (int i = 0; i < times; i++) {
            result = result + text; // inefficient concatenation
        }
        return result;
    }
}
