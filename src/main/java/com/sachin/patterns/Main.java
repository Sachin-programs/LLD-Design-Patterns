package com.sachin.patterns;
import com.sachin.patterns.Decorator.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       Coffee coffee=new SimpleCoffee();

       coffee=new Milk(coffee);
      coffee=new Sugar(coffee);

        System.out.println(coffee.getDescription());
        System.out.println("Cost = " + coffee.cost());

        Coffee coffee1=new SimpleCoffee();
        coffee1=new Milk(coffee1);

        System.out.println(coffee1.getDescription());
        System.out.println("Cost = " + coffee1.cost());



    }
}