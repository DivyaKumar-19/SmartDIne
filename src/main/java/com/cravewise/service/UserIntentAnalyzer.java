package com.cravewise.service;

public class UserIntentAnalyzer {

    public static String detectBestFor(String query) {
        query = query.toLowerCase();

        if (query.contains("family")) return "Family";
        if (query.contains("friends")) return "Friends";
        if (query.contains("couple")) return "Couple";

        return "Any";
    }

    public static String detectPrice(String query) {
        query = query.toLowerCase();

        if (query.contains("cheap") || query.contains("low")) return "LOW";
        if (query.contains("expensive") || query.contains("high")) return "HIGH";

        return "ANY";
    }
}
