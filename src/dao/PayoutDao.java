/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;


import config.DBHelper;
import model.Composer;
import model.Payout;
import model.RoyaltyReport;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author AhmajiST
 */
public class PayoutDao {
    
    //Simpan
    public boolean insert(Payout payout) {
    
    String sql = "INSERT INTO payouts(" +
                        "report_id," +
                        "composer_id," +
                        "gross_royalty," +
                        "payout_amount," +
                        "payment_methode," +
                        "payout_date," +
                        "status" +
                        ") VALUES(?,?,?,?,?,?,?)";
    try(
        Connection conn = DBHelper.connect();
        PreparedStatement ps = conn.prepareStatement(sql);

    ) {
        ps.setInt(1, payout.getReport().getId());
        ps.setInt(2, payout.getComposer().getId());
        ps.setDouble(3, payout.getGrossRoyalty());
        ps.setDouble(4, payout.getPayoutAmount());
        ps.setString(5, payout.getPaymentMethode());
        ps.setDate(6, new java.sql.Date(payout.getPayoutDate().getTime()));
        ps.setString(7, payout.getStatus());

        return ps.executeUpdate() > 0;

    }catch(Exception e){
        
        e.printStackTrace();
        
        }
    return false;
    }
    
    //Update
    public boolean update(Payout payout) {

        String sql = "UPDATE payouts SET " +
                        "report_id=?," +
                        "composer_id=?," +
                        "gross_royalty=?," +
                        "payout_amount=?," +
                        "payment_methode=?," +
                        "payout_date=?," +
                        "status=? " +
                        "WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, payout.getReport().getId());
            ps.setInt(2, payout.getComposer().getId());
            ps.setDouble(3, payout.getGrossRoyalty());
            ps.setDouble(4, payout.getPayoutAmount());
            ps.setString(5, payout.getPaymentMethode());
            ps.setDate(6, new java.sql.Date(payout.getPayoutDate().getTime()));
            ps.setString(7, payout.getStatus());
            ps.setInt(8, payout.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    //Delete
     public boolean delete(int id) {

        String sql = "DELETE FROM payouts WHERE id=?";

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
     
     //Tampilkan smeua
     public List<Payout> getAll() {

        List<Payout> list = new ArrayList<>();

        String sql = "SELECT * FROM payouts ORDER BY id DESC";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                Payout payout = new Payout();

                RoyaltyReport report = new RoyaltyReport();
                Composer composer = new Composer();

                report.setId(rs.getInt("report_id"));
                composer.setId(rs.getInt("composer_id"));
                payout.setId(rs.getInt("id"));
                payout.setGrossRoyalty(rs.getDouble("gross_royalty"));
                payout.setPayoutAmount(rs.getDouble("payout_amount"));
                payout.setPaymentMethode(rs.getString("payment_methode"));
                payout.setPayoutDate(rs.getDate("payout_date"));
                payout.setStatus(rs.getString("status"));
                payout.setReport(report);
                payout.setComposer(composer);

                list.add(payout);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
     
     //Tampilkan ById
      public Payout getById(int id) {

        String sql = "SELECT * FROM payouts WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs =ps.executeQuery();

            if (rs.next()) {

                Payout payout = new Payout();

                RoyaltyReport report = new RoyaltyReport();
                Composer composer = new Composer();

                report.setId(rs.getInt("report_id"));
                composer.setId(rs.getInt("composer_id"));
                payout.setId(rs.getInt("id"));
                payout.setGrossRoyalty(rs.getDouble("gross_royalty"));
                payout.setPayoutAmount(rs.getDouble("payout_amount"));
                payout.setPaymentMethode(rs.getString("payment_methode"));
                payout.setPayoutDate(rs.getDate("payout_date"));
                payout.setStatus(rs.getString("status"));
                payout.setReport(report);
                payout.setComposer(composer);

                return payout;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
      
      //Search
      public List<Payout> search(String keyword) {

        List<Payout> list = new ArrayList<>();

        String sql = "SELECT * FROM payouts " +
                     "WHERE payment_methode LIKE ?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Payout payout = new Payout();
                RoyaltyReport report = new RoyaltyReport();
                Composer composer = new Composer();
                
                report.setId(rs.getInt("report_id"));
                composer.setId(rs.getInt("composer_id"));
                payout.setId(rs.getInt("id"));
                payout.setGrossRoyalty(rs.getDouble("gross_royalty"));
                payout.setPayoutAmount(rs.getDouble("payout_amount"));
                payout.setPaymentMethode(rs.getString("payment_methode"));
                payout.setPayoutDate(rs.getDate("payout_date"));
                payout.setStatus(rs.getString("status"));
                payout.setReport(report);
                payout.setComposer(composer);

                list.add(payout);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
      
      //Total Payout
      public int getTotalPayout() {

        String sql = "SELECT SUM(payout_amount) as total " +
                        "FROM payouts";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if(rs.next()) {

                return rs.getInt("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
      
      //Total Payout Succsess
       public int getSuccessPayout() {

        String sql = "SELECT COUNT(*) as total " +
                      "FROM payouts " +
                      "WHERE status='Success'";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if(rs.next()) {

                return rs.getInt("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
       //Total Pending 
       public int getPendingPayout() {

        String sql = "SELECT COUNT(*) as total " +
                     "FROM payouts " +
                     "WHERE status='Pending'";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if(rs.next()) {

                return rs.getInt("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
       
    //Total Pencairan
    public double getTotalPencairan() {

        String sql = "SELECT SUM(payout_amount) as total FROM payouts";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if (rs.next()) {

                return rs.getDouble("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
    
}

