package com.example;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Search {

    private String pattern;
    private String file;

    public  Search(String pattern, String file){
        this.pattern = pattern;
        this.file = file;
    }

    public ArrayList<String> run(){
        File file = new File(this.file);
        Scanner reader = null;
        try{
            reader = new Scanner(file);
        } catch (FileNotFoundException e){
            System.out.println("File could not be found, file: " + this.file);
            System.out.println(e);
        };

        //int lineCount = 0;
        ArrayList<String> matchingLines = new ArrayList<>();
        while(reader.hasNextLine()){
            String lineStr = reader.nextLine();
            if (lineStr.contains(this.pattern)){
                matchingLines.add(lineStr);
            }
        }

        return matchingLines;


    }
    
}
