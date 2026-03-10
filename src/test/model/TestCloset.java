package model;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestCloset {
    private Closet closetOne;
    private Piece pieceOne;
    private Piece pieceTwo;
    private Piece pieceThree;
    private ArrayList<Piece> listOne = new ArrayList<>();
    private ArrayList<Piece> listTwo = new ArrayList<>();
    private Closet closetTwo;
    private Closet closetThree;


    @BeforeEach
    void runBefore() {
        pieceOne = new Piece("Zara low rise jeans", "Dark blue", "Cotton", "Jeans", "Summer", 8);
        pieceTwo = new Piece("Hollister low cut sweater", "Green", "Wool", "Sweater", "Fall", 6);
        pieceThree = new Piece("Hollister high cut sweater", "Blue", "Wool", "Sweater", "Fall", 8);
        closetOne = new Closet();
        closetOne.addItem(pieceOne);
        listOne.add(0, pieceOne);
        closetTwo = new Closet();
        closetTwo.addItem(pieceOne);
        listTwo.add(pieceOne);
        listTwo.add(pieceThree);
        closetThree = new Closet();
        closetThree.addItem(pieceTwo);
    }

    @Test
    void testConstructor() {
        assertEquals(listOne,closetOne.getEntireCloset());
    }

    @Test
    void testAddingItem() {
        closetOne.addItem(pieceTwo);
        listOne.add(pieceTwo);
        assertEquals(listOne, closetOne.getEntireCloset());
        closetOne.addItem(pieceThree);
        listOne.add(pieceThree);
        assertEquals(listOne, closetOne.getEntireCloset());
    }

    @Test
    void testremovingItem() {
        closetOne.addSomeItem(pieceOne);
        closetOne.removeItem(pieceOne.getName());
        listOne.remove(pieceOne);
        assertEquals(listOne, closetOne.getEntireCloset());
        assertEquals(0, closetOne.getSomeCloset().size());
        closetTwo.addItem(pieceTwo);
        closetTwo.addItem(pieceThree);
        closetTwo.removeItem(pieceTwo.getName());
        assertEquals(listTwo, closetTwo.getEntireCloset());
    }

    @Test
    void testShowingCategory() {
        assertTrue(closetOne.showCategory("Jeans"));
        assertFalse(closetOne.showCategory("Boots"));
    }

    @Test
    void testShowingColor() {
        assertTrue(closetOne.showColor("Dark blue"));
        assertFalse(closetOne.showColor("Black"));
    }

    @Test
    void testShowingSeasonal() {
        assertTrue(closetOne.showSeasonal("Summer"));
        assertFalse(closetOne.showSeasonal("Spring"));
    }

    @Test
    void testShowingFavoriteList() {
        assertTrue(closetOne.showFavoriteList());
        assertFalse(closetThree.showFavoriteList());
    }

    @Test
    void testShowingMaterialList() {
        assertTrue(closetOne.showMaterialList("Cotton"));
        assertFalse(closetOne.showMaterialList("Nylon"));
    }

    @Test
    void testPartialCloset() {
        closetOne.showMaterialList("Cotton");
        assertEquals(listOne, closetOne.getSomeCloset());

    }

    
}
