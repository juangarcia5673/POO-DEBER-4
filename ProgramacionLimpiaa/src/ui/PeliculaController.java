package ui;

import java.util.List;
import java.util.Scanner;
import domain.Pelicula;
import service.PeliculaService;

public class PeliculaController {
    private PeliculaService service;
    private Scanner scanner = new Scanner(System.in);

    public PeliculaController(PeliculaService service) {
        this.service = service;
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("== Gestión de Películas ==");
            System.out.println("1. Buscar por género");
            System.out.println("2. Buscar por director");
            System.out.println("0. Volver");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> buscarPorGenero();
                case 2 -> buscarPorDirector();
                case 0 -> System.out.println("Regresando al menú principal...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private void buscarPorGenero() {
        System.out.print("Ingrese género: ");
        String genero = scanner.nextLine();
        List<Pelicula> res = service.buscarPorGenero(genero);
        res.forEach(p -> System.out.println("- " + p.getTitulo()));
    }

    private void buscarPorDirector() {
        System.out.print("Ingrese director: ");
        String director = scanner.nextLine();
        List<Pelicula> res = service.buscarPorDirector(director);
        res.forEach(p -> System.out.println("- " + p.getTitulo()));
    }
}