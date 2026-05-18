/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;


import config.DBHelper;
import model.Asset;
import model.Composer;
import model.RoyaltyReport;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author AhmajiST
 */
public class ReportDao {
    
    public boolean insert(RoyaltyReport report) {

        String sql = "INSERT INTO royalty_reports(" +
                        "composer_id," +
                        "asset_id," +
                        "platform," +
                        "total_stream," +
                        "rate_play," +
                        "gross_royalty," +
                        "report_date," +
                        "status" +
                        ") VALUES(?,?,?,?,?,?,?,?)";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setInt(1, report.getComposer().getId());
            ps.setInt(2, report.getAsset().getAssetId());
            ps.setString(3, report.getPlatform());
            ps.setLong(4, report.getTotalStream());
            ps.setDouble(5, report.getRatePlay());
            ps.setDouble(6, report.getGrossRoyalty());
            ps.setDate(7, new java.sql.Date(report.getReportDate().getTime()));
            ps.setString(8, report.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    //Update
    public boolean update(RoyaltyReport report) {

        String sql = "UPDATE royalty_reports SET " +
                        "composer_id=?," +
                        "asset_id=?," +
                        "platform=?," +
                        "total_stream=?," +
                        "rate_play=?," +
                        "gross_royalty=?," +
                        "report_date=?," +
                        "status=? " +
                        "WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {
            ps.setInt(1,report.getComposer().getId());
            ps.setInt(2, report.getAsset().getAssetId());
            ps.setString(3, report.getPlatform());
            ps.setLong( 4, report.getTotalStream());
            ps.setDouble(5, report.getRatePlay());
            ps.setDouble(6, report.getGrossRoyalty());
            ps.setDate(7, new java.sql.Date(report.getReportDate().getTime()));
            ps.setString(8, report.getStatus());
            ps.setInt(9, report.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    //Delete 
     public boolean delete(int id) {

        String sql =
                "DELETE FROM royalty_reports WHERE id=?";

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
     
      public List<RoyaltyReport> search(String keyword) {

        List<RoyaltyReport> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM royalty_reports " +
                        "WHERE platform LIKE ?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    "%" + keyword + "%"
            );

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                RoyaltyReport report = new RoyaltyReport();

                Composer composer = new Composer();
                Asset asset = new Asset();
                
                composer.setId(rs.getInt("composer_id"));
                asset.setId(rs.getInt("asset_id"));
                report.setId(rs.getInt("id"));
                report.setComposer(composer);
                report.setAsset(asset);
                report.setPlatform(rs.getString("platform"));
                report.setTotalStream(rs.getLong("total_stream"));
                report.setRatePlay(rs.getDouble("rate_play"));
                report.setGrossRoyalty(rs.getDouble("gross_royalty"));
                report.setReportDate(rs.getDate("report_date"));
                report.setStatus(rs.getString("status"));

                list.add(report);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

     
     //getAll
     public List<RoyaltyReport> getAll() {

        List<RoyaltyReport> list = new ArrayList<>();

        String sql = "SELECT * FROM royalty_reports ORDER BY id DESC";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                RoyaltyReport report = new RoyaltyReport();
                Composer composer = new Composer();
              
                composer.setId(rs.getInt("composer_id"));
                Asset asset = new Asset();
                asset.setId(rs.getInt("asset_id"));
                report.setId( rs.getInt("id"));
                report.setComposer(composer);
                report.setAsset(asset);
                report.setPlatform(rs.getString("platform"));
                report.setTotalStream(rs.getLong("total_stream"));
                report.setRatePlay(rs.getDouble("rate_play"));
                report.setGrossRoyalty(rs.getDouble("gross_royalty"));
                report.setReportDate(rs.getDate("report_date"));
                report.setStatus(rs.getString("status"));

                list.add(report);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
     
     //getById
     public RoyaltyReport getById(int id) {

        String sql = "SELECT * FROM royalty_reports WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                RoyaltyReport report = new RoyaltyReport();
                Composer composer = new Composer();
                composer.setId(rs.getInt("composer_id"));
                Asset asset = new Asset();
                asset.setId(rs.getInt("asset_id"));
                report.setId(rs.getInt("id"));
                report.setComposer(composer);
                report.setAsset(asset);
                report.setPlatform(rs.getString("platform"));
                report.setTotalStream(rs.getLong("total_stream"));
                report.setRatePlay(rs.getDouble("rate_play"));
                report.setGrossRoyalty(rs.getDouble("gross_royalty"));
                report.setReportDate(rs.getDate("report_date"));
                report.setStatus(rs.getString("status"));

                return report;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
     
     public double getTotalRoyalty() {

        String sql = "SELECT SUM(gross_royalty) as total " +
                        "FROM royalty_reports";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if(rs.next()) {

                return rs.getDouble("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
     
     public long getTotalStream() {

        String sql ="SELECT SUM(total_stream) as total " +
                        "FROM royalty_reports";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            if(rs.next()) {

                return rs.getLong("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
     
     //Hitung pending 
     public int getPendingCount() {

        String sql ="SELECT COUNT(*) as total " +
                        "FROM royalty_reports " +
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
     
     //Total Report
    public int getTotalReport() {

        String sql = "SELECT COUNT(*) as total FROM royalty_reports";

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
    
    //Total Pendapatan kotor
    public double getTotalGrossRoyalty() {

        String sql = "SELECT SUM(gross_royalty) as total FROM royalty_reports";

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

