package oba;

import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Controleer of het JSON-bestand al bestaat
        File file = new File("data/library.json");
        if (file.exists()) {
            System.out.println("JSON-bestand bestaat!");
        } else {
            System.out.println("JSON-bestand bestaat nog niet.");
        }

        // Initialiseer DataManager en laad de Library
        DataManager dataManager = new DataManager(new Library());
        Library library = dataManager.loadLibrary();

        // Vanaf hier kun je de library gebruiken: boeken toevoegen, leden tonen, etc.
    }
}