package com.example.service;

public class QueryService {
    public static String unsafeQuery(String name) {
        return "SELECT * FROM users WHERE name = '" + name + "'";
    }

    public static String safeQuery() {
        return "SELECT * FROM users WHERE name = ?";
    }
}
