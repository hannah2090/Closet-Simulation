package persistence;

import model.Piece;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkPiece(Piece one, Piece two) {
        assertEquals(one.getName(), two.getName());
        assertEquals(one.getColor(), two.getColor());
        assertEquals(one.getCategory(), two.getCategory());
        assertEquals(one.getMaterial(), two.getMaterial());
    }
}
