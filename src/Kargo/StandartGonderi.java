package Kargo;

public class StandartGonderi extends Gonderi {
 private int teslimGunu;
 // TODO: Parametreli constructor ve super(...) çağrısı.
 public StandartGonderi(String takipNo, double agirlik, int teslimGunu) {
     super(takipNo, agirlik);
     this.teslimGunu = teslimGunu;
 }
 
 @Override
 public void gonder() {
 // TODO: Teslim süresini yazdırınız.
	 System.out.println(
	            "Standart gönderi: " + teslimGunu + " günde teslim edilecek."
	        );
 }
}
