package Kargo;

	 public class Main {
		    public static void main(String[] args) {
		        // TODO 1: g1, g2 ve g3 nesnelerini upcasting ile oluşturunuz.
		        Gonderi g1 = new StandartGonderi("TR1001", 2.5, 3);
		        Gonderi g2 = new EkspresGonderi("TR1002", 1.2, "Yüksek");
		        Gonderi g3 = new StandartGonderi("TR1003", 4.0, 5);

		        // TODO 2: Nesne referanslarını Gonderi[] dizisine ekleyiniz.
		        Gonderi[] gonderiler = {g1, g2, g3};

		        // TODO 3: Normal for döngüsü yazınız (indeks i).
		        for (int i = 0; i < gonderiler.length; i++) {
		            // TODO 4: Her gönderinin bilgilerini yazdırınız.
		            gonderiler[i].bilgileriYazdir();

		            // TODO 5: GonderiIslem.gonderimiBaslat(...) çağırınız.
		            GonderiIslem.gonderimiBaslat(gonderiler[i]);

		            // TODO 6: Ayırıcı çizgi yazdırınız.
		            System.out.println("--------------------");
		        }
		    }
		}	 