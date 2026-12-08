package com.wandalea.DMCompanion;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class dieRoller {
    private static final Random RANDOM = new Random();

    @GetMapping("/api/die-roller/{diceCount}/{dieType}")
    public Map<String, Object> roll(@PathVariable int diceCount, @PathVariable int dieType) {
        if (diceCount < 1 || dieType < 4 || dieType > 20) {
            Map<String, Object> err = new HashMap<>();
            err.put("error", "invalid dice count (" + diceCount + ") or die type (" + dieType + "); dice count must be at least 1 and die type must be at least 4 but no greater than 20");
            return err;
        }

        int total = 0;
        for (int i = 0; i < diceCount; i++) {
            int rollResult = RANDOM.nextInt(dieType) + 1;
            total += rollResult;
        }

        Map<String, Object> result = new HashMap<>();
        result.put("diceCount", diceCount);
        result.put("dieType", dieType);
        result.put("total", total);
        return result;
    }
}
