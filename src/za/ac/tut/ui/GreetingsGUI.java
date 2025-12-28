/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

/**
 *
 * @author Khumo
 */
public class GreetingsGUI extends JFrame {

    private JPanel namePnl;
    private JPanel surnamePnl;
    private JPanel nameAndSurnamePnl;
    private JPanel greetingAreaPnl;
    private JPanel btnsPnl;
    private JPanel mainPnl;
    private JPanel headingsPnl;

    
    
    private JLabel headingLbl;
    private JLabel nameLbl;
    private JLabel surnameLbl;
    
    private JTextField nameTxtFld;
     private JTextField surnameTxtFld;
     
     private JTextArea greetingsTxtArea;
     
     private JButton greetBtn;
     private JButton clearBtn;
     private JButton exitBtn;
     
     
    
    public GreetingsGUI() {
        
        setLayout(new BorderLayout());
        setTitle("Greetings UI");
        setSize(500,500);
        setBackground(Color.yellow);
        
        
        //create panels 
         namePnl = new JPanel(new FlowLayout());
         surnamePnl = new JPanel(new FlowLayout());
         
         nameAndSurnamePnl = new JPanel(new GridLayout(2,1));
         greetingAreaPnl = new JPanel(new BorderLayout());
         
         btnsPnl = new JPanel(new FlowLayout());
         mainPnl = new JPanel(new BorderLayout());
         
         
         headingsPnl = new JPanel(new FlowLayout());
         headingsPnl.setBorder(new BevelBorder(BevelBorder.RAISED));
         
         headingLbl = new JLabel("Greetings App");
         nameLbl = new JLabel("Name: ");
         surnameLbl = new JLabel("Surname: ");
         
         nameTxtFld = new JTextField(20);
         surnameTxtFld = new JTextField(20);
         
         
         greetingsTxtArea = new JTextArea(25,40);
         greetingsTxtArea.setEditable(false);
         greetingsTxtArea.setText("Hello [name] [surname]");
         
         greetBtn = new JButton("Greet");
         clearBtn = new JButton("Clear");
         exitBtn = new JButton("Exit");
        
         
         namePnl.add(nameLbl);
         namePnl.add(nameTxtFld);
         
         
         surnamePnl.add(surnameLbl);
         surnamePnl.add(surnameTxtFld);
         
         nameAndSurnamePnl.add(namePnl);
         nameAndSurnamePnl.add(surnamePnl);
         
         
         greetingAreaPnl.add(greetingsTxtArea);
         greetingAreaPnl.setBorder(new TitledBorder(new LineBorder(Color.BLACK), "Greetings Text"));
         
         btnsPnl.add(greetBtn);
         btnsPnl.add(clearBtn);
         btnsPnl.add(exitBtn);
         
         
         headingsPnl.add(headingLbl);
         
         
         mainPnl.add(nameAndSurnamePnl, BorderLayout.NORTH);
         mainPnl.add(greetingAreaPnl, BorderLayout.CENTER);
         mainPnl.add(btnsPnl, BorderLayout.SOUTH);
         
         add(headingsPnl , BorderLayout.NORTH);
         add(mainPnl , BorderLayout.CENTER);
         
         setVisible(true);
          

    }

}
