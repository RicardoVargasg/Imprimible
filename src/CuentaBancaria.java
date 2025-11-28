public class CuentaBancaria implements Imprimible {
    private String numeroCuenta;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    @Override
    public void imprimir() {
        System.out.println("CUENTA BANCARIA: ");
        System.out.println("Numero de cuenta: ");
        System.out.println("Saldo: " + saldo + " €");
    }
}
