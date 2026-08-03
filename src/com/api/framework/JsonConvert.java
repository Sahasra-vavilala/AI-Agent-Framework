package com.api.framework;

public class JsonConvert {
	private String role;
    private String content;
    public JsonConvert(String role, String content) {
        this.role = role;
        this.content = content;
    }
    public String getRole() { 
        return role; 
    }
    public String getContent() { 
        return content; 
    }
    public String toJsonFormat() {
        return String.format("{\"role\": \"%s\", \"content\": \"%s\"}", 
            role, 
            content.replace("\"", "\\\"").replace("\n", "\\n")
        );
    }
}
