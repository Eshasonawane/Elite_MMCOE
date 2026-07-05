package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.junit.jupiter.MockitoExtension;

import com.mmcoe.pojo.CurrencyExchange;
import com.mmcoe.pojo.ExchangeService;


@ExtendWith(MockitoExtension.class)
public class TestCurrencyExchange {

	//This creates a fake/mock object of ExchangeService.
	@Mock
	private ExchangeService service;
	
	//This creates the real object that you actually want to test:
	@InjectMocks
	private CurrencyExchange ex;
	
	@Test
	public void testConvert()
	{
		when(service.usdToInr(100)).thenReturn(9100.0); //fake object creation
		double result=ex.convert(100);
		assertEquals(9100, result);
		
	}
}
