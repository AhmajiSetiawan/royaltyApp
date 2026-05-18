/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBHelper;
import model.Asset;
import model.Composer;
import model.Contract;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author AhmajiST
 */
public class AssetDao {
    
    public boolean insert(Asset asset) {

    String sql = "INSERT INTO assets(composer_id, contract_id, judul_lagu, genre, "
            + "platform, tanggal_release, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (
        Connection conn = DBHelper.connect();
        PreparedStatement ps = conn.prepareStatement(sql)
    ) {

        ps.setInt(1, asset.getComposer().getId());
        ps.setInt(2, asset.getContract().getId());
        ps.setString(3, asset.getJudulLagu());
        ps.setString(4, asset.getGenre());
        ps.setString(5, asset.getPlatform());
        ps.setDate(6, Date.valueOf(asset.getTanggalRelease()));
        ps.setString(7, asset.getStatus());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
    
     public boolean update(Asset asset) {

        String sql = "UPDATE assets SET " +
                        "composer_id=?," +
                        "contract_id=?," +
                        "judul_lagu=?," +
                        "genre=?," +
                        "platform=?," +
                        "tanggal_release=?," +
                        "status=? " +
                        "WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, asset.getComposer().getId());
            ps.setInt(2, asset.getContract().getId());
            ps.setString(3, asset.getJudulLagu());
            ps.setString(4, asset.getGenre());
            ps.setString(5, asset.getPlatform());
            ps.setDate(6, Date.valueOf(asset.getTanggalRelease()));
            ps.setString(7,asset.getStatus());
            ps.setInt(8, asset.getAssetId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
     
     //Delete
     public boolean delete(int id) {

        String sql = "DELETE FROM assets WHERE id=?";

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
     
     
     //Get ALL
     public List<Asset> getAll() {
         
        List<Asset> list = new ArrayList<>();
        

        String sql = "SELECT * FROM assets ORDER BY id DESC";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                Asset asset = new Asset();
                Composer composer = new Composer();
                Contract contract = new Contract();
                
                asset.setId(rs.getInt("id"));
                composer.setId(rs.getInt("composer_id"));
                asset.setComposer(composer);
                contract.setId(rs.getInt("contract_id"));
                asset.setContract(contract);
                asset.setJudulLagu(rs.getString("judul_lagu"));
                asset.setGenre(rs.getString("genre"));
                asset.setPlatform(rs.getString("platform"));
                asset.setTanggalRelease(rs.getDate("tanggal_release").toLocalDate());
                asset.setStatus(rs.getString("status"));

                list.add(asset);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
     
     //Search
     public List<Asset>search(String keyword) {

        List<Asset> list = new ArrayList<>();

        String sql = "SELECT * FROM assets WHERE judul_lagu LIKE ?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Asset asset = new Asset();
                Composer composer = new Composer();
                Contract contract = new Contract();
                
                asset.setId(rs.getInt("id"));
                composer.setId(rs.getInt("composer_id"));
                asset.setComposer(composer);
                contract.setId(rs.getInt("contract_id"));
                asset.setContract(contract);
                asset.setJudulLagu(rs.getString("judul_lagu"));
                asset.setGenre(rs.getString("genre"));
                asset.setPlatform(rs.getString("platform"));
                asset.setTanggalRelease(rs.getDate("tanggal_release").toLocalDate());
                asset.setStatus(rs.getString("status"));

                list.add(asset);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
     
     //getById
      public Asset getById(int id) {

        String sql = "SELECT * FROM assets WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Asset asset = new Asset();
                Composer composer = new Composer();
                Contract contract = new Contract();

                asset.setId(rs.getInt("id"));
                composer.setId(rs.getInt("composer_id"));
                asset.setComposer(composer);
                contract.setId(rs.getInt("contract_id"));
                asset.setContract(contract);
                asset.setJudulLagu(rs.getString("judul_lagu"));
                asset.setGenre(rs.getString("genre"));
                asset.setPlatform(rs.getString("platform"));
                asset.setTanggalRelease(rs.getDate("tanggal_release").toLocalDate());
                asset.setStatus(rs.getString("status"));

                return asset;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
      
    // total asset
    public int getTotalAsset() {

        String sql = "SELECT COUNT(*) as total FROM assets";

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
