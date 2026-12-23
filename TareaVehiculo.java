package tareavehiculo;

public class TareaVehiculo {

    public static void main(String[] args) {
        System.out.println("--- CREANDO OBJETOS CON DATOS VÁLIDOS ---");
        // Objeto 1 con datos válidos
        Vehiculo auto1 = new Vehiculo("PBA-1234", "Toyota", 2022, 24500.00);
        auto1.mostrarInformacion();

        // Objeto 2 con datos válidos
        Vehiculo auto2 = new Vehiculo("GSA-9876", "Chevrolet", 2020, 16800.50);
        auto2.mostrarInformacion();

        System.out.println("\n--- INTENTANDO GUARDAR DATO INVÁLIDO EN SETTER ---");
        // Intento de asignar un precio negativo a auto1
        auto1.setPrecio(-5000.00);

        // Verificamos que el precio original no se dañó
        System.out.println("Información de auto1 tras el intento inválido:");
        auto1.mostrarInformacion();
    }
}