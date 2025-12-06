package com.noshad.DAO;
import com.noshad.models.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private final Connection conn;

    public UserDAO(){
        conn = (new Database()).getConnection();
    }

    public boolean create(User user){

        String query = "INSERT INTO users(name,email,phone,address) VALUES(?,?,?,?)";

        try {
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1,user.getName());
            pstmt.setString(2,user.getEmail());
            pstmt.setString(3,user.getPhone());
            pstmt.setString(4,user.getAddress());

            int rows =  pstmt.executeUpdate();

            if(rows>0){
                return true;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
        return false;
    }

    public boolean update(User user,int id){

        String query = "UPDATE users SET name=?, email=?, phone=?, address=? WHERE id = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1,user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPhone());
            pstmt.setString(4,user.getAddress());
            pstmt.setInt(5,id);

            if(pstmt.executeUpdate()>0){
                return true;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }

        return false;
    }

    public User findById(int id){

        String query = "SELECT * FROM users WHERE id = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1,id);
            ResultSet resultSet = pstmt.executeQuery();

            if (resultSet.next()){
                User user = new User();
                user.setId(resultSet.getInt("id"));
                user.setName(resultSet.getString("name"));
                user.setEmail(resultSet.getString("email"));
                user.setPhone(resultSet.getString("phone"));
                user.setAddress(resultSet.getString("address"));

                return user;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }


        return  null;
    }

    public List<User> findAll(){

        String query = "SELECT * FROM users ORDER BY id DESC";

        List<User> users = new ArrayList<>();

        try {


            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet resultSet =  pstmt.executeQuery();

            while (resultSet.next()){

                User user = new User();
                user.setId(resultSet.getInt("id"));
                user.setName(resultSet.getString("name"));
                user.setEmail(resultSet.getString("email"));
                user.setPhone(resultSet.getString("phone"));
                user.setAddress(resultSet.getString("address"));

                users.add(user);


            }

        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }

        return users;

    }


    public boolean delete(int id){

        String query = "DELETE FROM users WHERE id = ?";
        try{

            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1,id);
            if(pstmt.executeUpdate()>0){
                return true;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }


        return false;
    }

}


