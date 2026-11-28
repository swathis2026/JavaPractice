package org.m;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Numberss {
public static void main(String[] args) {
	Map<Integer,String> m = new HashMap<>();
	m.put(101, "Java");
	m.put(102, "Python");
	m.put(103, "Selenium");
	m.put(104, "SQL");
	System.out.println(m);
	
	Set<Integer> n = m.keySet();
	System.out.println(n);
}
}
