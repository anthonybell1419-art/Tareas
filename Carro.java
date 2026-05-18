public class Carro extends Vehiculo {

    int puertas;

    public Carro(String marca, int anio, int puertas) {

        super(marca, anio);

        this.puertas = puertas;
    }

    public void mostrarInformacion() {

        System.out.println("Marca: " + marca);
        System.out.println("Año: " + anio);
        System.out.println("Puertas: " + puertas);
    }
}