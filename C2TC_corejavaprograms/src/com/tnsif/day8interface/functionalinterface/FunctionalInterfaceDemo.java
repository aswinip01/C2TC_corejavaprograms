package com.tnsif.day8interface.functionalinterface;

import com.tnsif.day8interface.functionalinterface.GreetClass;
import com.tnsif.day8interface.functionalinterface.GreetInterfaceDemo;

public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GreetClass g = new GreetClass();
		System.out.println(g.greet());

		//using Lambda Expression
		GreetInterfaceDemo g1 = () ->{
			return "Good Afternoon";
		};

		System.out.println(g1.greet());

	}

}
