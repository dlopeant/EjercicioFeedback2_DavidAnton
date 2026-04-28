import java.util.TreeSet;

public class GestionOpciones {

    private final TreeSet<Interprete> arbolBusqueda;

    public GestionOpciones() {
        this.arbolBusqueda = new TreeSet<>();
    }

    public void añadirInterprete() {
        IO.println("Introduce el nombre del intéprete: ");
        String nombre = IO.readln();
        IO.print("¿Sigue en activo? (true/false): ");
        boolean enActivo = Boolean.parseBoolean(IO.readln());

        Interprete interprete = new Interprete(nombre, enActivo);
        boolean insertado = arbolBusqueda.add(interprete);

        if (insertado) {
            IO.println("Intérprete añadido correctamente.");
        } else {
            IO.println("Error: El intérprete ya existe en la colección.");
        }
    }

    public void añadirNuevoDisco() {
        IO.print("Nombre del intérprete: ");
        String nombre = IO.readln();

        Interprete interpreteEncontrado = null;
        for (Interprete i : arbolBusqueda) {
            if (i.getNombre().equalsIgnoreCase(nombre)) {
                interpreteEncontrado = i;
                break;
            }
        }

        if (interpreteEncontrado == null) {
            IO.println("El intérprete no existe. Vamos a crearlo.");
            IO.print("¿Sigue en activo? (true/false): ");
            boolean activo = Boolean.parseBoolean(IO.readln());

            interpreteEncontrado = new Interprete(nombre, activo);
            arbolBusqueda.add(interpreteEncontrado);
        }

        // 3. Ahora solicitamos los datos del disco
        IO.print("Título del disco: ");
        String titulo = IO.readln();
        IO.print("Año de edición: ");
        int año = Integer.parseInt(IO.readln());
        IO.print("Duración (minutos): ");
        int duracion = Integer.parseInt(IO.readln());

        Disco nuevoDisco = new Disco(titulo, año, duracion);
        interpreteEncontrado.añadirDisco(nuevoDisco);

        IO.println("Disco '" + titulo + "' añadido a " + interpreteEncontrado.getNombre());
    }

    public void eliminarDisco() {
        IO.print("Nombre del intérprete: ");
        String nombre = IO.readln();

        Interprete interpreteABuscar = new Interprete(nombre, false);
        Interprete interpreteEncontrado = arbolBusqueda.ceiling(interpreteABuscar);

        if (interpreteEncontrado != null && interpreteEncontrado.getNombre().equalsIgnoreCase(nombre)) {

            if (interpreteEncontrado.getDiscos().isEmpty()) {
                IO.println("El intérprete '" + interpreteEncontrado.getNombre() + "' no tiene discos registrados.");
                return;
            }

            IO.println("Discos de " + interpreteEncontrado.getNombre() + ":");
            int numeroDisco = 1;
            for (Disco d : interpreteEncontrado.getDiscos()) {
                IO.println(numeroDisco + " -> " + d);
                numeroDisco++;
            }
            IO.print("Introduce el número del disco a eliminar (o 0 para cancelar la operación): ");
            int numeroABorrar = Integer.parseInt(IO.readln());
            if (numeroABorrar > 0 && numeroABorrar <= interpreteEncontrado.getDiscos().size()) {
                Disco eliminado = interpreteEncontrado.getDiscos().remove(numeroABorrar - 1);
                IO.println("Éxito: Se ha eliminado el disco '" + eliminado.getTitulo() + "'.");
            } else if (numeroABorrar == 0) {
                IO.println("Saliendo sin borrar ningún disco");
            } else {
                IO.println("Número no válido");
            }

        } else {
            IO.println("El intérprete '" + nombre + "' no existe.");
        }
    }

    public void listarInterpretes() {
        if (arbolBusqueda.isEmpty()) {
            IO.println("La colección está vacía.");
            return;
        }
        IO.println("----- Listado de intérpretes -----");
        for (Interprete i : arbolBusqueda) {
            IO.println("Nombre: '" + i.getNombre() + "' | Estado: " + (i.isEnActivo() ? "En activo" : "Retirado"));
        }
    }

    public void listarDiscosEnUnAño() {
        IO.print("Introduce el año: ");
        int añoEdicion = Integer.parseInt(IO.readln());

        boolean encontrado = false;

        for (Interprete interprete : arbolBusqueda) {
            for (Disco disco : interprete.getDiscos()) {
                if (disco.getAñoEdicion() == añoEdicion) {
                    IO.println("Intérprete: " + interprete.getNombre() + " | Disco -> " + disco.getTitulo());
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            IO.println("En el año '" + añoEdicion + "' no hay discos registrados.");
        }
    }

    public void listarDiscosPorInterprete() {
        IO.print("Nombre del intérprete: ");
        String nombre = IO.readln();

        Interprete interpreteABuscar = new Interprete(nombre, false);
        Interprete interpreteEncontrado = arbolBusqueda.ceiling(interpreteABuscar);

        if (interpreteEncontrado != null && interpreteEncontrado.getNombre().equalsIgnoreCase(nombre)) {
            IO.println("Discos de " + interpreteEncontrado.getNombre() + ":");
            for (Disco d : interpreteEncontrado.getDiscos()) {
                IO.println(d);
            }
        } else {
            IO.println("El intérprete no existe.");
        }
    }
}
