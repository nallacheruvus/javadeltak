package com.sa.cls;

public class MyClassC {

	public static void main(String[] args) {
//		for (int i = 0; i < 10000; i++) {
//			System.out.println("Log("+i+")="+Math.log(i));
//		}

		var i = 10;
		switch (i) {
		case 5, 10:
			System.out.println("Five or 10");
			break;
		case 15, 20:
			System.out.println("15 and 20");
			break;
		default:
			System.out.println("Numbers not in range");
			break;
		}

		switch (i) {
		case 5, 10 -> System.out.println("Coming from lambda Five or 10");
		case 15, 20 -> System.out.println("15 and 20");
		default -> System.out.println("Numbers not in range");
		}
	}

}
