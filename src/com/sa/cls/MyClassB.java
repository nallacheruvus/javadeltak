package com.sa.cls;

public class MyClassB {

	public static void main(String[] args) {
		StringBuffer buf=new StringBuffer();
		Person p=new Person();
		Books b=null;
		for (int i = 0; i <10000000; i++) {
			b=new Books(i, "Name"+i, "Auth"+i);
			System.out.println(b);
			buf.append("Log("+i+")="+Math.log(i));
		}
		System.out.println(buf);
	}

}
