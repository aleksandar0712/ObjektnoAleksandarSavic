package vezbe;

public class Auto {

	private int brzina;
	private String marka;
	private boolean ukljucen;
	
	public int getBrzina() {
		return brzina;
	}
	
	public String getMarka() {
		return marka;
	}
	
	public boolean ukljucen() {
		return ukljucen;
	}
	
	public void setBrzina(int brzina) {
		this.brzina = brzina;
	}
	
	public void setMarka(String marka) {
		this.marka = marka;
	}
	
	public void setUkljucen(boolean ukljucen) {
		this.ukljucen = ukljucen;
	}
	
	public void  ubrzaj(int brzina) {
		if (ukljucen == true)
		{
			this.brzina = brzina;
			System.out.println ("Brzina je:" + brzina);
		}
		else 
			System.out.println ("Auto je iskljucen");
	}
	
	public void stani() {
		if (ukljucen == true) {
			if (brzina < 50)
				System.out.println ("Auto ce se zaustaviti za 4 sekunde");
			else if (brzina > 50 || brzina < 100)
				System.out.println ("Auto ce se zaustaviti za 8 sekundi");
			else if (brzina > 100)
				System.out.println ("Auto ce se zaustaviti za 12 sekundi");
		}
	}
	
	public void oAutu() {
		if (ukljucen == true)
			System.out.println ("Marka je " + marka + "Auto je ukljucen" + "Brzina je " + brzina);
		else
			System.out.println ("Marka je " + marka + "Auto je iskljucen" + "Brzina je 0");
	}
	
	
}
