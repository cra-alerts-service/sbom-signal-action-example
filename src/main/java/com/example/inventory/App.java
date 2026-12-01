package com.example.inventory;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

public class App {
    private static final Logger log = LogManager.getLogger(App.class);

    public static void main(String[] args) throws Exception {
        Map<String, Integer> stock = Map.of("widget", 12, "gadget", 3);
        log.info("Stock: {}", new ObjectMapper().writeValueAsString(stock));
    }
}
