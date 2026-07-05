package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertTimeout;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

public class TestPerformance {

	//using annotation
	@Test
	@Timeout(unit=TimeUnit.MILLISECONDS,value=5)
	public void testTimeout() throws InterruptedException{
		Thread.sleep(1);
	}
	
	//using Assertimeout
	@Test
	public void testAssertTimeOut()
	{
		assertTimeout(Duration.ofMillis(100),()->Thread.sleep(9));
	}
}
