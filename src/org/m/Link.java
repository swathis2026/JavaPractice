package org.m;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Link {
public static void main(String[] args) {
	Map<String, Integer> d = new LinkedHashMap<>();
	d.put("swathi", 1);
	d.put("mahi", 7);
	d.put("sruthi", 5);
	d.put("nakul", 5);
	d.put("ani", 2);
	
	Set<Entry<String, Integer>> s = d.entrySet();
	System.out.println(s);
	
	for (Entry<String, Integer> e : s) {
		System.out.println(e);
		
	}
}
}
