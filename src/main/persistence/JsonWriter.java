package persistence;

import model.Closet;
import org.json.JSONObject;


import java.io.*;

//represents a writer that writes a Json representation of closet to file
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String placedTo;

    //EFFECTS: constructs writer that will write to the placedTo file
    public JsonWriter(String destination) {
        this.placedTo = destination;
    }

    //MODIFIES: this
    //EFFECTS: this wil open the writer, but it will throw FileNotFoundException if
    //the destination file could not be opened
    public void openFile() throws FileNotFoundException {
        writer = new PrintWriter(new File(placedTo));
    }

    // MODIFIES: this
    // EFFECTS: writes the JSON representation of closet to file
    public void write(Closet cl) {
        JSONObject json = cl.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes the writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }


    
}
