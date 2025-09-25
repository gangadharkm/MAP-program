package com.rcb.arraylist;

public class Day {
    public static void main(String[] args) {
        date d1 = new date(15, 8, 1947);
        System.out.println("Days till 15-08-1947 = " + d1.noofdays());
        date d2 = new date(10, 9, 2025);
        System.out.println("Days till 10-09-2025 = " + d2.noofdays());
        int diff = d2.noofdays() - d1.noofdays();
        System.out.println("Difference in days = " + diff);
    }
}