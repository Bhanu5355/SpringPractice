package singletonscope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestApp {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(Config.class);
		Bean b1 = ac.getBean(Bean.class);
		Bean b2 = ac.getBean(Bean.class);
		
		System.out.println(b1==b2);

	}

}
