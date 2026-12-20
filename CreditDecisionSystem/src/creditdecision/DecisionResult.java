package creditdecision;

import java.util.ArrayList;

/*
 * KREDI KARAR SONUCU
 *
 * Gelir tahmini ve kredi limiti hesaplanir.
 * Politika kurallari kontrol edilir.
 * Basvuru sonucu ONAY veya RET olarak yazdirilir.
 *
 * POLYMORPHISM (COK BICIMLILIK)
 *
 * CustomerPolicy ve FinancialPolicy nesneleri
 * ortak PolicyControl turunde kullanilir.
 * Ayni metot farkli politika kontrollerini calistirir.
 */

public class DecisionResult {

    public void evaluate(CustomerApplication application) {

        // KKB verilerini olustur
        CustomerData customerData = new CustomerData();

                /*
         * KKB VERILERINI SETTER METOTLARI ILE DEGISTIREREK FARKLI SENARYOLARI GORME AMACLI EKLENMIS BLOKTUR. (Encapsulation)
		*/
        
         customerData.setKkbScore(950);
         customerData.setHasDelay(true);
         customerData.setHasLegalFollowUp(true);
         customerData.setTotalLoanBalance(250000);
         customerData.setTotalMonthlyInstallment(15000);
         customerData.setCreditCardRisk(40000);
         customerData.setOverdraftRisk(10000);
         

        // Gelir tahmini
        IncomeEstimation incomeModel = new IncomeEstimation();

        double estimatedIncome =
                incomeModel.estimateIncome(application);

        // Kredi limiti hesaplama
        LimitCalculation limitModel = new LimitCalculation();

        double creditLimit =
                limitModel.calculateLimit(
                        estimatedIncome, customerData);

        // POLYMORPHISM
        PolicyControl[] policies = {
                new CustomerPolicy(),
                new FinancialPolicy()
        };

        // Ret gerekcelerini topla
        ArrayList<String> rejectionReasons = new ArrayList<>();

        for (PolicyControl policy : policies) {

            rejectionReasons.addAll(
                    policy.checkPolicies(
                            application,
                            customerData,
                            estimatedIncome,
                            creditLimit
                    )
            );
        }

        // Sonuclari yazdir
        System.out.println("\n========================================");
        System.out.println("          KREDI BASVURU SONUCU");
        System.out.println("========================================");

        System.out.println("Musteri: " + application.getFullName());

        System.out.printf(
                "Tahmini Aylik Gelir: %.2f TL%n",
                estimatedIncome
        );

        if (rejectionReasons.isEmpty()) {

            System.out.println("\nKARAR: ONAY");

            System.out.printf(
                    "Kullanilabilir Kredi Limiti: %.2f TL%n",
                    creditLimit
            );

        } else {

            System.out.println("\nKARAR: RET");

            System.out.println("\nRet Nedenleri:");

            for (String reason : rejectionReasons) {
                System.out.println("- " + reason);
            }
        }

        System.out.println("========================================");
    }
}
