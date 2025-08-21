/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geneticSequenceTracker.DAO;

import geneticSequenceTracker.model.User;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author HP
 */
public interface UserDAO {
    void addUser(User user) throws SQLException,ClassNotFoundException;
    User getUserByUsername(String username) throws SQLException,ClassNotFoundException;
    List<User> getAllUsers() throws SQLException,ClassNotFoundException;
    int updateUser(User user) throws SQLException,ClassNotFoundException;
    int deleteUser(User user) throws SQLException,ClassNotFoundException;
    List<User> search(String query) throws SQLException,ClassNotFoundException;
}
