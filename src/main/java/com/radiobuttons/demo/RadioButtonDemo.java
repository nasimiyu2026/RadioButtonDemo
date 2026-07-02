package com.radiobuttons.demo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

/**
 * A simple Swing application that uses five radio buttons to let the
 * user choose which kind of pet image is displayed.
 *
 * Images are expected on the classpath at:
 *   src/main/resources/images/animals/bird.png
 *   src/main/resources/images/animals/cat.png
 *   src/main/resources/images/animals/dog.png
 *   src/main/resources/images/animals/rabbit.png
 *   src/main/resources/images/animals/pig.png
 *
 * @author PC
 */
public class RadioButtonDemo extends JFrame {

    private static final String IMAGE_PATH = "/images/animals/";

    private JRadioButton birdButton;
    private JRadioButton catButton;
    private JRadioButton dogButton;
    private JRadioButton rabbitButton;
    private JRadioButton pigButton;

    private JLabel imageLabel;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // --- Radio buttons ---
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        // Match the screenshot: Pig is selected by default
        pigButton.setSelected(true);

        birdButton.setMnemonic('B');
        catButton.setMnemonic('C');
        dogButton.setMnemonic('D');
        rabbitButton.setMnemonic('R');
        pigButton.setMnemonic('P');

        ButtonGroup petGroup = new ButtonGroup();
        petGroup.add(birdButton);
        petGroup.add(catButton);
        petGroup.add(dogButton);
        petGroup.add(rabbitButton);
        petGroup.add(pigButton);

        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);

        // --- Image display area ---
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(300, 300));
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        mainPanel.add(radioPanel, BorderLayout.WEST);
        mainPanel.add(imageLabel, BorderLayout.CENTER);

        add(mainPanel);

        PetSelectionListener listener = new PetSelectionListener();
        birdButton.addActionListener(listener);
        catButton.addActionListener(listener);
        dogButton.addActionListener(listener);
        rabbitButton.addActionListener(listener);
        pigButton.addActionListener(listener);

        // Show the initial selection (Pig) without popping up a message box
        updateImage("pig");
    }

    /**
     * Handles clicks on any of the five radio buttons: updates the
     * displayed image and shows a message box confirming the selection.
     */
    private class PetSelectionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String selected = ((JRadioButton) e.getSource()).getText();
            updateImage(selected.toLowerCase());

            JOptionPane.showMessageDialog(
                    RadioButtonDemo.this,
                    "You selected: " + selected,
                    "Pet Selection",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    /**
     * Loads and displays the image for the given animal name
     * (expects a lowercase name matching a file under
     * /images/animals/, e.g. "pig" -> /images/animals/pig.png).
     */
    private void updateImage(String animal) {
        String path = IMAGE_PATH + animal + ".png";
        URL imgUrl = getClass().getResource(path);

        if (imgUrl != null) {
            ImageIcon icon = new ImageIcon(imgUrl);
            Image scaled = icon.getImage().getScaledInstance(280, 280, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText(null);
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("Image not found: " + animal + ".png");
        }
    }
}