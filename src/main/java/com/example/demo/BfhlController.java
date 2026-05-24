package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class BfhlController {

    @PostMapping("/bfhl")
    public Map<String, Object> processBfhl(@RequestBody BfhlRequest request) {
        List<String> numbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        
        for (String item : request.getData()) {
            if (isNumeric(item)) {
                numbers.add(item);
            } else {
                alphabets.add(item);
            }
        }
        
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("is_success", true);
        response.put("user_id", "priyanshu_sharma_10112005");
        response.put("email", "priyanshusharma231356@acropolis.in");
        response.put("roll_number", "0827CY231054");
        response.put("numbers", numbers);
        response.put("alphabets", alphabets);
        
        return response;
    }
    
    private boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
