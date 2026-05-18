/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBHelper;
import model.Invoice;
import model.Payout;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author AhmajiST
 */
public class InvoiceDao {
    
    //Simpan Invoice
    public boolean simpanInvoice(Invoice invoice) {
    
        String sql = "INSERT INTO invoices(payout_id, no_invoice, invoice_date, notes) VALUES(?,?,?,?)";
        
        try(
            Connection conn = DBHelper.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
        
            ps.setInt(1, invoice.getPayout().getId());
            ps.setString(2,invoice.getNoInvoice());
            ps.setDate(3, new java.sql.Date(invoice.getInvoiceDate().getTime()));
            ps.setString(4,invoice.getNotes());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    //Update Invoice
    public boolean updateInvoice(Invoice invoice) {
        
        String sql = "UPDATE invoices SET payout_id=?, no_invoice=?, invoice_date=?, notes=? WHERE id=?";
        
        try(
            Connection conn = DBHelper.connect(); 
            PreparedStatement ps = conn.prepareStatement(sql);
           ) {
            
            ps.setInt(1, invoice.getPayout().getId());
            ps.setString(2, invoice.getNoInvoice());
            ps.setDate(3, new java.sql.Date(invoice.getInvoiceDate().getTime()));
            ps.setString(4, invoice.getNotes());
            ps.setInt(5,invoice.getId());

            return ps.executeUpdate() > 0;
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    return false;
    }
    
    //Delete Invoice
    public boolean deleteInvoice(int id) {
        
        String sql = "DELETE FROM invoices WHERE id=?";
        
        try(
            Connection conn = DBHelper.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setInt(1, id);
            
            return ps.executeUpdate() > 0;
        } catch(Exception e) {
            e.printStackTrace();
        
        }
    
    return false;
    }
    
    //Tampilkan semua invoice
    public List<Invoice> getAll() {
        
        List<Invoice> list = new ArrayList<>();
        
        String sql = "SELECT * FROM invoices ORDER BY id DESC";
        
        try(
            Connection conn = DBHelper.connect();
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery(sql);
        ) {
            
            while(rs.next()) {
                
                Invoice invoice =new Invoice();

                Payout payout = new Payout();

                payout.setId(rs.getInt("payout_id"));
                invoice.setId(rs.getInt("id"));
                invoice.setPayout(payout);
                invoice.setNoInvoice(rs.getString("no_invoice"));
                invoice.setInvoiceDate(rs.getDate("invoice_date"));
                invoice.setNotes(rs.getString("notes"));

                list.add(invoice);
            }

        } catch(Exception e) {
            
          e.printStackTrace();
        }
        
         return list;
   }
    
    //Tampilkan berdasarkan Id
    public Invoice getInvoiceById(int id) {
        
        String sql = "SELECT * FROM invoices WHERE id=?";
        
        try(
             Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Invoice invoice = new Invoice();

                Payout payout = new Payout();

                payout.setId(rs.getInt("payout_id"));
                invoice.setId(rs.getInt("id"));
                invoice.setPayout(payout);
                invoice.setNoInvoice(rs.getString("no_invoice"));
                invoice.setInvoiceDate(rs.getDate("invoice_date"));
                invoice.setNotes(rs.getString("notes"));

                return invoice;
            }
        
        }catch(Exception e) {
            e.printStackTrace();
        
        }
    
    return null;
    }
    
    //Searching invoice
    public List<Invoice> searchInvoice(String keyword) {

        List<Invoice> list = new ArrayList<>();

        String sql = "SELECT * FROM invoices WHERE no_invoice LIKE ?";

        try (
                Connection conn = DBHelper.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Invoice invoice = new Invoice();

                Payout payout = new Payout();
                
                payout.setId(rs.getInt("payout_id"));
                invoice.setId(rs.getInt("id"));
                invoice.setPayout(payout);
                invoice.setNoInvoice(rs.getString("no_invoice"));
                invoice.setInvoiceDate(rs.getDate("invoice_date"));
                invoice.setNotes(rs.getString("notes"));

                list.add(invoice);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
    
    //Total Invoice
    public int getTotalInvoice() {

        String sql = "SELECT COUNT(*) as total FROM invoices";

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
}
