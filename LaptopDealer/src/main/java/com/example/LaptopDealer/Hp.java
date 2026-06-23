package com.example.LaptopDealer;

public class Hp implements Laptop {

    Processor processor;
    //public Hp(Processor processor) {
    //    this.processor = processor;
   // }

    public void setProcessor(Processor processor) {
        this.processor = processor;
    }
    public void details() {
        System.out.println("this is Hp laptop" + processor.proceesordetails());
    }
}
