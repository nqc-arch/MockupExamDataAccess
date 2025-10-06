package org.example;

import java.io.*;

public class Ejercicio1 {

    //We declared two static variables to change the colour of
    //some prints
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_RESET = "\u001B[0m";


    /**
     * Method that returns the current user directory
     *
     * @param key Must be user.dir in order to work properly
     * @return a String value containing the user current
     *          directory
     */
    public static String dirActual(String key) {
        if (key.equals("user.dir")) {
            return System.getProperty(key);
        } else {
            System.out.println(ANSI_RED + "ERROR: Provided key is not correct." +  ANSI_RESET);
            return "";
        }
    }

    /**
     * Method that reads the file given as parameter and display
     * its contents.
     *
     * @param fileName
     */
    public static void readFile(String fileName) {
        File file = new File(fileName);
        FileReader fr = null;
        BufferedReader br = null;
        String line = null;
        try {
            fr = new FileReader(file);
            br = new BufferedReader(fr);
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println(ANSI_RED + "ERROR: File not found or nonexistent." + ANSI_RESET);;
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (fr != null) {
                try {
                    fr.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

    }
}
