package oba;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
public class DataManager {
    private String filePath = "data/library.json";
    private Library library;
    private ObjectMapper mapper = new ObjectMapper();

    public DataManager(Library library) {
        this.library = library;
    }

    public void saveLibrary() {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), library);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Fout bij het opslaan van de bibliotheekdata: " + e.getMessage());
        }
    }

    public Library loadLibrary(){
        try {
            System.out.println("Huidige werkdirectory: " + System.getProperty("user.dir"));

            File file = new File("data/library.json");
            if (file.exists()) {
                System.out.println("JSON-bestand bestaat!");
                this.library = mapper.readValue(file, Library.class);
            } else {
                this.library = new Library();
                System.out.println("Geen bestand aanwezig. Nieuwe bibliotheek aangemaakt.");
            }
        } catch (IOException e) {
            System.out.println("Fout bij het inlezen van het bestand: " + e.getMessage());
            this.library = new Library(); // fallback, zodat library niet null is
        }
        return library;
    }
}
