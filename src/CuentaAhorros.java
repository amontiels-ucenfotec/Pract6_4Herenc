public class CuentaAhorros extends Cuenta {

    // Constructor
    public CuentaAhorros(double saldoInicial) {
        // Invocacion constructor clase madre para asignar saldo
        super(saldoInicial);
    }

    // Sobreescritura del metod retirar aplicar la regla de negocio
    @Override
    public void retirar(double monto) {
        // Tip #4: Validamos si el saldo restante sería mayor o igual a 100
        if ((this.saldo - monto) >= 100.0) {
            // Si cumple la regla, usamos super para ejecutar el retiro normal de la madre
            super.retirar(monto);
        } else {
            // Si no cumple, bloqueamos transaccioon
            System.out.println("Retiro denegado. La Cuenta de Ahorros debe mantener un saldo minimo de $100.0.");
            System.out.println("Saldo actual: $" + this.saldo + " | Monto solicitado: $" + monto);
        }
    }
}