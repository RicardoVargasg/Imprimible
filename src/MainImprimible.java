public class MainImprimible {
    public static void main(String[] args) {
        Imprimible libro = new Libro("1984", "George Orwell");
        Imprimible cuenta = new CuentaBancaria("067-041-061", 6969.54);

        libro.imprimir();
        System.out.println();
        cuenta.imprimir();
    }
}