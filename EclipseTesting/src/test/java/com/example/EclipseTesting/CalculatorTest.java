package com.example.EclipseTesting;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalculatorTest {
	 Calculator c = new Calculator();


	@Test
	 public void testAdd(){
        assertEquals(5, c.add(2,3));
    }
	@Test
	public void testMultiply() {
		assertEquals(6,c.multiply(2, 3));
	}

}
