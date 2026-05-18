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
public class Asset {
    
    private int id;
    private Composer composer;
    private Contract contract;
    private String judulLagu;
    private String genre;
    private String platform;
    private LocalDate tanggalRelease;
    private String status;
    
    public Asset() {
    
    }
    
    public Asset(
            int id,
            Contract contract, 
            String judulLagu,
            String genre,
            String platform,
            LocalDate tanggalRelease,
            String status
    ) {
      
        this.id = id;
        this.contract = contract;
        this.judulLagu = judulLagu;
        this.genre = genre;
        this.platform = platform;
        this.tanggalRelease = tanggalRelease;
        this.status = status;
    }
    
     public int getAssetId() {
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

    public Contract getContract() {
        return contract;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public String getJudulLagu() {
        return judulLagu;
    }

    public void setJudulLagu(String judulLagu) {
        this.judulLagu = judulLagu;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public LocalDate getTanggalRelease() {
        return tanggalRelease;
    }

    public void setTanggalRelease(LocalDate tanggalRelease) {
        this.tanggalRelease = tanggalRelease;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
     @Override
    public String toString() {

        return judulLagu;
    }
}
