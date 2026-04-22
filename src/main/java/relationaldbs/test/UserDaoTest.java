package relationaldbs.test;

import relationaldbs.dao.UserDao;
import relationaldbs.dao.UserDaoImpl;
import relationaldbs.model.User;

public class UserDaoTest {
	public static void main(String[] args) {
		//insert test
		UserDao userDao = new UserDaoImpl();
        userDao.createTableSQL();
		userDao.insert(new User(2, "ruben", "1234", 0.0, false,
                "ruben@cacas.com", 25, "ES", "ACTIVE"));
        userDao.update(new User(1, "Diego", "1234", 1212, true, "Diego@gmail.com",
                25, "UK","ACTIVE"));

        userDao.delete(2);

        // find tests (por id y por email)
        userDao.find(1);
        userDao.find("Diego@gmail.com");

        // find all test
        userDao.findAll();
	}

}
