package com.mycompany.checkidentity;
import java.util.Scanner; //this is the Scanner that i have imported 
public class CheckIdentity 
{

    public static void main(String[] args) 
    
    {
        Scanner sc = new Scanner(System.in); //this is the scanner that i will be using
        String name,surname;  //reserving place in RAM FOR TWO STRINGS 
        int age;//RESERVING space in ram for age
        
        System.out.println("What is your name ?"); //Displaying whats in the inverted
        name = sc.nextLine();//giving user space to enter information
        System.out.println("What is your surname?");//Displaying whats in the inverted
        surname = sc.nextLine();//giving user space to enter information
        System.out.println("How old are you?");//Displaying whats in the inverted
        age =sc.nextInt();//giving user space to enter information
       
        boolean result = checkIdentity(name, surname, age); //pull the data from the methord
       
        if (result) //if the methord true display one thing if not something else
        {
            System.out.println("Its Jack");//Displaying whats in the inverted
        }
        else 
        {
            System.out.println("Its not Jack");//Displaying whats in the inverted
        } 
    }
   public static boolean checkIdentity(String name,String surname,int age)
   {
     boolean check; //checks if the statement is true or false  
       if (name.equals("Jack") && surname.equals("Khosa") && age == 25) //requirements
       
       {
           check = true;
           System.out.println("True");        
       }
       else
       {
          check = false;
          System.out.println("False");
       }
       return check;  //Returns the code 
     
   }   
}
