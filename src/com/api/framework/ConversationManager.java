package com.api.framework;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class ConversationManager {
    private final String prompt;
    private final List<JsonConvert> chat;
    private final HttpClient http;
    private final String key;
    public ConversationManager(String prompt) {
        this.prompt = prompt;
        this.chat = new ArrayList<>();
        this.http = HttpClient.newHttpClient();
        this.key = System.getenv("GEMINI_API_KEY");
    }
    public void addUserMessage(String msg) {
        chat.add(new JsonConvert("user", msg));
    }
    public String getResponse() throws Exception {
        List<String> msgs = new ArrayList<>();
        msgs.add(new JsonConvert("system", prompt).toJsonFormat());
        for (JsonConvert m : chat) {
            msgs.add(m.toJsonFormat());
        }
        String allMsgs = String.join(",", msgs);
        String body = String.format("""
            {
              "model": "gemini-3.6-flash",
              "messages": [%s]
            }
            """, allMsgs);
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/openai/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + key)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        HttpResponse<String> res = http.send(req, HttpResponse.BodyHandlers.ofString());
        String json = res.body();
        String find = "\"content\":\"";
        int start = json.indexOf(find);
        if (start == -1) {
            throw new RuntimeException("Failed to parse response: " + json);
        }
        start += find.length();
        int end = json.indexOf("\"", start);
        String reply = json.substring(start, end);
        chat.add(new JsonConvert("assistant", reply));
        return reply;
    }
    public String chat(String input) throws Exception {
        addUserMessage(input);
        return getResponse();
    }
    public void clear() {
        chat.clear();
    }
    public List<JsonConvert> getHistory() {
        return chat;
    }
}