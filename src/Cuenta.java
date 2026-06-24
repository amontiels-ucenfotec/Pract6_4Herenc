public class Cuenta {

    // Atributo para la subclase interactue con el saldo
    protected double saldo;

    // Constructor
    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Metodo para deposito
    public void depositar(double monto) {
        this.saldo += monto;
        System.out.println("Deposito de $" + monto + " exitoso. Nuevo saldo: $" + this.saldo);
    }

    // Metod para retiro
    public void retirar(double monto) {
        if (this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retiro de $" + monto + " exitoso. Nuevo saldo: $" + this.saldo);
        } else {
            System.out.println("Transaccion denegada: Fondos insuficientes.");
        }
    }
}
