package com.codegym;

public class Main {
    public static void main(String[] args){
        RandomListFacade facade = new RandomListFacade();

        System.out.println("--- Bắt đầu xử lý với Facade Pattern ---");

        facade.printRandomEvenList(20, 1, 100);

        System.out.println("--- Hoàn thành ---");
    }
}
