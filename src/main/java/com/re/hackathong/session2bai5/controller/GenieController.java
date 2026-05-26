package com.re.hackathong.session2bai5.controller;

import com.re.hackathong.session2bai5.service.GenieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/wish")
public class GenieController {

    @Autowired
    private GenieService genieService;

    @GetMapping("/lucky")
    public ResponseEntity<?> luckyWish() {

        return ResponseEntity.ok(genieService.luckyWish());
    }

    @PostMapping("/treasure")
    public ResponseEntity<?> treasure(
            @RequestBody Map<String, String> body
    ) {

        String item = body.get("item");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(genieService.createTreasure(item));
    }

    @GetMapping("/history")
    public ResponseEntity<?> history() {

        return ResponseEntity.ok(genieService.getHistory());
    }
}