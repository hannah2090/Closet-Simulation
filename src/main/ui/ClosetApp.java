package ui;

import model.Closet;
import model.Piece;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Scanner;

//closet application
public class ClosetApp {
    private static final String JSON_STORE = "./data/closet.json";
    private Closet closet;
    private Piece piece;
    private Scanner input;
    private String delete;
    private String name;
    private String color;
    private String season;
    private String material;
    private String category;
    private int rating;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    //EFFECTS: runs the Closet Application
    public ClosetApp() throws FileNotFoundException {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runCloset();
    }

    //MODIFIES: this 
    //EFFECTS: processes user input
    private void runCloset() {
        boolean codeRunning = true;
        String userInput = null;

        init(); //create this method

        while (codeRunning) {
            displayMenu();
            userInput = input.next();
            if (userInput.equals("e")) {
                codeRunning = false;
            } else {
                weContinue(userInput);
            }
        }

        System.out.println("Bye pretty princess");

    }

    //MODIFIES: this
    //EFFECTS: initializes accounts
    private void init() {
        closet = new Closet();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");

    }

    //MODIFIES: this
    //EFFECTS: processes user command
    private void weContinue(String command) {
        if (command.equals("a")) {
            doAdd();
        } else if (command.equals("b")) {
            System.out.println("To delete your item, we just need a the name of your item.");
            doDelete();
        } else if (command.equals("c")) {
            viewCloset();
        } else if (command.equals("d")) {
            viewSome();
        } else if (command.equals("s")) {
            saveCloset();
        } else if (command.equals("l")) {
            loadCloset();
        } else {
            System.out.println("Your option chosen is wrong");
        }
    }
    
    //EFFECTS: displays menu of options to the user
    private void displayMenu() {
        System.out.println("\nHello! Welcome to your closet!");
        System.out.println("\nSelect what you want to do!");
        System.out.println("\ta --> add a new item to your closet");
        System.out.println("\tb --> delete an item from your closet");
        System.out.println("\tc --> view your entire closet");
        System.out.println("\td --> view a section of your closet");
        System.out.println("\ts --> save closet to file");
        System.out.println("\tl --> load closet to file");
        System.out.println("\te --> You're ready for your day and you wish to close your closet");
    }

    //MODIFIES: this
    //EFFECTS: adds a piece to the users closet
    private void doAdd() {
        System.out.println("What is the name of your item?");
        name = input.next();

        System.out.println("What is the color of your item?");
        color = input.next();

        System.out.println("What is the material of your item?");
        material = input.next();

        System.out.println("What is your type of clothing?");
        category = input.next();

        System.out.println("Which season do you wear your item in");
        season = input.next();

        System.out.println("rate it on a scale of 1 to 10");
        rating = input.nextInt();
        piece = new Piece(name, color, material, category, season, rating);
        closet.addItem(piece);
    }
    
    //MODIFIES: this
    //EFFECTS: prompts user to enter the name of their item and if found, removes it from the closet
    private void doDelete() {
        boolean there;
        System.out.println("What is the name of your item?");
        delete = input.next();
        there = closet.removeItem(delete);
        if (there) {
            System.out.println("your item was found and removed");
        } else {
            System.out.println("your item could not be found");
        }
    }

    //EFFECTS: displays the entire closet
    private void viewCloset() {
        for (int x = 0; x < closet.getEntireCloset().size(); x++) {
            Piece side = closet.getEntireCloset().get(x);
            name = side.getName();
            color = side.getColor();
            material = side.getMaterial();
            category = side.getCategory();
            season = side.getSeason();
            System.out.println("item name - " + name);
            System.out.println("item color - " + color);
            System.out.println("item material - " + material);
            System.out.println("item type - " + category);
            System.out.println("item season - " + season);
            System.out.println("\n");
        }

    }

    //MODIFIES: this
    //EFFECTS: alters the users viewing closet according to their preference
    private void viewSome() {
        boolean correct;
        correct = false;
        while (correct == false) {
            System.out.println("\nHow would you like to view your closet?");
            closetMenu();
            String thisOne;
            thisOne = null;
            thisOne = input.next();
            boolean checked;
            checked = selection(thisOne);
            correct = checked;
        }
    }

    //MODIFIES: this
    //EFFECTS: alters the viewing closet and takes in user input
    private boolean selection(String thisOne) {
        boolean check = false;
        if (thisOne.equals("a")) {
            colorSort();
            check = true;
        } else if (thisOne.equals("b")) {
            seasonSort();
            check = true;
        } else if (thisOne.equals("c")) {
            materialSort();
            check = true;
        } else if (thisOne.equals("d")) {
            categorySort();
            check = true;
        } else if (thisOne.equals("e")) {
            favoriteSort();
            check = true;
        } else {
            System.out.println("Sorry, your response is invalid.");       
        }
        return check;
    }

    //MODIFIES: this
    //EFFECTS: sorts the viewing closet by color
    private void colorSort() {
        System.out.println("Which color do you wish to see?");
        String response;
        response = null;
        response = input.next();
        boolean checked;
        checked = closet.showColor(response);
        if (checked) {
            viewSomeCloset();
        } else {
            System.out.println("Sorry, you don't have any items in your closet with that description. \n");
        }
        

    }

    //MODIFIES: this
    //EFFECTS: sorts the viewing closet by season
    private void seasonSort() {
        String userInput;
        System.out.println("Which season do you wish to see?");
        userInput = input.next();
        userInput = userInput.toLowerCase();
        if (userInput.equals("fall") || userInput.equals("summer")
                || userInput.equals("winter") || userInput.equals("spring")) {
            boolean checked;
            checked = closet.showSeasonal(userInput);
            if (checked) {
                viewSomeCloset();
            } else {
                System.out.println("Sorry, you don't have any items in your closet with that description. \n");
            }
        } else {
            System.out.println("Your input isn't a correct season.");
        }
    }

    //MODIFIES: this
    //EFFECTS: sorts the viewing closet by material
    private void materialSort() {
        String userInput;
        System.out.println("Which material do you wish to see?");
        userInput = input.next();
        userInput = userInput.toLowerCase();
        boolean checked;
        checked = closet.showMaterialList(userInput);
        if (checked) {
            viewSomeCloset();
        } else {
            System.out.println("Sorry, you don't have any items in your closet with that description. \n");
        }
    }

    //MODIFIES: this
    //EFFECTS: sorts the viewing closet by category
    private void categorySort() {
        String userInput;
        System.out.println("Which category do you wish to see?");
        userInput = input.next();
        closet.showCategory(userInput);
        boolean checked;
        checked = closet.showCategory(userInput);
        if (checked) {
            viewSomeCloset();
        } else {
            System.out.println("Sorry, you don't have any items in your closet with that description. \n");
        }
    }

    //MODIFIES: this
    //EFFECTS: sorts the viewing closet by favorite
    private void favoriteSort() {
        boolean checked;
        checked = closet.showFavoriteList();
        if (checked) {
            viewSomeCloset();
        } else {
            System.out.println("Sorry, you don't have any favorite items stored in your closet. \n");
        }
    }


    //EFFECTS: displays menu of options to user
    private void closetMenu() {
        System.out.println("These are the possible ways to view your closet.");
        System.out.println("\nSelect what you want to do!");
        System.out.println("a --> Color");
        System.out.println("b --> Season");
        System.out.println("c --> Material");
        System.out.println("d --> Category");
        System.out.println("e --> Favorites");
    }

    //EFFECTS: displays the viewing closet to the user
    private void viewSomeCloset() {
        for (int x = 0; x < closet.getSomeCloset().size(); x++) {
            Piece side = closet.getSomeCloset().get(x);
            name = side.getName();
            color = side.getColor();
            material = side.getMaterial();
            category = side.getCategory();
            season = side.getSeason();
            System.out.println("item name - " + name);
            System.out.println("item color - " + color);
            System.out.println("item material - " + material);
            System.out.println("item type - " + category);
            System.out.println("item season - " + season);
            System.out.println("\n");
        }

    }

    // EFFECTS: saves the workroom to file
    private void saveCloset() {
        try {
            jsonWriter.openFile();
            jsonWriter.write(closet);
            jsonWriter.close();
            System.out.println("Saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }
    
        // MODIFIES: this
        // EFFECTS: loads workroom from file
    private void loadCloset() {
        try {
            closet = jsonReader.read();
            System.out.println("Loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}

    //"I used the WorkRoomApp in reference to how Json commands operates within a class"

   


    

