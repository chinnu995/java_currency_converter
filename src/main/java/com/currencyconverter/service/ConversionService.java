package com.currencyconverter.service;

import com.currencyconverter.model.ConversionHistory;
import com.currencyconverter.model.User;
import com.currencyconverter.repository.ConversionHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ConversionService {

    @Autowired
    private ConversionHistoryRepository historyRepository;

    private static final Map<String, BigDecimal> EXCHANGE_RATES = new HashMap<>();

    static {
        // Base currency: INR
        // USD to INR: 1 USD = 89 INR, so 1 INR = 1/89 USD
        EXCHANGE_RATES.put("USD", new BigDecimal("1").divide(new BigDecimal("89"), 10, RoundingMode.HALF_UP));
        // EUR to INR: 1 EUR = 102 INR, so 1 INR = 1/102 EUR
        EXCHANGE_RATES.put("EUR", new BigDecimal("1").divide(new BigDecimal("102"), 10, RoundingMode.HALF_UP));
        EXCHANGE_RATES.put("INR", BigDecimal.ONE);
    }

    public BigDecimal convert(String from, String to, BigDecimal amount) {
        if (!EXCHANGE_RATES.containsKey(from)) {
            throw new IllegalArgumentException("Unsupported currency: " + from);
        }
        if (!EXCHANGE_RATES.containsKey(to)) {
            throw new IllegalArgumentException("Unsupported currency: " + to);
        }

        BigDecimal fromRate = EXCHANGE_RATES.get(from);
        BigDecimal toRate = EXCHANGE_RATES.get(to);

        // Algorithm:
        // 1. Convert 'from' currency to base currency (INR)
        // AmountInInr = Amount / FromRate
        // 2. Convert base currency to 'to' currency
        // Result = AmountInInr * ToRate

        BigDecimal amountInInr = amount.divide(fromRate, 10, RoundingMode.HALF_UP);
        BigDecimal result = amountInInr.multiply(toRate);

        return result.setScale(2, RoundingMode.HALF_UP);
    }

    public ConversionHistory performConversion(User user, String from, String to, BigDecimal amount) {
        BigDecimal result = convert(from, to, amount);

        ConversionHistory history = new ConversionHistory();
        history.setUser(user);
        history.setFromCurrency(from);
        history.setToCurrency(to);
        history.setAmount(amount);
        history.setResult(result);

        return historyRepository.save(history);
    }

    public List<ConversionHistory> getUserHistory(User user) {
        return historyRepository.findByUserOrderByTimestampDesc(user);
    }
}
