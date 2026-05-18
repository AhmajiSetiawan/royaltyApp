/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;


import dao.AccountDAO;
import dao.AssetDao;
import dao.ComposerDao;
import dao.ContractDao;
import dao.InvoiceDao;
import dao.PayoutDao;
import dao.ReportDao;
/**
 *
 * @author AhmajiST
 */
public class DashboardService {
    
    //Dao 
    private final ComposerDao composerDAO =  new ComposerDao();

    private final AccountDAO accountDAO = new AccountDAO();

    private final ContractDao contractDAO = new ContractDao();

    private final AssetDao assetDAO = new AssetDao();

    private final ReportDao reportDAO = new ReportDao();

    private final PayoutDao payoutDAO = new PayoutDao();

    private final InvoiceDao invoiceDao = new InvoiceDao();
    
    //Composer
    public int getTotalComposer() {
        return composerDAO.getTotalComposer();
    }

    public int getTotalComposerAktif() {
        return composerDAO.getTotalComposerAktif();
    }

    public int getTotalComposerPending() {
        return composerDAO.getTotalComposerPending();
    }
    
    //Account
    public int getTotalAccount() {
        return accountDAO.getTotalAccount();
    }

    public int getTotalAdmin() {
        return accountDAO.getTotalAdmin();
    }

    public int getTotalAccountAktif() {
        return accountDAO.getTotalAccountAktif();
    }
    
    //Contract
    public int getTotalContract() {

        return contractDAO.getTotalContract();
    }

    public int getTotalContractAktif() {

        return contractDAO.getTotalContractAktif();
    }

    //Asset
     public int getTotalAsset() {
        return assetDAO.getTotalAsset();
    }
     
    //RoyaltyReport
     public int getTotalReport() {

        return reportDAO.getTotalReport();
    }

    public double getTotalGrossRoyalty() {

        return reportDAO.getTotalGrossRoyalty();
    }

    //penciaran
     public int getTotalPayout() {
        return payoutDAO.getTotalPayout();
    }

    public double getTotalPencairan() {
        return payoutDAO.getTotalPencairan();
    }
    
    //invoice
     public int getTotalInvoice() {
        return invoiceDao.getTotalInvoice();
    }
     
    //Format Rupaih
      public String formatRupiah(double amount) {

        return String.format(
                "Rp. %,.2f",
                amount
        );
    }
}
