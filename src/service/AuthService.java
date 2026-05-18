/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import auth.Session;
import dao.AccountDAO;
import model.User;
/**
 *
 * @author AhmajiST
 */
public class AuthService {
    
    private final AccountDAO accountDAO = new AccountDAO();
    
    //Login
    public boolean login(String userName, String password) {
        
        User user = accountDAO.login(userName, password);
        
        if(user != null) {
            if(user.getStatus().equalsIgnoreCase("Aktif")) {
                Session.setUser(user);
                
                return true;
            }  
        }
    return false;
    }
    
    //LogOut
    public void logout() {
        Session.logOut();
    }
    
    //lihat siapa yg sedang login
     public User getLoginUser() {
         
        return Session.getUser();
    }
     
    //cek role
    public boolean isAdmin() {
        return "Admin".equalsIgnoreCase(Session.getRole());
    }

    public boolean isFinance() {
        return "Finance".equalsIgnoreCase(Session.getRole());
    }

    public boolean isStaff() {
        return "Staff".equalsIgnoreCase(Session.getRole());
    }
}
