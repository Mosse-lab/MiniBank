package com.minibank.console;

import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;
import java.util.Scanner;

@Component
public class ConsoleInput
{
    private Scanner scanner;

    public ConsoleInput() {
        this.scanner = new Scanner(System.in);
    }

    public String readLine() {
        if(!scanner.hasNextLine()) {
            throw new NoSuchElementException("Error");
        }
        return scanner.nextLine();
    }

    public int readInt() {
        while (true) {
            if(!scanner.hasNextInt()) {
                System.out.println("Error!Please repeat!");
                scanner.next();
                continue;
            }
            int value = scanner.nextInt();
            scanner.nextLine();
            return value;
        }
    }
}
