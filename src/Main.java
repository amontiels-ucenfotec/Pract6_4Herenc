//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Prueba de Cuenta Normal ---");
        // Crear cuenta normal con $150
        Cuenta cuentaNormal = new Cuenta(150.0);
        // Intento retirar $150 Saldo 0
        cuentaNormal.retirar(150.0);

        System.out.println("\n +++Prueba de Cuenta de Ahorros +++");
        // Creamos una cuenta de ahorros también con $150
        CuentaAhorros cuentaAhorros = new CuentaAhorros(150.0);

        // Intentamos retirar $60 (El saldo quedaría en 90, lo cual rompe la regla)
        System.out.println("*** Intento de retiro #1:");
        cuentaAhorros.retirar(60.0);

        // Intentamos retirar $40 (El saldo quedaría en 110, lo cual es permitido)
        System.out.println("\n*** Intento de retiro #2:");
        cuentaAhorros.retirar(40.0);
    }
}