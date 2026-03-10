package persistence;

import model.Closet;
import model.Piece;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest {
    
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Closet cl = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyCloset() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCloset.json");
        try {
            Closet cl = reader.read();
            assertEquals(0, cl.getEntireCloset().size());
            assertEquals(0, cl.getSomeCloset().size());
        } catch (IOException e) {
            fail("Could not read from the file");
        }
    }

    @Test
    void testReaderGeneralCloset() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCloset.json");
        try {
            Closet cl = reader.read();
            List<Piece> pieces = cl.getEntireCloset();
            List<Piece> piecesTwo = cl.getSomeCloset();
            Piece pieceOne = new Piece("metallica shirt", "black", 
                        "cotton", "t-shirt", "summer", 8);
            Piece pieceTwo = new Piece("1D shirt", "white", 
                        "cotton", "t-shirt", "summer", 6);
            assertEquals(2, pieces.size());
            assertEquals(1, piecesTwo.size());
            checkPiece(pieceOne, pieces.get(0));
            checkPiece(pieceTwo, pieces.get(1));
            checkPiece(pieceTwo, piecesTwo.get(0));
        } catch (IOException e) {
            fail("Couldn't read from the file");
        }
    }
}

//"I used the WorkRoomApp in reference to how Json reader testing operates"