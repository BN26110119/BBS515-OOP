package creditdecision;

/*
 * KREDI LIMIT HESAPLAMA
 *
 * Musterinin tahmini gelirinden asgari gecim tutari
 * ve mevcut kredi yukumlulukleri dusulerek
 * odeyebilecegi taksit tutari hesaplanir.
 *
 * Asgari Gecim Tutari = Tahmini Gelir * 0.30
 *
 * Odeyebilecegi Taksit Tutari =
 * Tahmini Gelir - (Asgari Gecim Tutari
 * + Mevcut Aylik Taksitler
 * + Kredi Karti Riski * 0.30
 * + KMH Riski * 0.20)
 *
 * Kredi Limiti = Odeyebilecegi Taksit Tutari * 12
 */

public class LimitCalculation {

    public double calculateLimit(
            double estimatedIncome,
            CustomerData customerData) {

        // Asgari gecim tutari
        double livingExpense = estimatedIncome * 0.30;

        // Toplam aylik yukumlulukler
        double totalObligations =
                customerData.getTotalMonthlyInstallment()
                + customerData.getCreditCardRisk() * 0.30
                + customerData.getOverdraftRisk() * 0.20;

        // Odeyebilecegi taksit tutari
        double affordableInstallment =
                estimatedIncome - (livingExpense + totalObligations);

        // Kredi limiti hesaplama
        double creditLimit = affordableInstallment * 12;

        // Negatif limit olusmasini engelle
        return Math.max(0, creditLimit);
    }
}