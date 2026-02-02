package Prototype;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.ApplicationContext;
public class TestPrototypeApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ApplicationContext ac = new AnnotationConfigApplicationContext(Configg.class);
		
		MyBean b3 = ac.getBean(MyBean.class);
		MyBean b4 = ac.getBean(MyBean.class);
		System.out.println(b3==b4);
	}

}
