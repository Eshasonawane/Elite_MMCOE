package collection_basic;

import java.util.Locale;
import java.util.ResourceBundle;

public class LocalDemo {

	public static void main(String[] args) {
		
		ResourceBundle bundle = ResourceBundle.getBundle("msgs",Locale.of("hi"));//her the factory method design pattern is used taking and returning the object each
//		ResourceBundle bundle = ResourceBundle.getBundle("msgs",Locale.KOREAN); //predefined locale
//		ResourceBundle bundle = ResourceBundle.getBundle("msgs");
		System.out.println(bundle.getString("greeting"));
		System.out.println(bundle.getString("message"));
		
		System.out.println("==========marathi=================");
		
		ResourceBundle b = ResourceBundle.getBundle("msgs",Locale.of("ma"));
		System.out.println(b.getString("greeting"));
		System.out.println(b.getString("message"));
	}
}
