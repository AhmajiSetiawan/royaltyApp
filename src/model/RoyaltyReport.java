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
public class RoyaltyReport {
    
    private int id;
    private Composer composer;
    private Asset asset;
    private String platform;
    private long totalStream;
    private double ratePlay;
    private double grossRoyalty;
    private Date reportDate;
    private String status;
    
    public RoyaltyReport() {
    
    }
    
    public RoyaltyReport(
           int id,
           Composer composer,
           Asset asset,
           String platform,
           long totalStream,
           double ratePlay,
           double grossRoyalty,
           Date reportDate,
           String status
    ) {
        
            this.id = id;
            this.composer = composer;
            this.asset = asset;
            this.platform = platform;
    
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

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public long getTotalStream() {
        return totalStream;
    }

    public void setTotalStream(long totalStream) {
        this.totalStream = totalStream;
    }

    public double getRatePlay() {
        return ratePlay;
    }

    public void setRatePlay(double ratePlay) {
        this.ratePlay = ratePlay;
    }

    public double getGrossRoyalty() {
        return grossRoyalty;
    }

    public void setGrossRoyalty(double grossRoyalty) {
        this.grossRoyalty = grossRoyalty;
    }

    public Date getReportDate() {
        return reportDate;
    }

    public void setReportDate(Date reportDate) {
        this.reportDate = reportDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public double calculateRoyalty() {

        return totalStream * ratePlay;
    }
    
    @Override
    public String toString() {

        return asset.getJudulLagu()
                + " - "
                + platform;
    }
}
