package com.collection;
import java.util.*;
public class Second {

	public static void main(String[] args) {
		
		LinkedList<String> link = new LinkedList<String>();
		
		link.add("Pune");
		link.add("Mumbai");
		link.add("Banglore");
		link.add("Hydrabad");
		link.add("Nashik");
		
		Iterator its = link.iterator();
		
		while(its.hasNext())
		{
			System.out.println(its.next());
		}
		System.out.println("---------------");
		System.out.println(link.get(1));
		System.out.println("--------------");
		
		System.out.println(link.contains("Pune"));
		
		System.out.println(link.peek());
		
		System.out.println(link.poll());
		
		link.push("Satara");
		
		System.out.println("------------------");
		its = link.iterator();
		while(its.hasNext())
		{
			System.out.println(its.next());
		}
		System.out.println("------------");
		
		link.pop();
		its = link.iterator();
		
		while(its.hasNext())
		{
			System.out.println(its.next());
		}

	}

}
