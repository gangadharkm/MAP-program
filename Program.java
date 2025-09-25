package com.rcb.arraylist;

import java.util.Collection;
import java.util.Hashtable;
import java.util.Set;

public class Program {
	public static void main(String[] args) {
		
		Hashtable<Integer, String> ht=new Hashtable();
		ht.put(101, "Smasung");
		ht.put(102, "realme");
		ht.put(123, "oppo");
		
		System.out.println(ht);
		
		Collection values =ht.values();
		System.out.println(values);
		
		Set<Integer> keys=ht.keySet();
		for(Integer key:keys) {
			System.out.println(key + ""+ ht.get(key));
		}
	}

}
