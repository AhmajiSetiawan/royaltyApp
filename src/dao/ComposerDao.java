/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author AhmajiST
 */
import config.DBHelper;
import model.Composer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComposerDao {

    //Save Composer
    public boolean insert(Composer composer) {

        String sql = "INSERT INTO composer(name,email,phone,status) VALUES(?,?,?,?)";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, composer.getName());
            ps.setString(2, composer.getEmail());
            ps.setString(3, composer.getPhone());
            ps.setString(4, composer.getStatus());
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            System.out.println("Gagal menyimpan composer..!");
            e.printStackTrace();
        }

        return false;
    }

    //Update Composer
    public boolean update(Composer composer) {

        String sql = "UPDATE composer SET name=?, email=?, phone=?, status=? WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, composer.getName());
            ps.setString(2, composer.getEmail());
            ps.setString(3, composer.getPhone());
            ps.setString(4, composer.getStatus());
            ps.setInt(5, composer.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Gagal mengubah composer..!");
            e.printStackTrace();
        }

        return false;
    }


    public boolean delete(int id) {

        String sql = "DELETE FROM composer WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Gagal menghapus composer..!");
            e.printStackTrace();
        }

        return false;
    }

    
    //menampilkan semua composer
    public List<Composer> getAll() {

        List<Composer> list = new ArrayList<>();

        String sql = "SELECT * FROM composer ORDER BY id DESC";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                Composer composer = new Composer();

                composer.setId(rs.getInt("id"));
                composer.setName(rs.getString("name"));
                composer.setEmail(rs.getString("email"));
                composer.setPhone(rs.getString("phone"));
                composer.setStatus(rs.getString("status"));

                list.add(composer);
            }

        } catch (Exception e) {
            System.out.println("Gagal menampilkan semua composer..!");
            e.printStackTrace();
        }

        return list;
    }

    // =====================================
    // FIND BY ID
    // =====================================

    public Composer getById(int id) {

        String sql = "SELECT * FROM composer WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Composer composer = new Composer();

                composer.setId(rs.getInt("id"));
                composer.setName(rs.getString("name"));
                composer.setEmail(rs.getString("email"));
                composer.setPhone(rs.getString("phone"));
                composer.setStatus(rs.getString("status"));

                return composer;
            }

        } catch (Exception e) {
            System.out.println("Gagal menampilkan composer..!");
            e.printStackTrace();
        }

        return null;
    }

    
    //Cari composer
    public List<Composer> search(String keyword) {

        List<Composer> list = new ArrayList<>();

        String sql = "SELECT * FROM composer WHERE name LIKE ? OR email LIKE ?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Composer composer = new Composer();

                composer.setId(rs.getInt("id"));
                composer.setName(rs.getString("name"));
                composer.setEmail(rs.getString("email"));
                composer.setPhone(rs.getString("phone"));
                composer.setStatus(rs.getString("status"));

                list.add(composer);
            }

        } catch (Exception e) {
            System.out.println("Gagal menampilkan composer..!");
            e.printStackTrace();
        }

        return list;
    }
    
    //get Total Composer Aktif
    public int getTotalComposerAktif() {
        String sql ="SELECT COUNT(*) as total FROM composer WHERE status='Aktif'";

        try (
                Connection conn = DBHelper.connect();
                Statement stat = conn.createStatement();
                ResultSet rs = stat.executeQuery(sql)
            ) {

            if(rs.next()) {

                return rs.getInt("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    //Total composerPending
    public int getTotalComposerPending() {
        String sql ="SELECT COUNT(*) as total FROM composer WHERE status='Pending'";

        try (
                Connection conn = DBHelper.connect();
                Statement stat = conn.createStatement();
                ResultSet rs = stat.executeQuery(sql)
            ) {

            if(rs.next()) {
                return rs.getInt("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
    
    //Jumlah Composer
    public int getTotalComposer() {

    String sql = "SELECT COUNT(*) as total FROM composer";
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

