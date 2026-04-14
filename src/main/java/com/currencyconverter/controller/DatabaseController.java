package com.currencyconverter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/db")
public class DatabaseController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Query to get all users
    @GetMapping("/users")
    public List<Map<String, Object>> getAllUsers() {
        return jdbcTemplate.queryForList("SELECT * FROM USERS");
    }

    // Query to get all conversion history
    @GetMapping("/conversions")
    public List<Map<String, Object>> getAllConversions() {
        return jdbcTemplate.queryForList("SELECT * FROM CONVERSION_HISTORY ORDER BY timestamp DESC");
    }

    // Query to get conversion history with user details
    @GetMapping("/conversions-with-users")
    public List<Map<String, Object>> getConversionsWithUsers() {
        String sql = "SELECT u.username, ch.amount, ch.from_currency, ch.to_currency, ch.result, ch.timestamp " +
                "FROM CONVERSION_HISTORY ch " +
                "JOIN USERS u ON ch.user_id = u.id " +
                "ORDER BY ch.timestamp DESC";
        return jdbcTemplate.queryForList(sql);
    }

    // Execute custom SQL query (read-only)
    @PostMapping("/query")
    public List<Map<String, Object>> executeQuery(@RequestBody Map<String, String> request) {
        String sql = request.get("sql");
        // Only allow SELECT queries for safety
        if (sql != null && sql.trim().toUpperCase().startsWith("SELECT")) {
            return jdbcTemplate.queryForList(sql);
        } else {
            throw new IllegalArgumentException("Only SELECT queries are allowed");
        }
    }
}
