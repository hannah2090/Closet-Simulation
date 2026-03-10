package persistence;

import model.Closet;
import model.Piece;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

//this class represents a reader that reads closet from Json data stored from file
public class JsonReader {
    private String source;

    //EFFECTS: constructs the reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    //EFFECTS: reads the closet from file and then return it
    //if an error occurs when reading, throws IOException
    public Closet read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseCloset(jsonObject);
    }

    //EFFECTS: reads source file as a String and then returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    //EFFECTS: parses through the closet from JsonObject and then returns it 
    private Closet parseCloset(JSONObject jsonObject) {
        Closet cl = new Closet();
        addPieces(cl, jsonObject);
        addSomePieces(cl, jsonObject);
        return cl;
    }

    // MODIFIES: cl
    // EFFECTS: parses thingies from JSON object and adds them to the closet
    private void addPieces(Closet cl, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("all Items");
        for (Object json : jsonArray) {
            JSONObject nextPiece = (JSONObject) json;
            addPiece(cl, nextPiece);
        }
    }

    // MODIFIES: cl
    // EFFECTS: parses thingies from JSON object and adds them to the closet
    private void addSomePieces(Closet cl, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("some Items");
        for (Object json : jsonArray) {
            JSONObject nextPiece = (JSONObject) json;
            addSomePiece(cl, nextPiece);
        }
    }

    // MODIFIES: cl
    // EFFECTS: parses piece from JSON object and adds it to closet
    private void addPiece(Closet cl, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String color = jsonObject.getString("color");
        String material = jsonObject.getString("material");
        String typeOfClothing = jsonObject.getString("type");
        String season = jsonObject.getString("season");
        int originalVal = jsonObject.getInt("favorite?");
        Piece piece = new Piece(name, color, material, typeOfClothing, season, originalVal);
        cl.addItem(piece);
    }

    // MODIFIES: cl
    // EFFECTS: parses piece from JSON object and adds it to closet
    private void addSomePiece(Closet cl, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String color = jsonObject.getString("color");
        String material = jsonObject.getString("material");
        String typeOfClothing = jsonObject.getString("type");
        String season = jsonObject.getString("season");
        int originalVal = jsonObject.getInt("favorite?");
        Piece piece = new Piece(name, color, material, typeOfClothing, season, originalVal);
        cl.addSomeItem(piece);
    }




    
}
