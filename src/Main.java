void main() {
    System.out.println("\n=== PRUEBAS SW-L3: REPOSITORIO ===");
    Repositorio repo = new Repositorio();
    repo.registrarCommit("c101", "Ana", "Commit inicial del proyecto");
    repo.registrarCommit("c102", "Luis", "Estructura base de clases");
    repo.registrarCommit("c103", "Ana", "Corrección de errores de sintaxis");
    repo.registrarCommit("c104", "Carlos", "Implementación de interfaz gráfica");
    repo.registrarCommit("c105", "Luis", "Ajustes finales de documentación");
    repo.registrarCommit("c106", "Ana", "Prueba temporal de despliegue");

    System.out.println("Commits realizados por Ana: " + repo.contarPorAutor("Ana"));
    repo.eliminarUltimoCommit(); // Elimina c106
    System.out.println("Historial de commits actual:\n" + repo.mostrarHistorial());
}
