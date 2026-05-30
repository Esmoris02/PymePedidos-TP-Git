package PymePedidos;

public class Main {

	public static void main(String[] args) {
		Bicicleta bici = new Bicicleta();
        System.out.println("Bicicleta lista para entregar paquetes de hasta " + bici.getPeso() + " kg.");

		Moto moto = new Moto(10.0);
        System.out.println("Moto lista con " + moto.getDistancia() + " km de autonomia maxima.");
		}

}
