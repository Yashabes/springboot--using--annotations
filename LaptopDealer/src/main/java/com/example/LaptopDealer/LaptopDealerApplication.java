package com.example.LaptopDealer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

//@SpringBootApplication
public class LaptopDealerApplication {
	public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
        Scanner sc  = new Scanner(System.in);
        System.out.println("Please enter your choice: \n 1.Dell \n 2.Lenovo \n 3.Hp \n");
        int choice = sc.nextInt();
        System.out.println("Please enter your Processor choice: \n 1.i3 \n 2.i5 \n 3.i7");
        int choice2 = sc.nextInt();
        String beanid ="";
        switch (choice){
            case 1:{
                switch (choice2) {
                    case 1:beanid="dellwithi3"; break;
                    case 2:beanid="dellwithi5";break;
                    case 3:beanid="dellwithi7";break;
                }
                break;
            }
            case 2:{
                switch (choice2) {
                    case 1:beanid="lenovowithi3"; break;
                    case 2:beanid="lenovowithi5";break;
                    case 3:beanid="lenovowithi7";break;
                }
                break;
            }
            case 3:{
                switch (choice2) {
                    case 1:beanid="hpwithi3"; break;
                    case 2:beanid="hpwithi5";break;
                    case 3:beanid="hpwithi7";break;
                }
                break;
            }
        }
        Laptop laptop= (Laptop) context.getBean(beanid);
        laptop.details();
        //SpringApplication.run(LaptopDealerApplication.class, args);
	}

}
