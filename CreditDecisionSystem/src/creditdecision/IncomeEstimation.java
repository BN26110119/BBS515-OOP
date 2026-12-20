package creditdecision;

/*
 * GELIR TAHMIN MODELI
 *
 * Musterinin beyan ettigi gelir, meslek ve yas
 * bilgileri kullanilarak tahmini aylik gelir hesaplanir.
 *
 * Tahmini Gelir = Beyan Edilen Gelir
 *                * Meslek Katsayisi
 *                * Yas Katsayisi
 */

public class IncomeEstimation {

    public double estimateIncome(CustomerApplication application) {

        // Musterinin basvuru bilgilerini aliyoruz
        double declaredIncome = application.getDeclaredIncome();
        int profession = application.getProfession();
        int age = application.getAge();

        // Meslek katsayisi
        double professionCoefficient;

        switch (profession) {

            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                professionCoefficient = 1.0;
                break;

            case 6:
                professionCoefficient = 0.75;
                break;

            default:
                throw new IllegalArgumentException(
                        "Gecersiz meslek secimi."
                );
        }

        // Yas katsayisi
        double ageCoefficient;

        if (age < 18) {
            ageCoefficient = 0.0;

        } else if (age < 25) {
            ageCoefficient = 0.80;

        } else if (age < 40) {
            ageCoefficient = 0.90;

        } else {
            ageCoefficient = 1.0;
        }

        // Tahmini gelir hesaplama
        double estimatedIncome =
                declaredIncome * professionCoefficient * ageCoefficient;

        return estimatedIncome;
    }
}