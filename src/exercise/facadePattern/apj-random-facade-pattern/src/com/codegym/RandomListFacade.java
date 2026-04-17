package com.codegym;

import java.util.List;

public class RandomListFacade{
    private RandomList randomList;
    private ListFilter listFilter;
    private ListPrinter listPrinter;

    public RandomListFacade() {
        this.randomList = new RandomList();
        this.listFilter = new ListFilter();
        this.listPrinter = new ListPrinter();
    }

    public void printRandomEvenList(int size, int min, int max) {
        List<Integer> list = randomList.generateList(size, min, max);

        List<Integer> evenList = listFilter.filterOdd(list);

        listPrinter.printList(evenList);
    }
}
