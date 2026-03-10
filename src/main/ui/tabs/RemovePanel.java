package ui.tabs;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.Closet;
import model.Piece;

//this is the removeitem tab of the gui
//this is where you can remove an existing item from your closet
public class RemovePanel extends JPanel {
    private JTextField nameField;
    private JButton removeItemButton;
    private JButton returnHomeButton;
    private Closet closet;
    private JTabbedPane tabbedPane;
    private ViewClosetPanel vs;


    //EFFECTS: constructs a remove tab for console with buttons
    public RemovePanel(Closet closet, JTabbedPane tabbedPane, ViewClosetPanel vs) {
        setBackground(new Color(225, 182, 200));
        this.closet = closet;
        this.tabbedPane = tabbedPane;
        this.vs = vs;

        setLayout(new GridLayout(8, 8, 10, 10));

        // Label and field for item name
        Font font = new Font("Times New Roman", Font.ITALIC,13);
        JLabel name = new JLabel("Item Name:");
        name.setFont(font);
        add(name);
        nameField = new JTextField(15);
        nameField.setBackground(new Color(250, 182, 200));
        add(nameField);

        // Remove button
        removeItemButton = new JButton("Remove Item");
        removeItemButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        removeItemButton.addActionListener(new RemoveItemAction());
        add(removeItemButton);
        
        returnHomeButton = new JButton("Return Home");
        returnHomeButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        returnHomeButton.setPreferredSize(new Dimension(10, 10));
        returnHomeButton.addActionListener(e -> returnHome());
        add(returnHomeButton);
    }

    //EFFECTS: overrides the removeItem button action so the item can be successfully removed from the closet
    private class RemoveItemAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                        RemovePanel.this, "Please enter an item name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Piece itemToRemove = null;
            for (Piece piece : closet.getEntireCloset()) {
                if (piece.getName().equalsIgnoreCase(name)) {
                    itemToRemove = piece;
                }
            }

            if (itemToRemove != null) {
                String pointer = itemToRemove.getName();
                closet.removeItem(pointer);
                JOptionPane.showMessageDialog(
                        RemovePanel.this, "Item removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(
                        RemovePanel.this, "Item not found in closet.", "Error", JOptionPane.ERROR_MESSAGE);
            }
            vs.addingItems();
        }

        private void clearFields() {
            nameField.setText("");
        }
    }

    //EFFECTS: returns back to the home tab
    private void returnHome() {
        tabbedPane.setSelectedIndex(0);
    }
}

//In order to do this, I copied pieces of code from the smart home application and the alarm system application
