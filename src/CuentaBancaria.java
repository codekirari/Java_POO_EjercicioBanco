package POO_EjercicioBanco;

public class CuentaBancaria {
    // ATRIBUTOS
    String titular;
    double saldo;

    // CONSTRUCTOR
    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    // MÉTODOS DE COMPORTAMIENTO

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito de " + cantidad + " exitoso.");
        } else {
            System.out.println("Error. Monto no disponible");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0 && saldo >= cantidad) {
            saldo -= cantidad;
            System.out.println("Retiro de " + cantidad + " exitoso.");
        } else if (cantidad > 0) {
            System.out.println("Error: Saldo insuficiente.");
        } else {
            System.out.println("Error: Monto de retiro debe ser positivo.");
        }
    }

    public void mostrarInfo() {
        System.out.println("-----------------");
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("-----------------");
    }

    // Método para transferir a otra cuenta
    public void transferir(double cantidad, CuentaBancaria cuentaDestino) {
        if (cantidad > 0) {
            if (this.saldo >= cantidad) {
                this.saldo -= cantidad;
                cuentaDestino.depositar(cantidad);
                System.out.println("✅ Transferencia de " + cantidad + " a " + cuentaDestino.titular + " realizada con éxito.");
            } else {
                System.out.println("❌ Transferencia fallida: Saldo insuficiente en la cuenta de " + this.titular);
            }
        } else {
            System.out.println("❌ Transferencia fallida: El monto debe ser positivo.");
        }
    }
}