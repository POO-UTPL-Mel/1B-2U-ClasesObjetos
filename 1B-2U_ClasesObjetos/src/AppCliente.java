class Cliente {
    private String cedula;
    private String nombres;
    private String correoElectronico;

    public Cliente() {
        cedula = "";
        nombres = "";
        correoElectronico = "";
    }

    public Cliente(String cedula, String nombres, String correoElectronico) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.correoElectronico = correoElectronico;
    }

    public void actualizarCorreo(String nuevoCorreo) {
        correoElectronico = nuevoCorreo;
    }

    public String obtenerNombre() {
        return nombres;
    }

    public String obtenerCorreoElectronico() {
        return correoElectronico;
    }
}


public class AppCliente {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("1104567890", "Ana Salinas", "ana@correo.com");

        System.out.println("Cliente registrado: " + cliente.obtenerNombre());
        System.out.println("Correo inicial: " + cliente.obtenerCorreoElectronico());

        cliente.actualizarCorreo("ana.salinas@utpl.edu.ec");

        System.out.println("Correo actualizado: " + cliente.obtenerCorreoElectronico());
    }
}

/**
run:
Cliente registrado: Ana Salinas
Correo inicial: ana@correo.com
Correo actualizado: ana.salinas@utpl.edu.ec
BUILD SUCCESSFUL (total time: 0 seconds)
 */