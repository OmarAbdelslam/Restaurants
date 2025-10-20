package Models;

import java.util.List;

public class Customer extends User{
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
