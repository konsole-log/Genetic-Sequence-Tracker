/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geneticSequenceTracker.DAOImpl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import geneticSequenceTracker.DAO.UserDAO;
import static geneticSequenceTracker.connection.ConnectionFactory.getConnection;
import geneticSequenceTracker.model.User;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class UserDAOImpl implements UserDAO {

    @Override
    public void addUser(User user) throws SQLException, ClassNotFoundException {
        String query = "Insert into users(username,password,role) values (?,?,?) ";
        PreparedStatement prepareStatement = getConnection().prepareStatement(query);
        prepareStatement.setString(1, user.getUsername());
        prepareStatement.setString(2, user.getPassword());
        prepareStatement.setString(3, user.getRole());
        int answer = prepareStatement.executeUpdate();
    }

    @Override
    public User getUserByUsername(String username) throws SQLException, ClassNotFoundException {
        String query = "select id, username, password ,role from users where username=?";
        PreparedStatement prepareStatement = getConnection().prepareStatement(query);
        prepareStatement.setString(1, username);
        ResultSet resultSet = prepareStatement.executeQuery();

        User user = new User();
        while (resultSet.next()) {
            user.setId(resultSet.getInt("id"));
            user.setUsername(resultSet.getString("username"));
            user.setPassword(resultSet.getString("password"));
            user.setRole(resultSet.getString("role"));
        }
        return user;
    }

    @Override
    public List<User> getAllUsers() throws SQLException, ClassNotFoundException {
        List<User> users = new ArrayList<>();
        String query = "select * from users";
        PreparedStatement prepareStatement = getConnection().prepareStatement(query);
        ResultSet resultSet = prepareStatement.executeQuery();
        while (resultSet.next()) {
            User user = new User();
            user.setId(resultSet.getInt("id"));
            user.setUsername(resultSet.getString("username"));
            user.setPassword(resultSet.getString("password"));
            user.setRole(resultSet.getString("role"));
            users.add(user);
        }
        return users;
    }

    @Override
    public int updateUser(User user) throws SQLException, ClassNotFoundException {
        String query = "update users set role=? where id=?";
        PreparedStatement prepareStatement = getConnection().prepareStatement(query);
        prepareStatement.setString(1, user.getRole());
        prepareStatement.setInt(2, user.getId());
        return prepareStatement.executeUpdate();
    }

    @Override
    public int deleteUser(User user) throws SQLException, ClassNotFoundException {
        String query = "delete from users where id=?";
        PreparedStatement prepareStatement = getConnection().prepareCall(query);
        prepareStatement.setInt(1, user.getId());
        return prepareStatement.executeUpdate();
    }
    @Override
    public List<User> search(String query) throws SQLException,ClassNotFoundException{
        List<User> users = new ArrayList<>();
        String sql="select * from users where username like ?";
        PreparedStatement preparedStatement=getConnection().prepareStatement(sql);
        preparedStatement.setString(1,"%"+query+"%");
        ResultSet resultSet=preparedStatement.executeQuery();
        while(resultSet.next()){
            User user=new User();
            user.setId(resultSet.getInt("id"));
            user.setUsername(resultSet.getString("username"));
            user.setPassword(resultSet.getString("password"));
            user.setRole(resultSet.getString("role"));
            users.add(user);
        }
        return users;
    }

}
