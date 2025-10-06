package org.example;

import java.io.Serializable;

public class Book implements Serializable {

    private int idBook;
    private String title;
    private int numPages;

    /**
     * Default constructor
     */
    public Book() {
    }

    /**
     * Constructors with parameters
     *
     * @param idBook
     * @param title
     * @param numPages
     */
    public Book(int idBook, String title, int numPages) {
        this.idBook = idBook;
        this.title = title;
        this.numPages = numPages;
    }

    /**GETTERS**/
    public int getIdBook() {
        return idBook;
    }

    public String getTitle() {
        return title;
    }

    public int getNumPages() {
        return numPages;
    }

    /**SETTERS**/
    public void setIdBook(int idBook) {
        this.idBook = idBook;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setNumPages(int numPages) {
        this.numPages = numPages;
    }

    /**
     * ToString class
     *
     * @return  object's data in a readable format♦
     */
    @Override
    public String toString() {
        return "Book{" +
                "idBook=" + idBook +
                ", title='" + title + '\'' +
                ", numPages=" + numPages +
                '}';
    }
}
