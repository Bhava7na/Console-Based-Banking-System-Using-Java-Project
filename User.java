package com.Applications;

import java.util.Scanner;

public class BSI implements Bank {
	
	private User user;

	Scanner sc = new Scanner(System.in);

	public BSI(User u) {
		this.user = u;
		System.out.println( "Hi "+user.getName() + " Welcome to BSI Bank.Please select the options below!!");
	}

	@Override
	public void changepin() {
		System.out.println(" Enter your OLD password ");
		sc.nextLine();
		String oldpassword = sc.nextLine();
		if (user.getPassword().equals(oldpassword)) {
			System.out.println("This password matches to your oldpassword, please enter new password.");
			String newpassword = sc.nextLine();
			user.setPassword(newpassword);
			System.out.println("Your password is changes from " + oldpassword + "to" + user.getPassword());
			System.out.println("Your password changed sucessfully!!");
		} else {
			System.out.println("Enter valid password ");
		}
	}

	@Override
	public void deposite(double amount) {
		if (amount <= 0) {
			System.out.println("please enter the valid amount!!");
		} else {
			double current = user.getBalance();
			user.setBalance(current + amount);
			System.out.println("Amount : " + amount + " deposited sucessfully");
			checkbalance();
		}
	}

	@Override
	public void withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("please enter the valid amount!!");
		} 
		else if (amount > user.getBalance()) {
			System.out.println("Insufficient amount!!");
		} else {
			double balance = user.getBalance();
			user.setBalance(balance - amount);
			System.out.println("Amount " + amount + " withdrawN sucessfully!!");
		}
	}

	@Override
	public void checkbalance() {
		System.out.println("your balance is " + user.getBalance());
	}
}
















