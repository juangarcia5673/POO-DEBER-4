package ui;

import repository.CsvPeliculaRepository;
import repository.CsvSerieRepository;
import repository.CsvDocumentalRepository;
import service.PeliculaService;
import service.SerieService;
import service.DocumentalService;

import java.util.Scanner;

public class ConsoleApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        CsvPeliculaRepository peliculaRepo = new CsvPeliculaRepository("data/peliculas.csv");
        CsvSerieRepository serieRepo = new CsvSerieRepository("data/series.csv");
        CsvDocumentalRepository documentalRepo = new CsvDocumentalRepository("data/documentales.csv");

       
        PeliculaService peliculaService = new PeliculaService(peliculaRepo);
        SerieService serieService = new SerieService(serieRepo);
        DocumentalService documentalService = new DocumentalService(documentalRepo);

       
        PeliculaController peliculaController = new PeliculaController(peliculaService);
        SerieController serieController = new SerieController(serieService);
        DocumentalController documentalController = new DocumentalController(documentalService);

        int opcion;
        do {
            System.out.println("== Menú Principal ==");
            System.out.println("1. Películas");
            System.out.println("2. Series");
            System.out.println("3. Documentales");
            System.out.println("0. Salir");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> peliculaController.mostrarMenu();
                case 2 -> serieController.mostrarMenu();
                case 3 -> documentalController.mostrarMenu();
                case 0 -> System.out.println("Hasta luego!");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }
}