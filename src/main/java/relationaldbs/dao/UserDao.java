package relationaldbs.dao;

import java.util.List; // Importante para que funcione List<User>
import relationaldbs.model.User;

/**
 * Interface that defines the functionalities to interact
 * with the database for User entities.
 */

public interface UserDao {
    public void  createTableSQL();

    /**
     * Inserts a user object into the database.
     * @param user The user to insert
     * @return true if inserted successfully, otherwise false
     */
    boolean insert(User user);

    /**
     * Deletes a user by their ID.
     * @param id The ID of the user to delete
     * @return true if the user was deleted successfully
     */
    boolean delete(long id);

    /**
     * Updates an existing user's data.
     * @param user The user object with updated data
     */
    void update(User user);

    /**
     * Finds a user by their ID.
     * @param id The ID to search for
     * @return The User object if found, null otherwise
     */
    User find(long id);

    /**
     * Finds a user by their email.
     * @param email The email to search for
     * @return The User object if found, null otherwise
     */
    User find(String email);

    /**
     * Retrieves all users from the database.
     * @return A list of all users
     */
    List<User> findAll();
}
