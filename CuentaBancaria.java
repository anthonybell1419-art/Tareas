public class CuentaBancaria {

    String titular;
    double saldo;

    public CuentaBancaria(String titular, double saldo) {

        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto) {

        saldo = saldo + monto;
    }

    public void mostrarSaldo() {

        System.out.println("Saldo actual: " + saldo);
    }
}