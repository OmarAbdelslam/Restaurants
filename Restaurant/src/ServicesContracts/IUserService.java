package ServicesContracts;

import Models.User;

public interface IUserService {
    <T> User login(T obj);
}
