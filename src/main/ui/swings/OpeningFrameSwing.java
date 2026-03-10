package ui.swings;

import javax.swing.*;

import model.Closet;
import persistence.JsonReader;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

//this is the class where the main method is ran 
//a fram is created that has a panel that give you two buttons to either create a new closet
//or load the old closet
//the closet is then instantiated and it calls on the closetAppSwing class
public class OpeningFrameSwing extends JFrame {
    private JFrame frame;
    private Closet closet;
    private JButton loadClosetButton;
    private JButton newClosetButton;
    private JsonReader jsonReader;
    private JPanel panel;
    private static final String JSON_STORE = "./data/closet.json";

    //EFFECTS: constructs the opening frame for console with buttons and a greeting
    public OpeningFrameSwing() {
        jsonReader = new JsonReader(JSON_STORE);
        setBackground(new Color(225, 182, 200));
        frame = new JFrame("Closet Application");
        Font font = new Font("Times New Roman", Font.ITALIC, 13);
        init(font);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel = new JPanel();
        setLayout(new GridLayout(8, 4, 10, 10));

        //placeGreeting();
        loadingCloset();
        // savingCloset();
        newCloset();
        frame.add(panel);
    }

    //MODIFIES - this
    //EFFECTS: configures the frame
    private void init(Font font) {
        frame.setFont(font);
        frame.setBackground(Color.PINK);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());
    }

    //MODIFIES - this
    //EFFECTS: creates a loading closet button which allows the user to load an already existing closet
    private void loadingCloset() { 
        loadClosetButton = new JButton("Load Closet");
        loadClosetButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        loadClosetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //the ability to load should be implemented here
                try {
                    closet = jsonReader.read();
                    JOptionPane.showMessageDialog(
                            OpeningFrameSwing.this, 
                            "Your Closet has been Loaded", "Success", JOptionPane.INFORMATION_MESSAGE);
                        SwingUtilities.invokeLater(() -> new ClosetAppSwing(closet));
                        frame.dispose();
                } catch (IOException p) {
                    JOptionPane.showMessageDialog(
                            OpeningFrameSwing.this, "The file could not be found", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }   
            }
        });

        panel.add(loadClosetButton);
    }

    //MODIFIES - this
    //EFFECTS: creates a new closet button which allows the user to create a new closet
    private void newCloset() {
        newClosetButton = new JButton("New Closet");
        newClosetButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
        newClosetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                closet = new Closet();  
                JOptionPane.showMessageDialog(
                            OpeningFrameSwing.this, 
                            "Your Closet has been created", "Success", JOptionPane.INFORMATION_MESSAGE);
                SwingUtilities.invokeLater(() -> new ClosetAppSwing(closet));
                frame.dispose();
            }
        });

        panel.add(newClosetButton);
    }

    // Main method with splash screen integration
    public static void main(String[] args) {
        JWindow splashScreen = new JWindow();
        JPanel content = new JPanel(new BorderLayout());
        JLabel splashLabel = new JLabel((
                    new ImageIcon("src/main/ui/swings/Pop culture.jpeg")));
        content.add(splashLabel, BorderLayout.CENTER);
        JProgressBar progressBar = progress();
        content.add(progressBar, BorderLayout.SOUTH);
        splashScreen.getContentPane().add(content);
        splashScreen.setSize(700, 480);
        splashScreen.setLocationRelativeTo(null);
        splashScreen.setVisible(true);
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                TimeUnit.SECONDS.sleep(3);
                return null;
            }

            @Override
            protected void done() {
                splashScreen.dispose();
                SwingUtilities.invokeLater(OpeningFrameSwing::new); // Launch main application
            }
        }.execute();
    }
        
    //EFFECTS: creates and configures the progress bar
    private static JProgressBar progress() {
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setBackground(Color.pink);
        progressBar.setValue(0);
        progressBar.setStringPainted(true); // Show the loading text
        progressBar.setString("Your Closet will see you soon");
        return progressBar;
    }


    // private void savingCloset() { //this is a button for viewing the entire closet
    //     saveClosetButton = new JButton("Save Closet");
    //     saveClosetButton.setFont(new Font("Times New Roman", Font.ITALIC, 13));
    //     saveClosetButton.addActionListener(new ActionListener() {
    //         @Override
    //         public void actionPerformed(ActionEvent e) {
    //             //the ability to save should be implemented here
    //             try {
    //                 jsonWriter.openFile();
    //                 jsonWriter.write(closet);
    //                 jsonWriter.close();
    //                 JOptionPane.showMessageDialog(
    //                         OpeningPanel.this, 
    //                         "Your Closet has been Saved", "Success", JOptionPane.INFORMATION_MESSAGE);
    //             } catch (FileNotFoundException p) {
    //                 JOptionPane.showMessageDialog(
    //                         OpeningPanel.this, "The file could not be found", "Error", JOptionPane.ERROR_MESSAGE);
    //                 return;
    //             }
    //         }
    //     });

    //     panel.add(saveClosetButton);
    // }

    // public Closet changing() {
    //     return closet;
    // }

}

//In order to do this, I copied pieces of code from the smart home application and the alarm system application

