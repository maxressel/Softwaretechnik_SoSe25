package de.hsrm.mi.raumplaner;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;

public final class GrundrissImporterExporter {

    private static final ObjectMapper mapper = new ObjectMapper();

    private GrundrissImporterExporter() {
    }

    public static Grundriss importData(String path) {
        try {
            Grundriss deserialized = mapper.readValue(new File(path), Grundriss.class);
            Grundriss instance = Grundriss.getInstance();
            instance.setName(deserialized.getName());
            instance.setBreite(deserialized.getBreite());
            instance.setLaenge(deserialized.getLaenge());
            instance.setChildren(deserialized.getChildren());
            return instance;
        } catch (IOException e) {
            System.err.println("Fehler beim Erstellen eines Grundriss aus JSON: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    // public static boolean exportData() {
    // Grundriss testGrundriss = Grundriss.getInstance();
    // Moebelstueck sofa = new Moebelstueck("sofa", 0, 10, 10, null, new Position(1,
    // 2));
    // Moebelstueck teppich = new Moebelstueck("teppich", 0, 10, 10, null, new
    // Position(1, 2));
    // Moebelstueck stuhl = new Moebelstueck("stuhl", 0, 10, 10, null, new
    // Position(1, 2));
    // Moebelstueck tv = new Moebelstueck("tv", 0, 10, 10, null, new Position(1,
    // 2));
    // teppich.getChildren().add(sofa);
    // teppich.getChildren().add(stuhl);
    // testGrundriss.getChildren().add(teppich);
    // testGrundriss.getChildren().add(tv);

    // try {
    // mapper.writeValue(new File("output.json"), testGrundriss);
    // return true;
    // } catch (IOException e) {
    // System.err.println("Fehler beim Schreiben des Grundriss als JSON: " +
    // e.getMessage());
    // e.printStackTrace();
    // return false;
    // }
    // }

    public static boolean exportData(String path, Grundriss grundriss) {
        try {
            mapper.writeValue(new File(path), grundriss);
            return true;
        } catch (IOException e) {
            System.err.println("Fehler beim Schreiben des Grundriss als JSON: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}