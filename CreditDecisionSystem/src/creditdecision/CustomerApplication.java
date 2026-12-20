package creditdecision;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/*
 * ENCAPSULATION
 *
 * Musterinin basvuru bilgileri private degiskenlerde tutuldu.
 * Bu bilgilere getter metotlari araciligiyla erisim saglandi.
 * Yas hesaplamasi da bu sinif icerisinde gerceklestirildi.
 */

public class CustomerApplication {

    // Musteri basvuru bilgileri
    private String fullName;
    private double declaredIncome;
    private LocalDate birthDate;
    private int profession;

    // Konsoldan veri almak icin
    private Scanner scanner = new Scanner(System.in);

    // Basvuru islemini baslatan metot
    public void start() {

        System.out.println("========================================");
        System.out.println("       KREDI KARAR DESTEK SISTEMI");
        System.out.println("========================================");

        // Ad Soyad
        System.out.print("Ad Soyad: ");
        fullName = scanner.nextLine().trim();

        while (fullName.isEmpty()) {
            System.out.print("Ad Soyad bos olamaz. Tekrar giriniz: ");
            fullName = scanner.nextLine().trim();
        }

        // Beyan edilen gelir
        while (true) {

            System.out.print("Beyan Edilen Aylik Gelir: ");

            try {
                declaredIncome = Double.parseDouble(
                        scanner.nextLine().trim()
                );

                if (!Double.isFinite(declaredIncome)
                        || declaredIncome < 0) {

                    System.out.println("Gecerli bir gelir giriniz.");
                    continue;
                }

                break;

            } catch (NumberFormatException e) {
                System.out.println("Lutfen sayisal bir deger giriniz.");
            }
        }

        // Dogum tarihi
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);

        while (true) {

            System.out.print("Dogum Tarihi (GG.AA.YYYY): ");

            try {
                birthDate = LocalDate.parse(
                        scanner.nextLine().trim(), formatter
                );

                if (birthDate.isAfter(LocalDate.now())) {
                    System.out.println("Dogum tarihi gelecekte olamaz.");
                    continue;
                }

                break;

            } catch (DateTimeParseException e) {
                System.out.println("Gecersiz tarih formati.");
            }
        }

        // Meslek secimi
        System.out.println("\nMesleginizi Seciniz:");
        System.out.println("1 - Doktor");
        System.out.println("2 - Avukat");
        System.out.println("3 - Muhendis");
        System.out.println("4 - Pilot");
        System.out.println("5 - Ust Duzey Yonetici");
        System.out.println("6 - Diger");

        while (true) {

            System.out.print("Seciminiz: ");

            try {
                profession = Integer.parseInt(
                        scanner.nextLine().trim()
                );

                if (profession >= 1 && profession <= 6) {
                    break;
                }

                System.out.println("1 ile 6 arasinda secim yapiniz.");

            } catch (NumberFormatException e) {
                System.out.println("Lutfen sayisal bir secim yapiniz.");
            }
        }

        System.out.println("\n========================================");
        System.out.println("       BASVURU BILGILERI ALINDI");
        System.out.println("========================================");
     // Kredi degerlendirme surecini baslat
        DecisionResult decision = new DecisionResult();
        decision.evaluate(this);
    }

    // Getter metotlari

    public String getFullName() {
        return fullName;
    }

    public double getDeclaredIncome() {
        return declaredIncome;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public int getProfession() {
        return profession;
    }

    // Dogum tarihinden yas hesaplama
    public int getAge() {

        return Period.between(
                birthDate,
                LocalDate.now()
        ).getYears();
    }
}