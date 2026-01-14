import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class sda {
    public static void main(String[] args) {

        
        JFrame frame = new JFrame("Fahrenheit to Celsius Converter");
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        JLabel label = new JLabel("Enter Fahrenheit:");
        label.setBounds(20, 20, 150, 30);
        frame.add(label);

       
        JTextField inputField = new JTextField();
        inputField.setBounds(150, 20, 100, 30);
        frame.add(inputField);

       
        JButton convertBtn = new JButton("Convert");
        convertBtn.setBounds(80, 70, 120, 30);
        frame.add(convertBtn);

        JLabel resultLabel = new JLabel("Celsius: ");
        resultLabel.setBounds(20, 120, 250, 30);
        frame.add(resultLabel);

        
        convertBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double f = Double.parseDouble(inputField.getText());
                    double c = celciusconverter(f);
                    if(c>40){
                        resultLabel.setText("It's too hot in Celsius: " + String.format("%.2f", c));
                    }else if(c>25&&c<=40){
                        resultLabel.setText("It's normal in Celsius: " + String.format("%.2f", c));
                    }else{
                        resultLabel.setText("It's cold  in Celsius: " + String.format("%.2f", c));}
                        
                
                    
                
                    } catch (Exception ex) {
                    resultLabel.setText("Please enter a valid number!");}}});  frame.setVisible(true);}
        public static double celciusconverter(double f) {
                    return (f - 32) * 5 / 9;
                }}
