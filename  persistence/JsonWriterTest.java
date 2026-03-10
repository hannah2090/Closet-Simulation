package persistence;

import model.Closet;
import model.Piece;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest {

    @Test 
    void testWriterForInvalidFile() {
        try {
            Closet cl = new Closet();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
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
            writer.open();
            writer.write(cl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCloset.json");
            cl = reader.read();
            assertNull(cl.getEntireCloset());
            assertEquals(0, cl.getEntireCloset().size());
        } catch (IOException e) {
            fail("exception shouldn't have been thrown.");
        }
    }

    @Test
    void testWriterGeneralCloset() {
        try {
            Closet cl = new Closet();
            Piece pieceOne = new Piece("metallica shirt", "black", 
                        "cotton", "t-shirt", "summer", 8);
            Piece pieceTwo = new Piece("1D shirt", "white", 
                        "cotton", "t-shirt", "summer", 6);
            cl.addItem(pieceOne);
            cl.addItem(pieceTwo);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralCloset.json");
            writer.open();
            writer.write(wr);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralWorkroom.json");
            cl = reader.read();
            List<Piece> pieces = cl.getEntireCloset();
            assertEquals(2, pieces.size());
            assertEquals(pieceOne, pieces.get(0));
            assertEquals(pieceTwo, pieces.get(1));

        } catch (IOException e) {
            fail(" The Exception shouldn't have been thrown");
        }
    }

}
