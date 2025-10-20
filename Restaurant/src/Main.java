import java.util.*;
import java.lang.*;

import DBWork.DB;
import Models.*;
import Services.*;
import ServicesContracts.*;

public class Main {

    private static User ob;

    private static final IChefServices chef = new ChefService();
    private static final ICustomerService customer =  new CustomerService();
    private static final IDeliveryService delivery  = new DeliveryService();
    private static final Registerable registerable = new RegisterableService<>();
    private static final UserService userService = new UserService();
//    public Main(IChefServices Chef,ICustomerService Customer,IDeliveryService Delivery)
//    {
//        chef = Chef;
//        customer = Customer;
//        delivery = Delivery;
//    }
//
//    public static void CreateObject()
//    {
//        Main ob = new Main(new ChefService(),
//                new CustomerService(), new DeliveryService());
//    }

    // This fun is showing the message hello and it recive an input username
    // and password and make checking to select the type user(Customer or
    // Employee or Delivery Guy) and create object from this type and return it
    // as an object.
    public static <T> User In_Output()
    {
        System.out.println("Welcome to the Restaurant Management System" +
                "\nWhat is your rule? Chef(C) or Customer(CT) or " +
                "DeliveryGuy(DG) ");
        String Rule = System.console().readLine();
        System.out.println("Are you register in our system? Y / N ");
        String read = System.console().readLine();
        if (read.equals("Y")) {

            if (Rule.equalsIgnoreCase("C")) {
                ob = new Chef();
                return ob;
            } else if (Rule.equalsIgnoreCase("DG")) {
                ob = new DeliveryGuy();
                return ob;
            } else if (Rule.equalsIgnoreCase("CT")) {
                ob = new Customer();
                return ob;
            } else
                return null;
        }
        else {
            if (Rule.equalsIgnoreCase("C")) {
                ob = new Chef();
                registerable.register(ob);
                return ob;
            } else if (Rule.equalsIgnoreCase("DG")) {
                ob = new DeliveryGuy();
                registerable.register(ob);
                return ob;
            } else if (Rule.equalsIgnoreCase("CT")) {
                ob = new Customer();
                registerable.register(ob);
                return ob;
            }
        }
        return null;
    }

    //Check the type object after selected it from In_Output FUNCTION
    public static String TypeOfObject(Object obj)
    {
        if (obj instanceof Customer) return "Customer";
        if (obj instanceof Chef) return "Chef";
        if (obj instanceof DeliveryGuy) return "DeliveryGuy";
        return "null";
    }


    //Fun to checking are the user is Registerable or not
    /* This method is calling in the In_Output method to contains
    the stages of Log in */
    public boolean Check(String Username ,String Type)
    {
        Scanner sc = new Scanner(System.in);
        boolean check = false;
        if(!Username.isEmpty() && !Type.isEmpty())
        {
            if(Type.equalsIgnoreCase("C"))
            {
                for(Chef obj : DB.chefs)
                {
                    if(obj.getUsername().equals(Username)) {check = true; break;}
                }
                if(check != true)
                {
                    ob = new Chef();
                    registerable.register(ob);
                }
            }

            if(Type.equalsIgnoreCase("DG"))
            {
                for(DeliveryGuy obj : DB.DeliveryGuys)
                {
                    if(obj.getUsername().equals(Username)) {check = true; break;}
                }
                if(check != true)
                {
                    ob = new DeliveryGuy();
                    registerable.register(ob);
                }
            }

            if(Type.equalsIgnoreCase("CT"))
            {
                for(Customer obj : DB.customers)
                {
                    if(obj.getUsername().equals(Username)) {check = true; break;}
                }
                if(check != true)
                {
                    ob = new Customer();
                    registerable.register(ob);
                }
            }

//            if(check != true)
//            {
//                /* Her we will call the registrable method because the user
//                isn't found  */
//                System.out.println("Invalid Username or Password\n"
//                + "Please try again because this username and password aren't" +
//                        "register in this system or not fail\n"+
//                        "Do you want to register again? Y / N"
//                        );
//                var value= sc.next();
//                if(value.equalsIgnoreCase("Y")) {
//                    check = true;
//                }else if(value.equalsIgnoreCase("N")) {
//
//                }
           // }
        }
        return false;
    }


    public static void main(String[] args) {
       // CreateObject();

       var obj = In_Output();
       String type = TypeOfObject(obj);
       if(type.equals("Chef"))
       {
           Chef chef = new Chef();
           chef =(Chef) obj;
           Main m = new Main();
           boolean v = m.Check(chef.getUsername(),"C");
       }
       else if (type.equals("Customer")) {

       }
       else if (type.equals("DeliveryGuy")) {

       }
       else {
           System.out.println("Invalid Input");
           System.out.println("Please try again \nYour input is invalid\n" +
                   "Choose any type from (C or CT or DG).");
       }

    }
}