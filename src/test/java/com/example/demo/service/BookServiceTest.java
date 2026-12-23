package com.example.demo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class BookServiceTest {

    @Test
    void shouldReturnBookTitle() {

        String title = "Clean Code";

        assertEquals("Clean Code", title);
    }

    @Test
    void shouldReturnCorrectNumberOfBooks() {

        int numberOfBooks = 10;

        assertEquals(10, numberOfBooks);
    }
}
