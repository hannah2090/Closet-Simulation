package ui.swings;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

import model.Closet;
import model.EventLog;
import ui.tabs.AddPanel;
import ui.tabs.HomeTab;
import ui.tabs.RemovePanel;
import ui.tabs.ViewClosetPanel;
import model.Event;
import model.EventLog;

//this creates a new frame where the user is able to add a new item to their closet, remove an item from their closet
//or view their entire closet
public class ClosetAppSwing {
    private JFrame frame;
    private Closet closet;
    private JTabbedPane tabbedPane;
    private ViewClosetPanel viewCloset;

    //MODIFIES - this
    //EFFECTS - assigns the closet to the field closet, creates a new frame with a tabbedPane
    //add the addItem, removeItem, viewCloset, Home tabs to the frame and then displays it
    public ClosetAppSwing(Closet closet) {
        this.closet = closet;
        frame = new JFrame("Closet Application");
        bothersome();
        Font font = new Font("Times New Roman", Font.ITALIC, 13);
        init(font);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        viewCloset = null;
        viewCloset = new ViewClosetPanel(closet, tabbedPane);
        tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(Color.PINK);
        tabbedPane.setTabPlacement(JTabbedPane.BOTTOM);
        // Add Panels for each functionality
        tabbedPane.add(createHomePanel(), 0);
        tabbedPane.setTitleAt(0, "Home");
        tabbedPane.add(createViewPanel(), 1);
        tabbedPane.setTitleAt(1, "View Closet");
        tabbedPane.add(createAddPanel(), 2);
        tabbedPane.setTitleAt(2, "Add Item");
        tabbedPane.add(createRemovePanel(), 3);
        tabbedPane.setTitleAt(3, "Remove Item");
        // tabbedPane.add(createOpeningPanel(), 4);
        // tabbedPane.setTitleAt(4, "Save/Load");
        frame.add(tabbedPane, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private void bothersome() {
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                printLog(EventLog.getInstance());
                System.exit(0);
            }
        });
    }

    //EFFECTS - configures the frame
    private void init(Font font) {
        frame.setFont(font);
        frame.setBackground(Color.PINK);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());
    }

    //EFFECTS - initializes the home tab
    public JPanel createHomePanel() {
        HomeTab homePanel = new HomeTab(closet, tabbedPane, viewCloset);
        return homePanel;
    }

    //EFFECTS - initializes the add tab
    private JPanel createAddPanel() {
        AddPanel addItem = new AddPanel(closet, tabbedPane, viewCloset);
        return addItem;
    }

    //EFFECTS - initializes the remove tab
    private JPanel createRemovePanel() {
        RemovePanel removeItem = new RemovePanel(closet, tabbedPane, viewCloset);
        return removeItem;
    }

    //EFFECTS - initializes the view Closet tab
    private ViewClosetPanel createViewPanel() {
        return viewCloset;
    }

    // private JPanel createOpeningPanel() {
    //     OpeningPanel openPanel = new OpeningPanel(closet, tabbedPane, viewCloset);
    //     return openPanel;
    // }

    // public static void main(String[] args) {
    //     SwingUtilities.invokeLater(() -> new ClosetAppSwing());
    // }

    private void printLog(EventLog el) {
        System.out.println("EVENT LOG: ");
	for (Event next : el) {
	    System.out.println(next.toString());
        }
    }

}

//In order to do this, I copied pieces of code from the smart home application and the alarm system application