package com.api.framework;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class FirstAPICall {
	public static void main(String[] args) throws Exception {
	    String apiKey = System.getenv("GEMINI_API_KEY"); 
	    if (apiKey == null || apiKey.isEmpty()) {
	    	System.out.println("Please set your GEMINI_API_KEY environment variable.");
	        return;
	    }
	    String jsonPayload = """
	        {
	          "model": "gemini-3.6-flash", 
	          "messages": [
	            { "role": "system", "content": "You are a helpful assistant." },
	            { "role": "user", "content": "Who is the Prime Minister of India?" }
	          ]
	        }
	        """;
	    HttpClient client = HttpClient.newHttpClient();
	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/openai/chat/completions"))
	            .header("Content-Type", "application/json")
	            .header("Authorization", "Bearer " + apiKey)
	            .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
	            .build();
	    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
	    System.out.println("Raw API Response:");
	    System.out.println(response.body());
	}
}
