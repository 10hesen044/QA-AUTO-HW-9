package com.qatraning;

public class StringChecker {
    public boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public boolean startsWith(String str, String prefix) {
        if (str == null) return false;
        return str.startsWith(prefix);
    }
}
