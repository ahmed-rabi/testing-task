package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ADDINGTest {

    @Test
    void addPositiveNumbers(){
        ADDING adding = new ADDING();
        int ans = 10;
        assertEquals(ans, adding.add(5, 5), "this equal " + ans);
    }
    @Test
    void addNigativeNumbers(){
        ADDING adding = new ADDING();
        int ans = -10;
        assertEquals(ans, adding.add(-5, -5), "this equal " + ans);
    }
    @Test
    void addPositiveNumbersnotequal(){
        ADDING adding = new ADDING();
        int ans = 10;
        assertNotEquals(ans, adding.add(5, 8), "this don't equal " + ans);
    }
    @Test
    void addPositiveandNigativeNumbers(){
        ADDING adding = new ADDING();
        int ans = 10;
        assertTrue(ans == adding.add(-5, 15), "this equal " + ans);
    }

    @BeforeAll
    static void setUp(){
        System.out.println("start testing");
    }
}