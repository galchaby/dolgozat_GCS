package ujsagnyilvantarto;

public class Ujsag {

	private String megnevezes;
	private String kiado;
	private int ar;
	
	public Ujsag(String megnevezes, String kiado, int ar) {
		setMegnevezes(megnevezes);
		setKiado(kiado);
		setAr(ar);
	}
	
	

	public String getMegnevezes() {
		return megnevezes;	
	}
	
	public void setMegnevezes(String megnevezes) {
		if (megnevezes == null || megnevezes.trim().isEmpty()) {
			throw new IllegalArgumentException("A megnevezés nem lehet üres!");
		}
		this.megnevezes = megnevezes;
	}
	

	public String getKiado() {
		return kiado;
	}
	
	public void setKiado(String kiado) {
		if (kiado == null || kiado.trim().isEmpty()) {
			throw new IllegalArgumentException("A kiadó nem lehet üres!");
		}
		this.kiado = kiado;
	}
	
	public int getAr() {
		return ar;
	}
	
	public void setAr(int ar) {
		if (ar < 0) {
			throw new IllegalArgumentException("Az ár nem lehet negatív!");
		}
		this.ar = ar;
	}
	
	public double afaTartalomSzamit() {
		return ar * 0.05;
	}
	
	public int hetiArkalkulacio() {
		return ar; // a leszármazott bővíti majd
	}
	
	@Override
	public String toString() {
		return String.format("Ujság - %s - %s - %d", megnevezes, kiado, ar);
	}
	
}
