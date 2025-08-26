package com.sa.cls;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;

public class MyClassRest {

	private static final String url="https://jsonplaceholder.typicode.com/todos/20";
	private static final HttpClient client=HttpClient.newBuilder().version(Version.HTTP_1_1)
			.connectTimeout(Duration.ofSeconds(10))
			.build();
	public static void main(String[] args) throws IOException, InterruptedException {
		HttpRequest req=HttpRequest.newBuilder()
				.GET()
				.uri(URI.create(url))
				.build();
		HttpResponse response=client.send(req, BodyHandlers.ofString());
		System.out.println(response.body().toString());
	}

}
