package com.irfan.mubasyir.demo.controller;

import com.irfan.mubasyir.demo.service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gemini")
public class GeminiController {
    @Autowired
    private GeminiService geminiService;

    /**
     * http://localhost:8080/api/gemini/tell%20me%20an%20interesting%20fact%20about%20google
     *
     * @param question
     * @return
     */
    @GetMapping("/{question}")
    public String prompt(@PathVariable String question) {
        return geminiService.getAnswer(question);
    }

    /**
     * http://localhost:8080/api/gemini/ask?question
     *
     * @param question
     * @return
     */
    @GetMapping("/ask")
    public String ask(@RequestParam(value="question", defaultValue = "Tell me a dad joke") String question) {
        return geminiService.getAnswer(question);
    }
}