package com.library;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AppTest {
 @Test
 void testNoFine() {
 User u = new User("Test", 1, 2, 5);
 assertEquals(0, u.calculateFine());
 }
 @Test
 void testWithFine() {
 User u = new User("Test", 1, 2, 10);
 assertEquals(30, u.calculateFine());
 }
}
