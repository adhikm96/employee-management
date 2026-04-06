package com.employee.management.controller;

import com.employee.management.service.KafkaProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class KafkaController {


    private final KafkaProducer producer;


    @GetMapping("/send")
    public void send(@RequestParam String msg) {
        producer.sendMessage(msg);
    }
}
