package ui.tabs;

import javax.swing.*;

import model.Closet;
import model.Piece;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//this class is the add item tab of the gui
//where you can add a new item to your closet
public class AddPanel extends JPanel {
    private JTextField nameField;
    private JTextField colorField;
    private JTextField materialField;
    private JTextField categoryField;
    private JTextField seasonField;
    private JTextField ratingField;
    private Closet closet;
    private JTabbedPane tabbedPane;
    private ViewClosetPanel vc;
    private JButton addItemButton;
    private JButton returnHomeButton;

    //EFFECTS - creates the add panel where the user can add an item to a closet, they
    //are prompted to add different details about their closet
    public AddPanel(Closet closet, JTabbedPane tabbedPane, ViewClosetPanel vc) {
        setBackground(new Color(225, 182, 200));
        this.closet = closet;
        this.tabbedPane = tabbedPane;
        this.vc = vc;
        setLayout(new GridLayout(8, 2, 10, 10));
        Font font = new Font("Times New Roman", Font.ITALIC, 13);

        // Labels and fields
        nameFieldAdd(font);
        colorFieldAdd(font);
        materialFieldAdd(font);
        categoryFieldAdd(font);
        seasonFieldAdd(font);
        ratingFieldAdd(font);

        // this is the add Item Button
        addItemButton = new JButton("Add Item");
        addItemButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        addItemButton.addActionListener(new AddItemAction());
        add(addItemButton);

        //this is the return home button
        returnHomeButton = new JButton("Return Home");
        returnHomeButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        returnHomeButton.addActionListener(e -> returnHome());
        add(returnHomeButton);

    }

    //EFFECTS - creates a label that shows the color
    private void colorFieldAdd(Font font) {
        JLabel color = new JLabel("Color:");
        color.setFont(font);
        add(color);
        colorField = new JTextField(15);
        colorField.setBackground(new Color(250, 182, 200));
        colorField.setFont(font);
        add(colorField);
    }

    //EFFECTS - creates a label that shows the name
    private void nameFieldAdd(Font font) {
        JLabel name = new JLabel("Name:");
        name.setFont(font);
        add(name);
        nameField = new JTextField(15);
        nameField.setBackground(new Color(250, 182, 200));
        nameField.setFont(font);
        add(nameField);
    }

    //EFFECTS - creates a label that shows the material
    private void materialFieldAdd(Font font) {
        JLabel material = new JLabel("Material:");
        material.setFont(font);
        add(material);
        materialField = new JTextField(15);
        materialField.setBackground(new Color(250, 182, 200));
        materialField.setFont(font);
        add(materialField);
    }


    //EFFECTS - creates a label that shows the category
    private void categoryFieldAdd(Font font) {
        JLabel category = new JLabel("Category:");
        category.setFont(font);
        add(category);
        categoryField = new JTextField(15);
        categoryField.setBackground(new Color(250, 182, 200));
        categoryField.setFont(font);
        add(categoryField);
    }

    //EFFECTS - creates a label that shows the season
    private void seasonFieldAdd(Font font) {
        JLabel season = new JLabel("Season:");
        season.setFont(font);
        add(season);
        seasonField = new JTextField(15);
        seasonField.setBackground(new Color(250, 182, 200));
        seasonField.setFont(font);
        add(seasonField);
    }

    //EFFECTS - creates a label that shows the rating
    private void ratingFieldAdd(Font font) { 
        JLabel rating = new JLabel("Rating (1-10):");
        rating.setFont(font);
        add(rating);
        ratingField = new JTextField(15);
        ratingField.setBackground(new Color(250, 182, 200));
        ratingField.setFont(font);
        add(ratingField);
    }


    //MODIFIES - this
    //EFFECTS - overrides the actionListener in the add item button to ensure that the item is successfully 
    //being added
    private class AddItemAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String name = nameField.getText();
                String color = colorField.getText();
                String material = materialField.getText();
                String category = categoryField.getText();
                String season = seasonField.getText();
                int rating = Integer.parseInt(ratingField.getText());

                if (isDuplicate(name)) {
                    JOptionPane.showMessageDialog(
                            AddPanel.this, "Item already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Piece piece = new Piece(name, color, material, category, season, rating);
                closet.addItem(piece);
                JOptionPane.showMessageDialog(
                            AddPanel.this, "Item added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields(); 
                vc.addingItems();
                

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                            AddPanel.this, "Please enter a valid rating (1-10).", "Error", JOptionPane.ERROR_MESSAGE);
            }

        }

        //EFFECTS - checks if their are duplicate items being added
        private boolean isDuplicate(String name) {
            for (Piece p : closet.getEntireCloset()) {
                if (p.getName().equalsIgnoreCase(name)) {
                    return true;
                }
            }
            return false;
        }

        //EFFECTS - resets the fields to ""
        private void clearFields() {
            nameField.setText("");
            colorField.setText("");
            materialField.setText("");
            categoryField.setText("");
            seasonField.setText("");
            ratingField.setText("");
        }
    }

    //EFFECTS - return to the home tab
    private void returnHome() {
        tabbedPane.setSelectedIndex(0);
    }

    // private void updateViewPanel() {
    //     if (vc != null) { 
    //         vc.refresh();
    //     }
    // }
}

//In order to do this, I copied pieces of code from the smart home application and the alarm system application


