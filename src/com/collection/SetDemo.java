package com.collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {

	public static void main(String[] args) {
		System.out.println("----------Hashset---------");
		Set<Integer> set1 = new HashSet<Integer>();
		
		set1.add(123);
		set1.add(234);
		set1.add(123);
		set1.add(null);
		set1.add(524);
		
		Iterator<Integer> iterator = set1.iterator();
		
		while(iterator.hasNext())
		{
			System.out.println(iterator.next());
		}
		
		System.out.println("---------LinkedHashSet----------");
		
		Set<String> set2 = new LinkedHashSet<String>();
		
		set2.add("Mango");
		set2.add("Apple");
		set2.add("Orange");
		set2.add("Mango");
		
		for(String myset : set2)
		{
			System.out.println(myset);
		}
		
		System.out.println("----------TreeSet-----------");
		
		Set<String> set3 = new TreeSet<String>();
		
		set3.add("Mitali");
		set3.add("Ankush");
		set3.add("Aashay");
		set3.add("001");
		
		System.out.println(set3);

	}

}
