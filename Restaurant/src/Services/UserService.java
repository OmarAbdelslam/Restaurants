package Services;

import Models.User;
import ServicesContracts.IUserService;

import java.util.Collection;
import java.util.HashSet;
import java.util.Scanner;


public class UserService implements IUserService {

    @Override
    public <T> User login(T obj) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your username: ");
        String username = sc.nextLine();
        System.out.println("Enter your password: ");
        Integer password = sc.nextInt();
        if(username.isEmpty() || password < 0) {
            System.out.println("Invalid username or password!");
            return  null;
        }
        else
        {

        }
    }

}
