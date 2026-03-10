
package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;


//represents a Closet that has the ability to add a piece of clothing, remove a piece of clothing
// and view all items in your closet by color, favorite, and season

public class Closet implements Writable {

    private ArrayList<Piece> allItems; //this is the entirety of the users closet
    private ArrayList<Piece> someItems; //this is the part of the closet that the user wants to view
/*
 * MODIFIES: this
 * EFFECTS: initializes a closet, initializes the allItems list and someItems list
 */

    public Closet() {
        allItems = new ArrayList<>();
        someItems = new ArrayList<>();
    }

    //MODIFIES: this
    //EFFECTS: inserts the piece into the closet
    public void addItem(Piece piece) {
        allItems.add(piece);
        EventLog.getInstance().logEvent(new Event("Added Item to the closet"));
    }

    //MODIFIES: this
    //EFFECTS: inserts the piece into the partial closet
    public void addSomeItem(Piece piece) {
        someItems.add(piece);
    }

/* 
 *   REQUIRES: itemName != null && itemName exists in the closet && allItems is not an empty list
 *   MODIFIES: this
 *   EFFECTS: removes the piece with the itemName
*/

    public boolean removeItem(String itemName) {
        boolean found = false;
        Piece currentOne;
        int y;
        y = 0;
        while (y < allItems.size()) {
            currentOne = allItems.get(y);
            if (currentOne.getName().equals(itemName)) {
                allItems.remove(y);
                if (someItems.contains(currentOne)) {
                    someItems.remove(currentOne);
                }
                found = true;
                y--;
            }
            y++;
        }
        EventLog.getInstance().logEvent(new Event("Removed Item from the closet"));
        if (found == false) {
            EventLog.getInstance().logEvent(new Event("Item was not found in the closet so couldn't be removed"));
        }
        return found; 
    }

    
    

    public ArrayList<Piece> getEntireCloset() {
        EventLog.getInstance().logEvent(new Event("The Entire Closet is taken"));
        return allItems;
    }

    public ArrayList<Piece> getSomeCloset() {
        return someItems;
    }
/* 
 *   MODIFIES: this
 *   EFFECTS: sets someItems to only have pieces that's category == whichCategory
*/

    public boolean showCategory(String whichCategory) {
        someItems.clear();
        boolean found = false;
        Piece currentOne;
        for (int y = 0; y < allItems.size(); y++) {
            currentOne = allItems.get(y);
            if (currentOne.getCategory().equals(whichCategory)) {
                addSomeItem(currentOne);
                found = true;
            }
        }
        return found;
    }

/* 
 *   MODIFIES: this
 *   EFFECTS: sets someItems to only have pieces that's color == whichColor
*/

    public boolean showColor(String whichColor) {
        someItems.clear();
        boolean found = false;
        Piece currentOne;
        for (int y = 0; y < allItems.size(); y++) {
            currentOne = allItems.get(y);
            if (currentOne.getColor().equals(whichColor)) {
                addSomeItem(currentOne);
                found = true;
            }
        }
        return found;
    }

/* 
 *   MODIFIES: this
 *   EFFECTS: sets someItems to only have pieces that's season == whichSeason
*/

    public boolean showSeasonal(String whichSeason) {
        someItems.clear();
        Piece currentOne;
        boolean found = false;
        for (int y = 0; y < allItems.size(); y++) {
            currentOne = allItems.get(y);
            if (currentOne.getSeason().equals(whichSeason)) {
                addSomeItem(currentOne);
                found = true;
            }
        }
        return found;
    }

/* 
 *   MODIFIES: this
 *   EFFECTS: sets someItems to only have pieces that's favorite = true
*/

    public boolean showFavoriteList() {
        someItems.clear();
        Piece currentOne;
        boolean found = false;
        for (int y  = 0; y < allItems.size(); y++) {
            currentOne = allItems.get(y);
            if (currentOne.getFavorite() == true) {
                addSomeItem(currentOne);
                found = true;
            }
        }
        return found;
    }

/* 
 *   MODIFIES: this
 *   EFFECTS: sets someItems to only have pieces that's material = whichMaterial
*/

    public boolean showMaterialList(String whichMaterial) {
        someItems.clear();
        Piece currentOne;
        boolean found = false;
        for (int y = 0; y < allItems.size(); y++) {
            currentOne = allItems.get(y);
            if (currentOne.getMaterial().equals(whichMaterial)) {
                addSomeItem(currentOne);
                found = true;
            }
        }
        return found;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("all Items", allItemsToJson());
        json.put("some Items", someItemsToJson());
        return json;
    }

    // EFFECTS: returns pieces in this class as a JSON array
    private JSONArray allItemsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Piece p : allItems) {
            jsonArray.put(p.toJson());
        }
        
        return jsonArray;
    }

    // EFFECTS: returns pieces in this class as a JSON array
    private JSONArray someItemsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Piece p : someItems) {
            jsonArray.put(p.toJson());
        }

        return jsonArray;
    }


}

//"I used the WorkRoomApp in reference to how Json commands operates within a class"