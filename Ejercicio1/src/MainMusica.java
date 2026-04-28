class MainMusica {

    void main() {
        GestionOpciones gestionOpciones = new GestionOpciones();
        int opcion;

        do {
            IO.println("Introduzca una opción de las siguientes: ");
            IO.println("-----------------------------------------");
            IO.println("1 - Añadir nuevo intérprete");
            IO.println("2 - Añadir un nuevo disco");
            IO.println("3 - Eliminar un disco");
            IO.println("4 - Listar intérpretes");
            IO.println("5 - Discos de un intérprete");
            IO.println("6 - Discos editados en un año");
            IO.println("7 - Salir del programa");
            IO.println("-----------------------------------------");
            IO.println("Opción a elegir (número): ");

            opcion = Integer.parseInt(IO.readln());

            switch (opcion) {
                case 1:
                    gestionOpciones.añadirInterprete();
                    break;
                case 2:
                    gestionOpciones.añadirNuevoDisco();
                    break;
                case 3:
                    gestionOpciones.eliminarDisco();
                    break;
                case 4:
                    gestionOpciones.listarInterpretes();
                    break;
                case 5:
                    gestionOpciones.listarDiscosPorInterprete();
                    break;
                case 6:
                    gestionOpciones.listarDiscosEnUnAño();
                    break;
                case 7:
                    IO.println("Finalizando programa ...");
                    break;
            }
        } while (opcion != 7);
    }
}
