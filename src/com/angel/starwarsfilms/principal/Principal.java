package com.angel.starwarsfilms.principal;

import com.angel.starwarsfilms.clases.ConsultaPelicula;
import com.angel.starwarsfilms.clases.GeneradorDeArchivo;
import com.angel.starwarsfilms.clases.Pelicula;

import javax.management.RuntimeMBeanException;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int menu1 = 1;
        ConsultaPelicula consulta = new ConsultaPelicula();

        try {
            Pelicula pelicula;
            GeneradorDeArchivo generador = new GeneradorDeArchivo();

            while (menu1 != 0){
                System.out.println("!!!Bienvenido a la API de las películas de Star Wars!!!");
                System.out.println("""
                    Lista de las 7 entregas de Star Wars
                        1) A New Hope - 1977
                        2) The Empire Strikes Back - 1980
                        3) Return of the Jedi - 1983
                        4) The Phantom Menace - 1999
                        5) Attack of the Clones - 2002
                        6) Revenge of the Sith - 2005
                        7) The Force Awakens - 2015
                        0) Salir.
                        
                    Ingrese el número que corresponda al título que desea buscar, o 0 si desea salir:
                    """);
                menu1 = teclado.nextInt();

                switch (menu1){
                    case 1: pelicula = consulta.buscaPelicula(menu1);
                        System.out.println(pelicula);

                        generador.guardarJson(pelicula);
                        break;
                    case 2: pelicula = consulta.buscaPelicula(menu1);
                        System.out.println(pelicula);

                        generador.guardarJson(pelicula);
                        break;
                    case 3: pelicula = consulta.buscaPelicula(menu1);
                        System.out.println(pelicula);

                        generador.guardarJson(pelicula);
                        break;
                    case 4: pelicula = consulta.buscaPelicula(menu1);
                        System.out.println(pelicula);

                        generador.guardarJson(pelicula);
                        break;
                    case 5: pelicula = consulta.buscaPelicula(menu1);
                        System.out.println(pelicula);

                        generador.guardarJson(pelicula);
                        break;
                    case 6: pelicula = consulta.buscaPelicula(menu1);
                        System.out.println(pelicula);

                        generador.guardarJson(pelicula);
                        break;
                    case 7: pelicula = consulta.buscaPelicula(menu1);
                        System.out.println(pelicula);

                        generador.guardarJson(pelicula);
                        break;
                    default:
                        if (menu1 != 0) {
                            System.out.println("Ingreso una opción que no se encuentra disponible!!");
                        }
                        break;
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Película no encontrada " + e.getMessage());
        } catch (RuntimeMBeanException | IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("!!Finalizando el programa!!");
    }
}
