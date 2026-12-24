package com.minibank;

import com.minibank.config.ApplicationConfiguration;
import com.minibank.console.OperationsConsoleListener;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(ApplicationConfiguration.class);

        OperationsConsoleListener console = context.getBean(OperationsConsoleListener.class);

        console.start();
        context.close();
    }
}





















