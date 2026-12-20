package creditdecision;

import java.util.ArrayList;

/*
 * INHERITANCE
 *
 * FinancialPolicy sinifi PolicyControl sinifindan
 * extends ile miras almaktadir.
 *
 * POLYMORPHISM
 *
 * checkPolicies metodu finansal politikalara
 * gore yeniden tanimlanmistir.
 */

public class FinancialPolicy extends PolicyControl {

    @Override
    public ArrayList<String> checkPolicies(
            CustomerApplication application,
            CustomerData customerData,
            double estimatedIncome,
            double creditLimit) {

        ArrayList<String> reasons = new ArrayList<>();

        // P005 - Gelir yeterliligi
        if (estimatedIncome < 20000) {
            reasons.add("P005 - Tahmini gelir 20000 TL altinda.");
        }

        // P006 - Kredi limiti
        if (creditLimit <= 0) {
            reasons.add("P006 - Kullanilabilir kredi limiti bulunamadi.");
        }

        return reasons;
    }
}