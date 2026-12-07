package Kargo;

public class Gonderi {
	 protected String takipNo;
	 protected double agirlik;
	 // TODO: Parametreli constructor yazınız.
	 
	 public Gonderi(String takipNo, double agirlik) {
	        this.takipNo = takipNo;
	        this.agirlik = agirlik;
	    }
	 
	 public void bilgileriYazdir() {
	 // TODO: Takip no ve ağırlığı yazdırınız.
		  System.out.println("Takip No: " + takipNo);
	        System.out.println("Ağırlık: " + agirlik);
	 }
	 public void gonder() {
	 // TODO: "Gönderi hazırlanıyor." yazdırınız.
		  System.out.println("Gönderi hazırlanıyor.");
	 }
	}