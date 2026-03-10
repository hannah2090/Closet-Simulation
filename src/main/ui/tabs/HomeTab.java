package ui.tabs;

import javax.swing.*;

import model.Closet;
import model.Piece;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

//this is the home tab panel, this is where the user is given a selection of buttons 
//which makes edits to their closet
public class HomeTab extends JPanel {
    private JLabel greetingTwo;
    private Closet closet;
    private JTabbedPane tabbedPane;
    private JButton addItemButton;
    private JButton removeItemButton;
    private JButton viewClosetButton;
    private JButton loadClosetButton;
    private JButton saveClosetButton;
    private JsonWriter jsonWriter;
    private ViewClosetPanel vc;
    private static final String JSON_STORE = "./data/closet.json";

    //EFFECTS: constructs a home tab for console with buttons and a greeting
    public HomeTab(Closet closet, JTabbedPane tabbedPane, ViewClosetPanel viewCloset) {
        jsonWriter = new JsonWriter(JSON_STORE);
        this.vc = viewCloset;
        setBackground(new Color(225, 182, 200));
        this.closet = closet;
        this.tabbedPane = tabbedPane;

        setLayout(new GridLayout(8, 4, 10, 10));

        //placeGreeting();
        addingItem();
        removingItem();
        viewingCloset();
        // loadingCloset();
        savingCloset();
    }

    //EFFECTS: creates greeting at top of console
    private void placeGreeting() {
        //greeting = new JLabel("Hello!", JLabel.CENTER);
        Font font = new Font("Times New Roman", Font.ITALIC, 25);
        //greeting.setFont(font);
        greetingTwo = new JLabel("Options", JLabel.CENTER);
        greetingTwo.setFont(font);
        
        //greeting.setSize(WIDTH, HEIGHT / 3);
        //add(greeting);
        add(greetingTwo);

    }

    //EFFECTS: creates a button that moves you to the add item tab
    private void addingItem() { //this is for adding item
        addItemButton = new JButton("Add Item");
        addItemButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        addItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(2);
            }
        });

        this.add(addItemButton);
    }

    //EFFECTS: creates a button that moves you to the remove item tab
    private void removingItem() { //this is for removing item
        removeItemButton = new JButton("Remove Item");
        removeItemButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        removeItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(3);
            }
        });

        this.add(removeItemButton);
    }

    //EFFECTS: creates a button that moves you to the view closet tab
    private void viewingCloset() { //this is a button for viewing the entire closet
        viewClosetButton = new JButton("View Closet");
        viewClosetButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        viewClosetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(1);
            }
        });

        this.add(viewClosetButton);
    }

    //EFFECTS: creates a button that allows you to save the current state of your application
    private void savingCloset() { //this is a button for viewing the entire closet
        saveClosetButton = new JButton("Save Closet");
        saveClosetButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        saveClosetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //the ability to save should be implemented here
                try {
                    jsonWriter.openFile();
                    jsonWriter.write(closet);
                    jsonWriter.close();
                    JOptionPane.showMessageDialog(
                            HomeTab.this, "Your Closet has been Saved", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (FileNotFoundException p) {
                    JOptionPane.showMessageDialog(
                            HomeTab.this, "The file could not be found", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        });

        this.add(saveClosetButton);
    }


}

//In order to do this, I copied pieces of code from the smart home application and the alarm system application