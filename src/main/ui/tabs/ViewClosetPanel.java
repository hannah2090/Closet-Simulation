package ui.tabs;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import model.Closet;
import model.Piece;


//this class creates a panel where the user is able to view all the items in their closet
public class ViewClosetPanel extends JPanel {
    private Closet closet;
    private JList<String> itemList;
    private JTabbedPane tabbedPane;
    private JList<String> viewLabel;
    private List<Piece> itemsPiece;
    private DefaultListModel<String> listModel;
    private List<Piece> items;
    private JScrollPane scrollPane;
    private JList<String> list;

    //creates the viewCloset panel that show all the items in the closet
    public ViewClosetPanel(Closet closet, JTabbedPane tabbedPane) {
        setBackground(new Color(225, 182, 200));
        this.closet = closet;
        this.tabbedPane = tabbedPane;

        setLayout(new BorderLayout());
        setBackground(Color.PINK);

        listModel = new DefaultListModel<>();
        //listModel.addElement("1");
        list = new JList<>(listModel);
        list.setFont(new Font("Times New Roman", Font.ITALIC, 16));
        list.setBackground(new Color(225, 182, 200));
        scrollPane = new JScrollPane(list);
        add(scrollPane);

        items = closet.getEntireCloset();
        addingItems();
        // viewLabel = new JList<>();
        // viewLabel.add("There are no items in your closet");
    
        // Font font= new Font("Monospaced", Font.ITALIC, 13);
        // viewLabel.setFont(font);
        // viewLabel.setSize(WIDTH, HEIGHT / 3);
        // JScrollPane scrollPane = new JScrollPane(itemList);
        // add(scrollPane, BorderLayout.CENTER);
        // add(backgroundPanel, BorderLayout.CENTER);
        // add(viewLabel);

        // // updateItemList();
    }

    //EFFECTS - this causes the viewCloset panel to reset allowing for it to be updated after
    //an item has been added or removed
    private void reset() {
        listModel.clear();
        List<Piece> itemsAgain = closet.getEntireCloset();
        if (itemsAgain.size() == 0) {
            listModel.addElement("There are no items to display");
        } else {
            for (int x = 0; x < itemsAgain.size(); x++) {
                Piece p = itemsAgain.get(x);
                if (p.getFavorite()) {
                    listModel.addElement(p.getName() + " - p.s... you love this item <3");
                } else {
                    listModel.addElement(p.getName());
                }
            }
        }
    }

    //EFFECTS: this calls on reset() method
    public void addingItems() {
        reset(); // Ensure no old data persists and add a new element
    }



    // public void refresh() {
    //     updateItemList();
    // }
}

//In order to do this, I copied pieces of code from the smart home application and the alarm system application

