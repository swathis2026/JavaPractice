package org.m;


import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class Question11 {
public static void main(String[] args) {
	Map<String, Integer> d = new TreeMap<>();
	d.put("swathi", 10);
	d.put("mahi", 70);
	d.put("Arun", 50);
	d.put("nakul", 100);
	d.put("ani", 200);
	
	Set<Entry<String, Integer>> l = d.entrySet();
	System.out.println(l);
	for (Entry<String, Integer> e : l) {
		System.out.println(e.getKey());
		System.out.println(e.getValue());
	
		
	}
	
	
}
}
