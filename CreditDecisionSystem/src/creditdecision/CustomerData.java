package creditdecision;

/*
 * ENCAPSULATION
 * 
 * Musterinin KKB (Kredi Kayit Burosu) verileri private olarak tanimlandi.
 * Bu verilere getter ve setter metotlari araciligiyla kontrollu erisim yapilmasi saglandi.
 */

public class CustomerData {

    // KKB verileri
    private int kkbScore;
    private boolean hasDelay;
    private boolean hasLegalFollowUp;
    private double totalLoanBalance;
    private double totalMonthlyInstallment;
    private double creditCardRisk;
    private double overdraftRisk;

    // Baslangic KKB verileri
    public CustomerData() {
        kkbScore = 1450;
        hasDelay = false;
        hasLegalFollowUp = false;
        totalLoanBalance = 150000;
        totalMonthlyInstallment = 8500;
        creditCardRisk = 20000;
        overdraftRisk = 5000;
    }

    // Getter ve Setter metotlari

    public int getKkbScore() {
        return kkbScore;
    }

    public void setKkbScore(int kkbScore) {
        if (kkbScore < 0 || kkbScore > 1900) {
            throw new IllegalArgumentException("Gecersiz KKB skoru.");
        }
        this.kkbScore = kkbScore;
    }

    public boolean hasDelay() {
        return hasDelay;
    }

    public void setHasDelay(boolean hasDelay) {
        this.hasDelay = hasDelay;
    }

    public boolean hasLegalFollowUp() {
        return hasLegalFollowUp;
    }

    public void setHasLegalFollowUp(boolean hasLegalFollowUp) {
        this.hasLegalFollowUp = hasLegalFollowUp;
    }

    public double getTotalLoanBalance() {
        return totalLoanBalance;
    }

    public void setTotalLoanBalance(double totalLoanBalance) {
        this.totalLoanBalance = totalLoanBalance;
    }

    public double getTotalMonthlyInstallment() {
        return totalMonthlyInstallment;
    }

    public void setTotalMonthlyInstallment(double totalMonthlyInstallment) {
        this.totalMonthlyInstallment = totalMonthlyInstallment;
    }

    public double getCreditCardRisk() {
        return creditCardRisk;
    }

    public void setCreditCardRisk(double creditCardRisk) {
        this.creditCardRisk = creditCardRisk;
    }

    public double getOverdraftRisk() {
        return overdraftRisk;
    }

    public void setOverdraftRisk(double overdraftRisk) {
        this.overdraftRisk = overdraftRisk;
    }
}