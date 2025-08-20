package com.catalogo.libros;

import com.catalogo.libros.model.Autor;
import com.catalogo.libros.model.Libro;
import com.catalogo.libros.repository.AutorRepository;
import com.catalogo.libros.repository.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LibrosApplication implements CommandLineRunner {

    private final LibroRepository libroRepo;
    private final AutorRepository autorRepo;

    public LibrosApplication(LibroRepository libroRepo, AutorRepository autorRepo) {
        this.libroRepo = libroRepo;
        this.autorRepo = autorRepo;
    }

    public static void main(String[] args) {
        SpringApplication.run(LibrosApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        while(opcion != 6){
            System.out.println("\nElija la opción a través de su número:");
            System.out.println("1- Buscar libro por título");
            System.out.println("2- Listar libros registrados");
            System.out.println("3- Listar autores registrados");
            System.out.println("4- Listar autores vivos en un determinado año");
            System.out.println("5- Listar libro por idioma");
            System.out.println("6- Salir");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch(opcion){
                case 1:
                    System.out.println("Ingrese el título a buscar:");
                    String titulo = sc.nextLine();
                    List<Libro> libros = libroRepo.findByTituloContainingIgnoreCase(titulo);
                    libros.forEach(l -> System.out.println(l.getTitulo()));
                    break;
                case 2:
                    libroRepo.findAll().forEach(l -> System.out.println(l.getTitulo()));
                    break;
                case 3:
                    autorRepo.findAll().forEach(a -> System.out.println(a.getNombre()));
                    break;
                case 4:
                    System.out.println("Ingrese el año:");
                    int anio = sc.nextInt();
                    sc.nextLine();
                    autorRepo.findAll().stream()
                            .filter(a -> a.getAnioFallecimiento() == null || a.getAnioFallecimiento() >= anio)
                            .forEach(a -> System.out.println(a.getNombre()));
                    break;
                case 5:
                    System.out.println("Ingrese el idioma:");
                    String idioma = sc.nextLine();
                    libroRepo.findByIdiomaIgnoreCase(idioma)
                            .forEach(l -> System.out.println(l.getTitulo()));
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
        sc.close();
    }
}
