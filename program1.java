package com.rcb.arraylist;

import java.util.ArrayList;

public class program1 {

public static void main(String[] args) {
	
	ArrayList al =new ArrayList();
	al.add(10);
    al.add(20);
    al.add(10.5);
    al.add("abc");
    al.add(null);
    al.add(10);
    al.add(8);
    al.set(5, "d");
    System.out.println(al);
    System.out.println(al.size());
}
}
