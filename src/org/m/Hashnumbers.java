package org.m;


import java.util.HashMap;
import java.util.Map;

public class Hashnumbers {
public static void main(String[] args) {
	Map<String, Integer> d = new HashMap<>();
	d.put("swathi", 1);
	d.put("mahi", 7);
	d.put("sruthi", 5);
	d.put("nakul", 5);
	d.put("ani", 2);
	
	System.out.println(d);
	Integer ir = d.get("nakul");
	System.out.println(ir);
	
	boolean s = d.containsKey("ani");

	
	System.out.println(d.containsValue(2));
	;
	
	System.out.println(d.remove("sruthi", 5));
	System.out.println(d);
	
	System.out.println(d.keySet());
	
	System.out.println(d.entrySet());
	
}
}
