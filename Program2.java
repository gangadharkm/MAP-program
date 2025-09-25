package com.rcb.arraylist;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Program2 {
	public static void main(String[] args) {
		 
		HashMap<String, String> hs =new HashMap();
		hs.put("gangadhar", "km");
		hs.put("Rocky", "raju");
		hs.put("ram", "raki");
		hs.put("crazy", "venki");
		hs.put("naveen", "navee");
		hs.put("raghu", "veerDesai");
		
		System.out.println(hs);
		
		
	
		Set<Map.Entry<String, String>> res =hs.entrySet();
		Iterator itr =res.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		for(Map.Entry set:res)
		{
			System.out.println(set);
		}
	}

}
