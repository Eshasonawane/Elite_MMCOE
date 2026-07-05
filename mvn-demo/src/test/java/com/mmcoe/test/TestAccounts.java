package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mmcoe.pojo.Accounts;
import com.mmcoe.pojo.BalanceException;


public class TestAccounts {

private static Accounts a;
	
	@BeforeEach
	public void init()
	{
		a=new Accounts(1000);
	}
	@Test
	public void testBalance()
	{
		assertEquals(1000,a.getBalance());
	}
	@Test
	public void testDeposit()
	{
		assertEquals(1500, a.deposit(500));
	}
	@Test
	public void testIllDeposit()
	{
		assertThrows(IllegalArgumentException.class, ()->a.deposit(-100));
	}
	@Test
	public void testWithdraw() throws BalanceException
	{
		assertEquals(500, a.withdraw(500));
	}
	
	@Test
	public void testIllWithdraw()
	{
		assertThrows(IllegalArgumentException.class, ()->a.withdraw(-100));
	}
	@Test
	public void testInvalidWithdraw()
	{
		assertThrows(BalanceException.class, ()->a.withdraw(4000));
	}
}
