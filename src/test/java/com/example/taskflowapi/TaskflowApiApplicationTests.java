package com.example.taskflowapi;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TaskflowApiApplicationTests {

    @Test
    void contextLoads() {
    }
    @Test
    void calculTest() {
        org.junit.jupiter.api.Assertions.assertEquals(2, 1 + 1);
    }
}
