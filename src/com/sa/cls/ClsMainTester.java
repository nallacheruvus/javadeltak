package com.sa.cls;

public class ClsMainTester {
	public static void main(String[] args) {
		Runnable taska=()->{
			System.out.println("Hai from thread!");
		};
//		taska.run();
		Thread.startVirtualThread(taska);
//		"Stack Chunk Object"
		Thread.ofVirtual().start(taska);
		Thread.ofVirtual().unstarted(taska);
	}
//Regression testing / Functional tests
	//Github copilot
}
