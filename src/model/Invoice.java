/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


import java.util.Date;
/**
 *
 * @author AhmajiST
 */



public class Invoice {

    private int id;
    private Payout payout;
    private String noInvoice;
    private Date invoiceDate;
    private String notes;


    public Invoice() {
    }

    public Invoice(int id, Payout payout, String noInvoice, Date invoiceDate, String notes) {

        this.id = id;
        this.payout = payout;
        this.noInvoice = noInvoice;
        this.invoiceDate = invoiceDate;
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Payout getPayout() {
        return payout;
    }

    public void setPayout(Payout payout) {
        this.payout = payout;
    }

    public String getNoInvoice() {
        return noInvoice;
    }

    public void setNoInvoice(String noInvoice) {
        this.noInvoice = noInvoice;
    }

    public Date getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Date invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }


    public String generateInvoiceNumber() {

        return "INV-" + System.currentTimeMillis();
    }


    @Override
    public String toString() {

        return noInvoice;
    }
}

