package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        String command = args[0];
        String pattern = args[1];
        String file = args[2];

        
        switch (command) {
            case "search":
                Search search = new Search(pattern, file);
                ArrayList<String> result = search.run();
                System.out.println("RESULTS:");
                result.stream().forEach(System.out::println);
                break;
        
            default:
                System.out.println("Command not found");
                System.exit(0);
                break;
        }

    }
}