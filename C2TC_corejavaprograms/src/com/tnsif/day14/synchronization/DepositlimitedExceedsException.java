package com.tnsif.day14.synchronization;

public class DepositlimitedExceedsException extends Exception {
	public DepositlimitedExceedsException()
	{
		super("Daily limit of Deposit is exceeded..");
	}
	public DepositlimitedExceedsException(String message)
	{
		super(message);
	}
}

