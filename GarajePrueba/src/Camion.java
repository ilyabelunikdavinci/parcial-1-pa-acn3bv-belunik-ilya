
	public class Camion extends Vehiculoprueba {

		private int horas;
		private int precio;

		public Camion(String patente, String marca, String modelo, int horas) {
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
			precio = horas*1500;
		}
		
		@Override
		public String toString() {
			String infopadre = super.toString();
			return infopadre + "Camión [horas=" + horas + ", precio=" + precio + ", Espacios: " + getEspaciosOcupados() + "]";
		}
		
		public int getEspaciosOcupados() {
	        return 3;
	    }
		
		//@Override
		//public void Estacionar() {
			//JOptionPane.showMessageDialog(null, "Quieren estacionar su camíon?");
		//}
	}


