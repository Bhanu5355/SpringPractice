package singletonscope;

import org.springframework.stereotype.Component;

@Component
public class Bean {
	public Bean () {
		System.out.println("My bean constructor");
	}
}
