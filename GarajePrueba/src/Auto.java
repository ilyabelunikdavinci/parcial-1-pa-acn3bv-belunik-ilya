
public class Auto extends Vehiculoprueba {
	
	private int horas;
	private int precio;

	public Auto(String patente, String marca, String modelo, int horas) {
		super(patente, marca, modelo);
		this.horas = horas;
	}

	public int getHoras() {
		return horas;
	}

	public void setHoras(int horas) {
		this.horas = horas;
	}
	
	public int getPrecio() {
		return precio;
	}
	
	public void cobrarestadía() {
		precio = horas*1000;
	}
	
	@Override
	public String toString() {
		String infopadre = super.toString();
		return infopadre + "Auto [horas=" + horas + ", precio=" + precio + ", Espacios: " + getEspaciosOcupados() + "]";
	}
	
	public int getEspaciosOcupados() {
        return 2;
    }
}
