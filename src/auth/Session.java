/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auth;

import model.User;
/**
 *
 * @author AhmajiST
 */
public class Session {

    private static User user;

    // set user login
    public static void setUser(User usr) {
        user = usr;
    }

    // ambil user login
    public static User getUser() {
        return user;
    }

    // cek apakah sudah login
    public static boolean isLogin() {
        return user != null;
    }

    // logout
    public static void logOut() {
        user = null;
    }

    // role user
    public static String getRole() {
        if (user != null) {
            return user.getRole();
        }
        return "";
    }

    // username
    public static String getUserName() {
        if (user != null) {
            return user.getUsername();
        }
        return "";
    }

    // nama lengkap
    public static String getName() {
        if (user != null) {
            return user.getName();
        }
        return "";
    }
}

