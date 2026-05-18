/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.DBHelper;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author AhmajiST
 */
public class AccountDAO {
    
    public boolean insert(User account) {
        
        String sql =  "INSERT INTO accounts(name, username, password, role, status) VALUES(?,?,?,?,?)";
        
         try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, account.getName());
            ps.setString(2, account.getUsername());
            ps.setString(3, account.getPassword());
            ps.setString(4, account.getRole());
            ps.setString(5, account.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    public boolean update(User account) {

        String sql = "UPDATE accounts SET name=?, username=?, password=?, role=?, status=? WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, account.getName());
            ps.setString(2, account.getUsername());
            ps.setString(3, account.getPassword());
            ps.setString(4, account.getRole());
            ps.setString(5, account.getStatus());
            ps.setInt(6, account.getId());

            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    public List<User> getAll() {

        List<User> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM accounts ORDER BY id DESC";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                User account = new User();

                account.setId(rs.getInt("id"));
                account.setName(rs.getString("name"));
                account.setUsername(rs.getString("username"));
                account.setPassword(rs.getString("password"));
                account.setRole(rs.getString("role"));
                account.setStatus(rs.getString("status"));

                list.add(account);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
        return list;
    }
    
    public List<User> search(String keyword) {

        List<User> list = new ArrayList<>();

        String sql = "SELECT * FROM accounts WHERE name LIKE ? OR username LIKE ?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User account = new User();

                account.setId(rs.getInt("id"));
                account.setName(rs.getString("name"));
                account.setUsername(rs.getString("username"));
                account.setPassword(rs.getString("password"));
                account.setRole(rs.getString("role"));
                account.setStatus(rs.getString("status"));

                list.add(account);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
    
     public User login(String username, String password) {

        String sql = "SELECT * FROM accounts WHERE username=? AND password=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User account = new User();

                account.setId(rs.getInt("id"));
                account.setName(rs.getString("name"));
                account.setUsername(rs.getString("username"));
                account.setPassword(rs.getString("password"));
                account.setRole(rs.getString("role"));
                account.setStatus(rs.getString("status"));

                return account;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
     
     
    public boolean delete(int id) {

        String sql = "DELETE FROM accounts WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    //total Acount
    public int getTotalAccount() {

        String sql = "SELECT COUNT(*) as total FROM accounts";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
    
    //Total Akun admin
    public int getTotalAdmin() {

        String sql = "SELECT COUNT(*) as total FROM accounts WHERE role='Admin'";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if (rs.next()) {

                return rs.getInt("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
    
    //Total akun aktif
    public int getTotalAccountAktif() {

        String sql = "SELECT COUNT(*) as total FROM accounts WHERE status='Aktif'";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if (rs.next()) {

                return rs.getInt("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
}
