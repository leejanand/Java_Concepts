package concepts;

/*
An Object Array in Java is an array that can hold multiple objects of a class 
(or other reference types like String). It’s useful when you want to manage a group of objects together.
 */
public class A11_ObjectArray {
	public static void main(String[] args) {
		
		Object a[] = {100,10.5,'A',"WELCOME", true};
		
		for(Object x:a)
		{
			System.out.println(x);
		}
		}
	}


