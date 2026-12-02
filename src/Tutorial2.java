/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author natas
 */

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
public class Tutorial2 {
    
    public Tutorial2(){
    //Create the main window
    JFrame frame = new JFrame("Swing Tutorial2");
    
    //Set window properties
    frame.setSize(400, 300);
    frame.setLayout(null); //Allows custom positioning
    
    //Create a Label
    JLabel label = new JLabel("Welcome to Tutorial 2!");
    label.setBounds(120, 50, 150, 30);
    
    //Create a Button
    JButton button = new JButton("Click Me");
    button.setBounds(130, 100, 100, 40);
    
    //Add the components to the frame
    frame.add(label);
    frame.add(button);
    
    //Make the window visible
    frame.setVisible(true);
    
    //Ensure the program stops running when the window is closed
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  
    }
    
    public static void main(String[]args){
    
    //Run the program
    new Tutorial2();
    }
    
}
