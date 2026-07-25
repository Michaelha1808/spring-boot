package com.michaelha;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/software-engineers")
public class SoftWareEngineerController {
    @GetMapping
    public List<SoftWareEngineer> getEngineers(){
        return List.of(
                new SoftWareEngineer(
                        1,
                        "Michael",
                        "TS, JAVA"
                ),new SoftWareEngineer(
                        2,
                        "HA",
                        "NODE, SPRING"
                )
        );
    }
}
