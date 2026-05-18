/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBHelper;
import model.Contract;
import model.Composer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author AhmajiST
 */
public class ContractDao {
    
    //Save
    public boolean insert(Contract contract) {

        String sql =
                "INSERT INTO contracts(" +
                        "composer_id," +
                        "kode_contract," +
                        "royalty_rate," +
                        "mulai_contract," +
                        "akhir_contract," +
                        "status" +
                        ") VALUES(?,?,?,?,?,?)";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, contract.getComposer().getId());
            ps.setString(2, contract.getKodeContract());
            ps.setDouble(3, contract.getRoyaltyRate());
            ps.setDate(4, Date.valueOf( contract.getMulaiContract()));
            ps.setDate(5, Date.valueOf(contract.getAkhirContract()));
            ps.setString(6,contract.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    //update
    public boolean update(Contract contract) {

        String sql = "UPDATE contracts SET " +
                        "composer_id=?," +
                        "kode_contract=?," +
                        "royalty_rate=?," +
                        "mulai_contract=?," +
                        "akhir_contract=?," +
                        "status=? " +
                        "WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, contract.getComposer().getId());
            ps.setString(2, contract.getKodeContract());
            ps.setDouble(3, contract.getRoyaltyRate());
            ps.setDate(4, Date.valueOf(contract.getMulaiContract()));
            ps.setDate(5,Date.valueOf(contract.getAkhirContract()));
            ps.setString(6,contract.getStatus());
            ps.setInt(7,contract.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    //delete
    public boolean delete(int id) {

        String sql = "DELETE FROM contracts WHERE id=?";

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

    //Menampilkan semua
    public List<Contract> getAll() {

        List<Contract> list = new ArrayList<>();

        String sql = "SELECT * FROM contracts ORDER BY id DESC";

        try (
                Connection conn = DBHelper.connect();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {
                
                Contract contract = new Contract();
                Composer composer = new Composer();
                
                contract.setId(rs.getInt("id"));                
                composer.setId(rs.getInt("composer_id"));
                contract.setComposer(composer);
                contract.setKodeContract(rs.getString("kode_contract"));
                contract.setRoyaltyRate(rs.getDouble("royalty_rate"));
                contract.setMulaiContract(rs.getDate("mulai_contract").toLocalDate());
                contract.setAkhirContract(rs.getDate("akhir_contract").toLocalDate());
                contract.setStatus( rs.getString("status"));

                list.add(contract);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
    
    //Search 
    public List<Contract> search(String keyword) {

        List<Contract> list = new ArrayList<>();

        String sql = "SELECT * FROM contracts " +
                        "WHERE kode_contract LIKE ?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Contract contract = new Contract();
                Composer composer = new Composer();

                contract.setId(rs.getInt("id"));
                composer.setId(rs.getInt("composer_id"));
                contract.setKodeContract(rs.getString("kode_contract"));
                contract.setRoyaltyRate(rs.getDouble("royalty_rate"));
                contract.setMulaiContract( rs.getDate("mulai_contract").toLocalDate());
                contract.setAkhirContract(rs.getDate("akhir_contract").toLocalDate());
                contract.setStatus(rs.getString("status"));
                list.add(contract);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
    
    //search by id
    public Contract getById(int id) {

        String sql =
                "SELECT * FROM contracts WHERE id=?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs =ps.executeQuery();

            if (rs.next()) {

                Contract contract = new Contract();
                Composer composer = new Composer();

                contract.setId(rs.getInt("id"));
                composer.setId(rs.getInt("composer_id"));
                contract.setKodeContract(rs.getString("kode_contract"));
                contract.setRoyaltyRate(rs.getDouble("royalty_rate"));
                contract.setMulaiContract(rs.getDate("mulai_contract").toLocalDate());
                contract.setAkhirContract(rs.getDate("akhir_contract").toLocalDate());
                contract.setStatus(rs.getString("status"));

                return contract;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
    
    public int getTotalContractAktif() {

        String sql = "SELECT COUNT(*) as total FROM contracts WHERE status='Aktif'";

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
    
    //Total contract
    public int getTotalContract() {

    String sql = "SELECT COUNT(*) as total FROM contracts";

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
