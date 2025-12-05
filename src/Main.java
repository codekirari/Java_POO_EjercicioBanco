package POO_EjercicioBanco;

public class Main {
    public static void main(String[] args) {

        // 1. Crear dos cuentas
        CuentaBancaria cuentaOrigen = new CuentaBancaria("Sam", 600.0);
        CuentaBancaria cuentaDestino = new CuentaBancaria("Zuko", 300.0);

        System.out.println("--- ESTADO INICIAL ---");
        cuentaOrigen.mostrarInfo();
        cuentaDestino.mostrarInfo();

        // 2. Realizar Operaciones Individuales
        System.out.println("\n---operaciones");
        cuentaOrigen.depositar(100.0); // Sam deposita
        cuentaDestino.retirar(50.0);   // Zuko retira
        cuentaOrigen.retirar(1000.0); // Intento de retiro fallido de Sam

        // 3. Mostrar estado intermedio
        System.out.println("\n--- ESTADO INTERMEDIO ---");
        cuentaOrigen.mostrarInfo();

        // 4. Realizar la Transferencia (Interacción entre objetos)
        System.out.println("\n---Transferencia de 150.0 de Sam a Zuko...");
        cuentaOrigen.transferir(150.0, cuentaDestino);

        // 5. Mostrar el estado final
        System.out.println("\n--- Final ---");
        cuentaOrigen.mostrarInfo();
        cuentaDestino.mostrarInfo();
    }
}