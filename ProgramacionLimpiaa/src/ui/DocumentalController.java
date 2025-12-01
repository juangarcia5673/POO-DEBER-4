package ui;

import java.util.List;
import java.util.Scanner;
import domain.Documental;
import service.DocumentalService;

public class DocumentalController {
    private DocumentalService service;
    private Scanner scanner = new Scanner(System.in);

    public DocumentalController(DocumentalService service) {
        this.service = service;
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("== Gestión de Documentales ==");
            System.out.println("1. Buscar por tema");
            System.out.println("0. Volver");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> buscarPorTema();
                case 0 -> System.out.println("Regresando al menú principal...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private void buscarPorTema() {
        System.out.print("Ingrese tema: ");
        String tema = scanner.nextLine();
        List<Documental> res = service.buscarPorTema(tema);
        res.forEach(d -> System.out.println("- " + d.getTitulo()));
    }
}