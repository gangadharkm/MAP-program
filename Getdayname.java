package com.rcb.arraylist;

public class Getdayname {

    String getDayName(int dd, int mm, int yy) {
        // Day names
        String[] dname = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

        // Days in each month
        int[] month = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // Leap year adjustment
        if (yy % 400 == 0 || (yy % 4 == 0 && yy % 100 != 0)) {
            month[2] = 29;
        }

        // Days till previous year
        int y = yy - 1;
        int days = y * 365 + y / 4 - y / 100 + y / 400;

        // Add days of previous months in this year
        for (int i = 1; i < mm; i++) {
            days += month[i];
        }

        // Add current day
        days += dd;

        // Return day name
        return dname[days % 7];
    }

    public static void main(String[] args) {
    	
        Getdayname obj = new Getdayname();

        System.out.println("15-08-1947 was a " + obj.getDayName(15, 8, 1947));
        System.out.println("10-09-2025 will be a " + obj.getDayName(10, 9, 2025));
    }
}
