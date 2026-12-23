package tareavehiculo;

public class Vehiculo {
    // Atributos privados (Encapsulamiento)
    private String placa;
    private String marca;
    private int anio;
    private double precio;

    // Constructor con parámetros (usa los setters para validar)
    public Vehiculo(String placa, String marca, int anio, double precio) {
        this.placa = placa;
        this.marca = marca;
        setAnio(anio);
        setPrecio(precio);
    }

    // Getters y Setters
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio >= 1950 && anio <= 2026) {
            this.anio = anio;
        } else {
            System.out.println("Error: El año (" + anio + ") no es válido. Debe estar entre 1950 y 2026.");
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: El precio ($" + precio + ") debe ser mayor a cero.");
        }
    }

    // Método para mostrar la información
    public void mostrarInformacion() {
        System.out.println("=================================");
        System.out.println("Placa:  " + this.placa);
        System.out.println("Marca:  " + this.marca);
        System.out.println("Año:    " + this.anio);
        System.out.println("Precio: $" + this.precio);
        System.out.println("=================================");
    }
}