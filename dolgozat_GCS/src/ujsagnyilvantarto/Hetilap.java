package ujsagnyilvantarto;

public class Hetilap extends Ujsag{
	private int hetNapja; // 1-7 (hétfő-vasárnap)
	
	public Hetilap(String megnevezes, String kiado, int ar, int hetNapja) {
		super(megnevezes, kiado, ar);
		setHetNapja(hetNapja);
	}
	
	public int getHetNapja() {
		return hetNapja;
	}
	
	public void setHetNapja(int hetNapja) {
		if (hetNapja < 1 || hetNapja > 7) {
			throw new IllegalArgumentException("A hét napja csak 1 és 7 között lehet!");
		}
		this.hetNapja = hetNapja;
	}
	
	@Override
	public int hetiArkalkulacio() {
		return getAr(); // Hetente egyszer jelenik meg
	}
	
	@Override
	public String toString() {
		return String.format("Hetilap - %s - %s - %d - %d", getMegnevezes(), getKiado(), getAr(), hetNapja);
	}
}
