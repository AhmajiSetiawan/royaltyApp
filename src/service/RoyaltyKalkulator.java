/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author AhmajiST
 */
public class RoyaltyKalkulator {
    
    // hitung pendapatan royalty kotor/Bruto
    public double hitungGrossRoyalty(long totalStream, double ratePlay) {
        return totalStream * ratePlay;
    }

    // Hitung pendapatan bersih royalty
    public double hitungNetRoyalty(double grossRoyalty, double royaltyRate) {
        return grossRoyalty * royaltyRate;
    }

    // Hitung Pajak
    public double hitungPajak(double amount, double taxPersen) {
        return amount * taxPersen;
    }

    // Hitung Total Pencairan
    public double hitungTotalPencairan(double netRoyalty, double tax) {
        return netRoyalty - tax;
    }

    // format rupiah
    public String formatRupiah(double amount) {
        return String.format("Rp. %,.2f", amount);
    }

    // validasi jumlah negative
    public boolean validAmount(double amount) {
        return amount > 0;
    }

    // Hitung pencairan full
    public double hitungPencairan(
            long totalStream,
            double ratePlay,
            double royaltyRate,
            double taxPersen
    ) {

        double gross = hitungGrossRoyalty(totalStream, ratePlay);
        double net = hitungNetRoyalty(gross, royaltyRate);
        double tax = hitungPajak(net, taxPersen);

        return hitungTotalPencairan(net, tax);
    }

}
