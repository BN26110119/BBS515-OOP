package Kargo;

public class EkspresGonderi extends Gonderi {
	 private String oncelik;
	 // TODO: Parametreli constructor ve super(...) çağrısı.
	 public EkspresGonderi(String takipNo, double agirlik, String oncelik) {
	        super(takipNo, agirlik);
	        this.oncelik = oncelik;
	    }
	 @Override
	 public void gonder() {
	 // TODO: Öncelik bilgisini yazdırınız.
		 System.out.println("Ekspres gönderi: Öncelik " + oncelik + ".");
	 }
	}
