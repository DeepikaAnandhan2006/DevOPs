package com.devops.devops;

import com.devops.devops.service.SumService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SumServiceTest {

    SumService service = new SumService();

    @Test
    void testSum() {
        int result = service.add(10, 20);
        assertEquals(30, result);
    }
}
