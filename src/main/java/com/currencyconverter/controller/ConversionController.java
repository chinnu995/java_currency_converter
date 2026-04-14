package com.currencyconverter.controller;

import com.currencyconverter.model.ConversionHistory;
import com.currencyconverter.model.User;
import com.currencyconverter.service.ConversionService;
import com.currencyconverter.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/convert")
public class ConversionController {

    @Autowired
    private ConversionService conversionService;

    @Autowired
    private UserService userService;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userService.findByUsername(username);
    }

    @PostMapping
    public ResponseEntity<?> convertCurrency(@RequestBody Map<String, Object> request) {
        try {
            String from = (String) request.get("from");
            String to = (String) request.get("to");
            BigDecimal amount = new BigDecimal(request.get("amount").toString());

            User user = getCurrentUser();
            ConversionHistory history = conversionService.performConversion(user, from, to, amount);

            return ResponseEntity.ok(history);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/history")
    public ResponseEntity<List<ConversionHistory>> getHistory() {
        return ResponseEntity.ok(conversionService.getUserHistory(getCurrentUser()));
    }
}
