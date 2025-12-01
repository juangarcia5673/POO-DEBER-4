package ui;

import java.util.List;
import java.util.Scanner;
import domain.SerieTV;
import service.SerieService;

public class SerieController {
    private SerieService service;
    private Scanner scanner = new Scanner(System.in);

    public SerieController(SerieService service) {
        this.service = service;
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("== Gestión de Series ==");
            System.out.println("1. Buscar por showrunner");
            System.out.println("0. Volver");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> buscarPorShowrunner();
                case 0 -> System.out.println("Regresando al menú principal...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private void buscarPorShowrunner() {
        System.out.print("Ingrese showrunner: ");
        String showrunner = scanner.nextLine();
        List<SerieTV> res = service.buscarPorShowrunner(showrunner);
        res.forEach(s -> System.out.println("- " + s.getTitulo()));
    }
}