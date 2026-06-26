package com.prajwal;

public class StringMethodDemo {

	public static void main(String[] args) {
String text = "hello java world";
System.out.println("original String" + text);
System.out.println("length" + text.length());
System.out.println("Lowercase"+ text.toLowerCase());
System.out.println("Charater at index 4:"+ text.charAt(0));
System.out.println("starts with 'hello :" + text.startsWith("Hello"));
System.out.println("Ends with 'world'" + text.endsWith("World"));
System.out.println("Index of 'java':" + text.indexOf("java"));
System.out.println("Last Index of  'o':" + text.lastIndexOf("o"));
System.out.println("Substring(6):" + text.substring(6));
System.out.println("Substring(6,10)" + text.substring(6,10));
String s1 = "java";
String s2 = "java";
System.out.println("Equals :"+ s1.equals(s2));

	}

}
