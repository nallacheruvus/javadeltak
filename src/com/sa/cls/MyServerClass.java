package com.sa.cls;

import java.net.InetSocketAddress;
import java.nio.file.Path;

import com.sun.net.httpserver.SimpleFileServer;

public class MyServerClass {
	public static void main(String[] args) {
		var server=SimpleFileServer.createFileServer(new InetSocketAddress(8000), Path.of("C:\\delhiofficefiles\\"), SimpleFileServer.OutputLevel.INFO);
		server.start();
	}
}
