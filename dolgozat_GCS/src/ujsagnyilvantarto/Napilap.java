package ujsagnyilvantarto;

public class Napilap extends Ujsag {
	private int hetiMegjelenes;
	
	public Napilap(String megnevezes, String kiado, int ar, int hetiMegjelenes) {
		super(megnevezes, kiado, ar);
		setHetiMegjelenes(hetiMegjelenes);
		
	}

	public int getHetiMegjelenes() {
		return hetiMegjelenes;
	}
	
	private void setHetiMegjelenes(int hetiMegjelenes) {
		if (hetiMegjelenes < 1) {
			throw new IllegalArgumentException("A heti megjelenés legalább 1 kell, hogy legyen!");
		}
		this.hetiMegjelenes = hetiMegjelenes;
	}
	
	@Override
	public final int hetiArkalkulacio() {
		return getAr() * hetiMegjelenes;
	}
	
	@Override
	public String toString() {
		return String.format("Napilap - %s - %s - %d - %d", getMegnevezes(), getKiado(), getAr(), hetiMegjelenes);
	}
	

}
