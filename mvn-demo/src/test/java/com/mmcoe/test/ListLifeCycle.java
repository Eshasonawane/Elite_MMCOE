package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ListLifeCycle {

	//static initializer
	static {
		Configurator.setRootLevel(Level.INFO);
	}
    private List<String> items;

    private static final Logger logger =
            LogManager.getLogger(ListLifeCycle.class);

    @BeforeAll
    public static void beforeAll() {
        
        logger.info("Executes before all test cases");
    }

    @AfterAll
    public static void afterAll() {
        logger.info("Executes after all test cases");
    }

    @BeforeEach
    public void init() {
        items = new ArrayList<>();
        logger.info("Executes before each test case");
    }

    @AfterEach
    public void clean() {
        items = null;
        logger.info("Executes after each test case");
    }

    @Test
    public void testEmptyList() {
        logger.info("Running testEmptyList");
        assertTrue(items.isEmpty());
    }

    @Test
    public void testOneItem() {
        logger.info("Running testOneItem");
        items.add("One");
        assertEquals(1, items.size());
    }
}