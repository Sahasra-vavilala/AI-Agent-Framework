package com.api.framework;

public class Testing {
	public static void main(String[] args) {
        try {
            ConversationManager manager = new ConversationManager("You are a helpful assistant.");

            String test1 = manager.chat("My name is Sahasra. Remember that.");
            System.out.println("AI: " + test1);
            
            String test2 = manager.chat("I am in Hyderabad. How is the weather there?");
            System.out.println("AI: " + test2);
            
            String test3 = manager.chat("What is my name?");
            System.out.println("AI: " + test3);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
