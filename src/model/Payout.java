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
public class Payout {
    
    private int id;
    private RoyaltyReport report;
    private Composer composer;
    private double grossRoyalty;
    private double payoutAmount;
    private String paymentMethode;
    private Date payoutDate;
    private String status;
   
    public Payout() {
    
    }
    
    public Payout(
            int id,
            RoyaltyReport report,
            Composer composer,
            double grossRoyalty,
            double payoutAmount,
            String paymentMethode,
            Date payoutDate,
            String status
    ) {
            this.id = id;
            this.report = report;
            this.composer = composer;
            this.grossRoyalty = grossRoyalty;
            this.payoutAmount = payoutAmount;
            this.paymentMethode = paymentMethode;
            this.payoutDate = payoutDate;
            this.status = status;
    
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public RoyaltyReport getReport() {
        return report;
    }

    public void setReport(RoyaltyReport report) {
        this.report = report;
    }

    public Composer getComposer() {
        return composer;
    }

    public void setComposer(Composer composer) {
        this.composer = composer;
    }

    public double getGrossRoyalty() {
        return grossRoyalty;
    }

    public void setGrossRoyalty(double grossRoyalty) {
        this.grossRoyalty = grossRoyalty;
    }

    public double getPayoutAmount() {
        return payoutAmount;
    }

    public void setPayoutAmount(double payoutAmount) {
        this.payoutAmount = payoutAmount;
    }

    public String getPaymentMethode() {
        return paymentMethode;
    }

    public void setPaymentMethode(String paymentMethode) {
        this.paymentMethode = paymentMethode;
    }

    public Date getPayoutDate() {
        return payoutDate;
    }

    public void setPayoutDate(Date payoutDate) {
        this.payoutDate = payoutDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public double calculateNetPayout(double adminFee) {

        return grossRoyalty - adminFee;
    }
    
     @Override
    public String toString() {

        return composer.getName()
                + " - "
                + payoutAmount;
    }
}
