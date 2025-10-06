package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio2 {

    /**
     * Writes an ArrayList of books into the file given as parameter.
     * It overwrites what was written before in case the file already exists.
     *
     * @param fileName
     * @param books
     */
    public static void nuevosLibros(String fileName , ArrayList<Book> books){
        File file = null;
        ObjectOutputStream oos = null;
        FileOutputStream fos =  null;
        try{
            file = new File(fileName);
            fos = new FileOutputStream(file , false);
            oos =  new ObjectOutputStream(fos);
            oos.writeObject(books);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    /**
     * Reads a file and produces a Book ArrayList
     * @param fileName
     * @return  an ArrayList<Book>
     */
    public static ArrayList<Book> listaLibros(String fileName){
        File file = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        List<Book> books = new ArrayList<>();
        try{
            file = new File(fileName);
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);
            books=(List<Book>) ois.readObject();
            return (ArrayList<Book>) books;
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if(fis != null){
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (ois != null){
                try {
                    ois.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Deletes the book whose id is give as parameter and updates the file
     * where all the books are located.
     *
     * @param fileName
     * @param idLibro
     */
    public static void borrarLibro(String fileName , int idLibro){
        File file = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        List<Book> books = null;
        boolean targetFound = false;
        try{
            file = new File(fileName);
            fos = new FileOutputStream(file, true);
            oos = new ObjectOutputStream(fos);
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);
            books=(List<Book>) ois.readObject();
            for(Book book : books){
                if(book.getIdBook() == idLibro){
                    books.remove(book);
                    targetFound = true;
                    System.out.println("Book removed successfully");
                }
            }
            if(!targetFound){
                System.out.println("There is no such Book in the file");
            }
            //Rewrite the object
            oos.writeObject(books);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if(fis != null){
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (ois != null){
                try {
                    ois.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if(oos != null){
                try {
                    oos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if(fos != null){
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
