public class TestHotelAJS {

    public static void main(String[] args) {
        // Vacío la tabla para poder repetir la prueba
        ClientePersistenciaAJS.borrarRegistros();

        System.out.println("--- INSERTANDO CLIENTES ---");
        int id1 = ClientePersistenciaAJS.crearCliente("Andrés", "Jurado Suárez", "correo@email.com", "12345678A", "clave123");
        int id2 = ClientePersistenciaAJS.crearCliente("Laura", "Gómez Pérez", "laura@email.com", "87654321B", "pass456");
        int id3 = ClientePersistenciaAJS.crearCliente("Carlos", "Ruiz Soto", "carlos@email.com", "11223344C", "secreta789");

        if (id1 > 0 && id2 > 0 && id3 > 0) {
            System.out.println("Los 3 clientes se han guardado (ids: " + id1 + ", " + id2 + ", " + id3 + ").\n");
        } else {
            System.out.println("Hubo un problema al guardar alguno de los clientes.\n");
        }

        System.out.println("--- LISTADO INICIAL ---");
        mostrarCliente(id1);
        mostrarCliente(id2);
        mostrarCliente(id3);

        System.out.println("\n--- ACTUALIZANDO EL EMAIL DEL CLIENTE " + id2 + " ---");
        boolean actualizado = ClientePersistenciaAJS.actualizarCliente(id2, "email", "laura.nuevo@email.com");
        System.out.println("Actualizado: " + actualizado);
        mostrarCliente(id2);

        System.out.println("\n--- ELIMINANDO EL CLIENTE " + id3 + " ---");
        boolean eliminado = ClientePersistenciaAJS.eliminarCliente(id3);
        System.out.println("Eliminado: " + eliminado);

        System.out.println("\n--- LISTADO FINAL ---");
        mostrarCliente(id1);
        mostrarCliente(id2);
        mostrarCliente(id3);
    }

    private static void mostrarCliente(int id) {
        String nombre = ClientePersistenciaAJS.leerCliente(id, "nombre");

        if (nombre == null) {
            System.out.println("ID: " + id + " | (no existe)");
            return;
        }

        String apellidos = ClientePersistenciaAJS.leerCliente(id, "apellidos");
        String email = ClientePersistenciaAJS.leerCliente(id, "email");
        String dni = ClientePersistenciaAJS.leerCliente(id, "dni");
        String clave = ClientePersistenciaAJS.leerCliente(id, "clave");

        System.out.println("ID: " + id + " | Nombre: " + nombre + " " + apellidos
                + " | DNI: " + dni + " | Email: " + email + " | Clave: " + clave);
    }
}