package Services;

import DBWork.DB;
import ServicesContracts.*;
import Models.*;

import java.util.Scanner;

public class RegisterableService<T> implements Registerable  {


    @Override
    public void register(User user) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your name: ");
        String name = sc.nextLine();
        System.out.println("Please enter your password: ");
        Integer password = sc.nextInt();
        if(user instanceof Customer) {
            ((Customer) user).setUsername(name);((Customer) user).setPassword(password);
            DB.customers.add((Customer) user);
        }
        if(user instanceof DeliveryGuy) {
            ((DeliveryGuy) user).setUsername(name);((DeliveryGuy) user).setPassword(password);
            DB.DeliveryGuys.add((DeliveryGuy) user);
        }
        if(user instanceof Chef) {
            ((Chef) user).setUsername(name);((Chef) user).setPassword(password);
            DB.chefs.add((Chef) user);
        }
    }
}
