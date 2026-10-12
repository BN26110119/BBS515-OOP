package bbs515;

public class KargoDagitim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int teslimatNoktasiMesafe=5;
	int temelUcret=0;	
	int toplamGelir=0;
		for (int i=1;i<=10;i++) {
	if (teslimatNoktasiMesafe<=10) { 
		if(teslimatNoktasiMesafe%3 == 0) {
			temelUcret=50+20;
			toplamGelir=toplamGelir+70;
			System.out.println( (i) + ". Teslimat - Mesafe: " + teslimatNoktasiMesafe + " - Ücret:" + temelUcret + "TL" );
		}
			else {
				temelUcret=50;
				toplamGelir=toplamGelir+50;
				System.out.println( (i) + ". Teslimat - Mesafe: " + teslimatNoktasiMesafe + " - Ücret:" + temelUcret + "TL" );				
				}
	    
		}
	else if (teslimatNoktasiMesafe<=30) { 
				if(teslimatNoktasiMesafe%3 == 0) {
					temelUcret=80+20;
					toplamGelir=toplamGelir+100;
					System.out.println( (i) + ". Teslimat - Mesafe: " + teslimatNoktasiMesafe + " - Ücret:" + temelUcret + "TL" );
				}
					else {
						temelUcret=80;
						toplamGelir=toplamGelir+80;
						System.out.println( (i) + ". Teslimat - Mesafe: " + teslimatNoktasiMesafe + " - Ücret:" + temelUcret + "TL" );				
						}
			    
				}
			
	else if (teslimatNoktasiMesafe>30) { 
		if(teslimatNoktasiMesafe%3 == 0) {
			temelUcret=120+20;
			toplamGelir=toplamGelir+140;
			System.out.println( (i) + ". Teslimat - Mesafe: " + teslimatNoktasiMesafe + " - Ücret:" + temelUcret + "TL" );
		}
			else {
				temelUcret=120;
				toplamGelir=toplamGelir+120;
				System.out.println( (i) + ". Teslimat - Mesafe: " + teslimatNoktasiMesafe + " - Ücret:" + temelUcret + "TL" );				
				}
	    
		}	
	
	
			teslimatNoktasiMesafe=teslimatNoktasiMesafe+5;
		}
		System.out.println("Toplam Gelir : "+toplamGelir );
	}
		

	}

