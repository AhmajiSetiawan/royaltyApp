/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

/**
 *
 * @author AhmajiST
 */
public class Contract {
    
    private int id;
    private Composer composer;
    private String kodeContract;
    private double royaltyRate;
    private LocalDate mulaiContract;
    private LocalDate akhirContract;
    private String status;

    
    public Contract() {
        
    }
    
    public Contract(
            int id,
            Composer composer,
            String kodeContract,
            double royaltyRate,
            LocalDate mulaiContract,
            LocalDate akhirContract,
            String status
    ) {
        
        this.id = id;
        this.composer = composer;
        this.kodeContract = kodeContract;
        this.royaltyRate = royaltyRate;
        this.mulaiContract = mulaiContract;
        this.akhirContract = akhirContract;
        this.status = status;
    
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Composer getComposer() {
        return composer;
    }

    public void setComposer(Composer composer) {
        this.composer = composer;
    }

    public String getKodeContract() {
        return kodeContract;
    }

    public void setKodeContract(String kodeContract) {
        this.kodeContract = kodeContract;
    }

    public double getRoyaltyRate() {
        return royaltyRate;
    }

    public void setRoyaltyRate(double royaltyRate) {
        this.royaltyRate = royaltyRate;
    }

    public LocalDate getMulaiContract() {
        return mulaiContract;
    }

    public void setMulaiContract(LocalDate mulaiContract) {
        this.mulaiContract = mulaiContract;
    }

    public LocalDate getAkhirContract() {
        return akhirContract;
    }

    public void setAkhirContract(LocalDate akhirContract) {
        this.akhirContract = akhirContract;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
    @Override
    public String toString() {

        return kodeContract;
    }
}
