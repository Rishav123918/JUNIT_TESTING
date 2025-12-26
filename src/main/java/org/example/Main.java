package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BankService bank=new BankService();

        int amt1= bank.transfer(10000,100000);
        System.out.println(amt1);
    }
}