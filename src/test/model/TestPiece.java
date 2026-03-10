package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

public class TestPiece {
    private Piece pieceOne;

    @BeforeEach
    void runBefore() {
        pieceOne = new Piece("Lacy Urban Outfitters Top", 
        "Black", "Lace","Going out top", "Summer", 9);
    }

    @Test
    void testConstructor() {
        assertEquals("Lacy Urban Outfitters Top", pieceOne.getName());
        assertEquals("Black", pieceOne.getColor());
        assertEquals("Lace", pieceOne.getMaterial());
        assertEquals("Going out top", pieceOne.getCategory());
        assertEquals("Summer", pieceOne.getSeason());
        assertTrue(pieceOne.getFavorite());

    }
}
