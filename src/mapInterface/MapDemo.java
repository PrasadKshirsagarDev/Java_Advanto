package mapInterface;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class MapDemo {

	public static void main(String[] args) {
		
		Map<String, Integer> contactMap = new HashMap<String, Integer>();
		contactMap.put("Prasad", 14255763);
		contactMap.put(null, 14255763);
		contactMap.put("Prasad", 14255763);
		contactMap.put("Vedant", 14555763);
		System.out.println(contactMap);
		
		System.out.println("----------------");
		
		TreeMap<Integer, Integer> treeMap = new TreeMap<Integer, Integer>();
		treeMap.put(123, 12345);
		treeMap.put(456, 123);
		System.out.println(treeMap);
		
		System.out.println("-------------------");
		
		Map<Character, String> map = new LinkedHashMap<Character, String>();
		map.put('a', "Apple");
		map.put('b', "Ball");
		map.put('c', "Cat");
		System.out.println(map);
		
		System.out.println("-------------------");
		
		//Retrieve specific element from container
		System.out.println("Name is: "+map.get('c'));
		
		//Contains Key and Value
		System.out.println("Is this Key is Available? "+treeMap.containsKey(456));
		System.out.println("Is this value is Available? "+treeMap.containsValue(123));
		
		System.out.println("-----------------------");
		//Retrieve All Keys 
		Set<Character> jeySet =map.keySet();
		System.out.println(jeySet);
		
		System.out.println("-------------------");
		//Retrieve all Values
		Collection<String> valueView =map.values();
		Iterator<String> v =valueView.iterator();
		while(v.hasNext())
		{
			System.out.println(v.next());
		}
		
		System.out.println("===================");
		Set<Entry<Character, String>> ev =map.entrySet();
		
		for(Entry<Character, String> e : ev)
		{
			System.out.println("The key is: "+e.getKey());
			System.out.println("The value is: "+e.getValue());
			System.out.println("----------------------------");
		}
		
//		Iterator<Entry<Character, String>> itr=ev.iterator();
//		
//		while(itr.hasNext())
//		{
//			Entry<Character, String> entry =itr.next();
//			
//			System.out.println("The Key is: "+entry.getKey());
//			System.out.println("The Value is: "+entry.getValue());
//			
//			System.out.println("-----------------");
//		}

	}

}
