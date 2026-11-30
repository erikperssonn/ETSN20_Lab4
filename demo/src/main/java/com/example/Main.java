package com.example;

import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        
        String command = args[0];
        String pattern = args[1];
        String file = args[2];

        
        switch (command) {
            case "search":
                Search search = new Search(pattern, file);
                String result = search.run();
                System.out.println(result);
                break;
        
            default:
                System.out.println("Command not found");
                System.exit(0);
                break;
        }

    }
}