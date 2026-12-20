package creditdecision;

import java.util.ArrayList;

/*
 * INHERITANCE
 *
 * CustomerPolicy sinifi PolicyControl sinifindan
 * extends ile miras almakta.
 *
 * POLYMORPHISM
 *
 * checkPolicies metodu musteri politikalarina
 * gore yeniden tanimlandi.
 */

public class CustomerPolicy extends PolicyControl {

    @Override
    public ArrayList<String> checkPolicies(
            CustomerApplication application,
            CustomerData customerData,
            double estimatedIncome,
            double creditLimit) {

        ArrayList<String> reasons = new ArrayList<>();

        // P001 - Yas kontrolu
        if (application.getAge() < 18) {
            reasons.add("P001 - Musteri 18 yasindan kucuk.");
        }

        // P002 - Guncel gecikme
        if (customerData.hasDelay()) {
            reasons.add("P002 - Guncel kredi gecikmesi bulunuyor.");
        }

        // P003 - Kanuni takip
        if (customerData.hasLegalFollowUp()) {
            reasons.add("P003 - Kanuni takip kaydi bulunuyor.");
        }

        // P004 - KKB skoru
        if (customerData.getKkbScore() < 1200) {
            reasons.add("P004 - KKB skoru 1200 altinda.");
        }

        return reasons;
    }
}