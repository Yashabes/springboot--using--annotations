package com.example.LaptopDealer;

public class Lenovo implements Laptop {

    Processor processor;
    //public Lenovo(Processor processor) {
    //    this.processor = processor;
   // }


    public void setProcessor(Processor processor) {
        this.processor = processor;
    }

    public void details() {
        System.out.println("this is Lenovo laptop" + processor.proceesordetails());
    }
}
