package ui;

import java.io.FileNotFoundException;

//class that used to run the closet application
public class Main {
    public static void main(String[] args) {
        try {
            new ClosetApp();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }
}

//"I used the WorkRoomApp in reference to how Json commands operates within the main function"
