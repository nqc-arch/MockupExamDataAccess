package org.example;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        /**EJERCICIO 1**/
        System.out.println("======EJERCICIO 1======");
        //Parte 1
        System.out.println("This works:");
        System.out.println(Ejercicio1.dirActual("user.dir"));
        System.out.println("This does not work:");
        System.out.println(Ejercicio1.dirActual("user"));

        //Parte 2
        System.out.println("This uses an existent file:");
        Ejercicio1.readFile("testFile.txt");
        System.out.println("This uses a nonexistent file:");
        Ejercicio1.readFile("user.dir");


        System.out.println("\n");
        /**EJERCICIO 2**/
        System.out.println("======EJERCICIO 2======");
        //Create a list of books
        ArrayList<Book> books = new ArrayList<>();
        Book ex1 = new Book(1,"book1" , 32);
        Book ex2 = new Book(2,"book2" , 32);
        Book ex3 = new Book(3,"book3" , 32);
        Book ex4 = new Book(4,"book4" , 32);
        books.add(ex1);
        books.add(ex2);
        books.add(ex3);
        books.add(ex4);

        //Testing the methods from Ejercicio2
        //Write our books into a file
        Ejercicio2.nuevosLibros("books.dat",books);
        //Read our books from the file
        System.out.println(Ejercicio2.listaLibros("books.dat"));
        //deleting a book from the file using the id
        System.out.println("Now we are going to delete the book whose id is 1:");
        Ejercicio2.borrarLibro("books.dat" , 1);


    }
}