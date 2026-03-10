package persistence;

import model.Closet;
import model.Piece;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest extends JsonTest {

    @Test 
    void testWriterForInvalidFile() {
        try {
            Closet cl = new Closet();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.openFile();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyCloset() {
        try {
            Closet cl = new Closet();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyCloset.json");
            writer.openFile();
            writer.write(cl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCloset.json");
            cl = reader.read();
            assertEquals(0, cl.getEntireCloset().size());
        } catch (IOException e) {
            fail("exception shouldn't have been thrown.");
        }
    }

    @Test
    void testWriterGeneralCloset() {
        try {
            Closet cl = new Closet();
            Piece pieceOne = createPiece();
            Piece pieceTwo = createPieceTwo();
            createCloset(cl, pieceOne, pieceTwo);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralCloset.json");
            writer.openFile();
            writer.write(cl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralCloset.json");
            cl = reader.read();
            ArrayList<Piece> pieces = new ArrayList<>();
            ArrayList<Piece> two = new ArrayList<>();
            pieces = cl.getEntireCloset();
            two = cl.getSomeCloset();
            assertEquals(1, two.size());
            assertEquals(2, pieces.size());
            checkPiece(pieceOne, pieces.get(0));
            checkPiece(pieceTwo, pieces.get(1)); 
            checkPiece(pieceTwo, two.get(0));
            
        } catch (IOException e) {
            fail(" The Exception shouldn't have been thrown");
        }
    }

    private Piece createPiece() {
        Piece one = new Piece("metallica shirt", "black", 
                "cotton", "t-shirt", "summer", 8);
        return one;
    }

    private Piece createPieceTwo() {
        Piece one = new Piece("1D shirt", "white", 
                "cotton", "t-shirt", "summer", 6);
        return one;
    }

    private void createCloset(Closet cl, Piece pieceOne, Piece pieceTwo) {
        cl.addItem(pieceOne);
        cl.addItem(pieceTwo);
        cl.addSomeItem(pieceTwo);
    }



    

}

//"I used the WorkRoomApp in reference to how Json writer testing operates"