package com.app.process;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
record Account1(String name,String accountNo,int amount,String nominee) {
	Account1(String name,String accountNo,int amount){
		this(name,accountNo,amount,null);
	}
	Account1 withAmount(int amt) {
		return new Account1(this.name,this.accountNo,amt);
	}
	Account1 withBeneficiary(String nominee) {
		return new Account1(this.name,this.accountNo,this.amount,nominee);
	}
	
}

public class PaymentProcessing {
	public static Account1 addBeneficiary(Account1 acc,String name) {
		Account1 updatedAcc=acc;
		if(acc.nominee()==null) {
			updatedAcc =acc.withBeneficiary(name);
		}else {
			System.out.println("Already has a beneficiary");
		}
		return updatedAcc;
		
	}
	public static void getAccountDetails() {
		String name="hello";
		int balance=switch(name) {
		case "Hello"->{
			System.out.println("Heyyy");
			yield 1000;//for mutli line switch we need yeild
		}
		case "hello"->
			1000;
				default->
			20;
		
		};
		System.out.println(balance);
	}
	public static Account1 fundTransfer(Account1 acc,int amt) {
		Account1 accnew;
		if(acc.amount()>=amt) {
			System.out.println("Sufficient amount");
			accnew=acc.withAmount(acc.amount()-amt);
		
		}
		else {
			System.out.println("Insufficient amount deducted only the available amount");
			accnew=acc.withAmount(0);
		}
		return accnew;
	}
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		getAccountDetails();
		System.out.println("Enter your name:");
		String name=sc.nextLine();
		System.out.println("Enter your accountno:");
		String accountNo=sc.nextLine();
		System.out.println("Enter your balance:");
		int amount=sc.nextInt();
		Account1 a=new Account1(name,accountNo,amount);
		System.out.println("Enter the amount to be transfered ");
		int amt=sc.nextInt();
		a=fundTransfer(a,amt);
		sc.nextLine();
		System.out.println(a);
		System.out.println("Add a beneficiary");
		System.out.println("Enter the name:");
		String n=sc.nextLine();
		a=addBeneficiary(a,n);
		System.out.println(a);
		List<Account1> li=new ArrayList<>();
		System.out.println("Enter the no of accounts");
		int num=sc.nextInt();
		sc.nextLine();
		for(int i=0;i<num;i++) {
			System.out.println("Enter your name:");
			String name1=sc.nextLine();
			System.out.println("Enter your accountno:");
			String accountNo1=sc.nextLine();
			System.out.println("Enter your balance:");
			int amount1=sc.nextInt();
			sc.nextLine();
			li.add(new Account1(name1,accountNo1,amount1));
		}
	//	li.stream().sorted().forEach(System.out::println);Incompatible with comparable we need to do custom

		li.stream().sorted(Comparator.comparingInt(Account1::amount).reversed()).forEach(System.out::println);;
		
	}
}
