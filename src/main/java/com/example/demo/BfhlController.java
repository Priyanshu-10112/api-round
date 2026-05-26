package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class BfhlController {

    @GetMapping("/bfhl")
    public Map<String, Object> getOperation() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("operation_code", 1);
        return response;
    }

    @PostMapping("/bfhl")
    public Map<String, Object> processBfhl(@RequestBody BfhlRequest request) {
        List<String> numbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        
        for (String item : request.getData()) {
            if (isNumeric(item)) {
                numbers.add(item);
            } else if (item.length() == 1 && Character.isLetter(item.charAt(0))) {
                alphabets.add(item);
            }
        }
        
        String highestLowercase = findHighestLowercase(request.getData());
        boolean isPrimeFound = checkPrime(numbers);
        
        boolean fileValid = false;
        String fileMimeType = "";
        String fileSizeKb = "";
        
        if (request.getFile_b64() != null && !request.getFile_b64().isEmpty()) {
            try {
                byte[] fileBytes = Base64.getDecoder().decode(request.getFile_b64());
                fileValid = true;
                fileMimeType = detectMimeType(fileBytes);
                fileSizeKb = String.format("%.2f", fileBytes.length / 1024.0);
            } catch (Exception e) {
                fileValid = false;
            }
        }
        
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("is_success", true);
        response.put("user_id", "priyanshu_sharma_10122005");
        response.put("email", "priyanshusharma231356@acropolis.in");
        response.put("roll_number", "0827CY231054");
        response.put("numbers", numbers);
        response.put("alphabets", alphabets);
        response.put("highest_lowercase_alphabet", highestLowercase.isEmpty() ? new ArrayList<>() : Arrays.asList(highestLowercase));
        response.put("is_prime_found", isPrimeFound);
        response.put("file_valid", fileValid);
        response.put("file_mime_type", fileMimeType);
        response.put("file_size_kb", fileSizeKb);
        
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
    
    private String findHighestLowercase(List<String> data) {
        char highest = 0;
        for (String item : data) {
            if (item.length() == 1) {
                char c = item.charAt(0);
                if (c >= 'a' && c <= 'z') {
                    if (c > highest) {
                        highest = c;
                    }
                }
            }
        }
        return highest == 0 ? "" : String.valueOf(highest);
    }
    
    private boolean checkPrime(List<String> numbers) {
        for (String numStr : numbers) {
            try {
                int num = Integer.parseInt(numStr);
                if (isPrime(num)) {
                    return true;
                }
            } catch (NumberFormatException e) {
                continue;
            }
        }
        return false;
    }
    
    private boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    private String detectMimeType(byte[] fileBytes) {
        if (fileBytes.length < 4) return "application/octet-stream";
        
        if (fileBytes[0] == (byte) 0x89 && fileBytes[1] == 0x50 && fileBytes[2] == 0x4E && fileBytes[3] == 0x47) {
            return "image/png";
        }
        if (fileBytes[0] == (byte) 0xFF && fileBytes[1] == (byte) 0xD8 && fileBytes[2] == (byte) 0xFF) {
            return "image/jpeg";
        }
        if (fileBytes[0] == 0x25 && fileBytes[1] == 0x50 && fileBytes[2] == 0x44 && fileBytes[3] == 0x46) {
            return "application/pdf";
        }
        
        return "application/octet-stream";
    }
}
