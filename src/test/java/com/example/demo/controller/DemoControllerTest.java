package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Skeleton template for a controller test using MockMvc.
 *
 * You can use annotations from JUnit 5 such as @ParameterizedTest, @ValueSauce,
 * @CsvSource and @MethodSource for your test data.
 *
 * Example usage of mockMvc for a GET request
 * mockMvc.perform(get("/path-to-your-endpoint").param("your-query-param", param-value))
 *                 .andExpect(status().whateverStatusCodeYouExpect())
 *                 .andExpect(content().string("string-you-expect-in-response")).
 *                 .andExpect(jsonPath("$.jsonField").value("json-value-you-expect"));
 */
@SpringBootTest
@AutoConfigureMockMvc
class DemoControllerTest {
    @Autowired
    private MockMvc mockMvc;

      @Test
    void testBasicFunctionality() throws Exception {
        mockMvc.perform(get("/remove").param("original", "eloquent"))
                .andExpect(status().isOk())
                .andExpect(content().string("loquen"));

        mockMvc.perform(get("/remove").param("original", "country"))
                .andExpect(status().isOk())
                .andExpect(content().string("ountr"));

        mockMvc.perform(get("/remove").param("original", "person"))
                .andExpect(status().isOk())
                .andExpect(content().string("erso"));
    }

    @Test
    void testExactlyTwoCharacters() throws Exception {
        mockMvc.perform(get("/remove").param("original", "ab"))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }

    @Test
    void testLengthThreeCharacters() throws Exception {
        mockMvc.perform(get("/remove").param("original", "xyz"))
                .andExpect(status().isOk())
                .andExpect(content().string("y"));
    }

    @Test
    void testSpecialCharactersAndNumbers() throws Exception {
        mockMvc.perform(get("/remove").param("original", "_123_%qwerty+"))
                .andExpect(status().isOk())
                .andExpect(content().string("123_%qwerty"));
    }

    @Test
    void testLessThanTwoCharacters() throws Exception {
        mockMvc.perform(get("/remove").param("original", "a"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("String must have at least 2 characters"));

        mockMvc.perform(get("/remove").param("original", ""))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("String must have at least 2 characters"));
    }

}

