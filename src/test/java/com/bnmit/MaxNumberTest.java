

package com.bnmit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MaxNumberTest {

    @Test
    void testMaxCase1() {
        MaxNumber obj = new MaxNumber();
        assertEquals(10, obj.findMax(10, 5, 3));
    }

    @Test
    void testMaxCase2() {
        MaxNumber obj = new MaxNumber();
        assertEquals(20, obj.findMax(5, 20, 10));
    }

    @Test
    void testMaxCase3() {
        MaxNumber obj = new MaxNumber();
        assertEquals(30, obj.findMax(10, 20, 30));
    }
}