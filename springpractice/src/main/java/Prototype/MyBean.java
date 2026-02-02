package Prototype;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class MyBean {
	public MyBean() {
		System.out.println("prototype bean called");
	}
	

}