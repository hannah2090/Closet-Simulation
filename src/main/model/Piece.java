package model;

import org.json.JSONObject;
import persistence.Writable;

//this class allows you to create an item to add into your closet
public class Piece implements Writable {
    private String name; //this is the nsame of the item
    private String color; //this is the color of the piece of clothing
    private String material; //this is the material of the piece of clothing
    private String typeOfClothing; //this is what category the clothing fits under
    private String season; //this is the season that this item can be worn in
    private boolean favorite; //this is the score it gives to the piece of clothing out of 10
    private int originalVal;
/* 
    REQUIRES: the name of the item shouldn't match an already existing piece name in the closet class,
    pRating <= 10 && pRating >= 0.
    MODIFIES: this
    EFFECTS: name on Piece is set to pName;
    color on Piece is set to pColor;
    material on Piece is set to pMaterial;
    typeOfClothing on Piece is set to pType;
    season on Piece is set to pSeason;
    if pRating >= 8, then favorite on piece
    is set to true. Otherwise, it is set to false.
*/

    public Piece(String pieceName, String pieceColor,
            String pieceMaterial, String pieceType, String pieceSeason, int pieceRating) {
        name = pieceName;
        color = pieceColor;
        material = pieceMaterial;
        typeOfClothing = pieceType;
        season = pieceSeason;
        originalVal = pieceRating;
        if (pieceRating >= 8) {
            favorite = true;
        } else {
            favorite = false;
        }
    }

    public String getName() {
        return name;
    }
    
    public String getCategory() {
        return typeOfClothing;
    }

    public String getSeason() {
        return season;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }

    public boolean getFavorite() {
        return favorite;
    }
    
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("color", color);
        json.put("material", material);
        json.put("type", typeOfClothing);
        json.put("season", season);
        json.put("favorite?", originalVal);
        return json;
    }

}

//"I used the WorkRoomApp in reference to how Json commands operates within a class"
