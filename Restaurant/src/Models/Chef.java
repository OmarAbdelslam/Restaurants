package Models;

import DBWork.DB;
import ServicesContracts.IChefServices;

import java.util.ArrayList;

public class Chef extends User{

    public void setUsername(String username)
    {
        Username=username;
    }
    public String getUsername()
    {
        return Username;
    }
    public void setPassword(int password)
    {
        Password=password;
    }
    public  int getPassword()
    {
        return Password;
    }
}
