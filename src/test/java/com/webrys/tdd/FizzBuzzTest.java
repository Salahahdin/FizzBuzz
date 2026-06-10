package com.webrys.tdd;


import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FizzBuzzTest {

    @DisplayName("Divisible By Three")
    @Test
    @Order(1)
    void testForDivisibleByThree(){
        String expected = "Fizz";

        assertEquals(expected, FizzBuzz.compute2(3), "Should return Fizz");
    }

    @DisplayName("Divisible By Five")
    @Test
    @Order(2)
    void testForDivisibleByFive(){
        String expected = "Buzz";

        assertEquals(expected, FizzBuzz.compute2(5), "Should return Buzz");
    }

    @DisplayName("Divisible By Three and Five")
    @Test
    @Order(3)
    void testForDivisibleByThreeAndFive(){
        String expected = "FizzBuzz";

        assertEquals(expected, FizzBuzz.compute2(15), "Should return FizzBuzz");
    }
    @DisplayName("Not Divisible By Three and Five")
    @Test
    @Order(1)
    void testForNotDivisibleByThreeAndFive(){
        String expected = "1";

        assertEquals(expected, FizzBuzz.compute2(1), "Should return 1");
    }
}
