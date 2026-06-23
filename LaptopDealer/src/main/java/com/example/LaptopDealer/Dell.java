package com.example.LaptopDealer;

public class Dell implements Laptop {
    Processor processor;
    //public Dell(Processor processor) {
   //     this.processor = processor;
   // }


    public void setProcessor(Processor processor) {
        this.processor = processor;
    }


    public void details() {
        System.out.println("this is Dell laptop" + processor.proceesordetails());
    }
}
