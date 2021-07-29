import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.*;

import java.util.*;

public class Frame extends JFrame {
    private JPanel p = new JPanel();
    JTextField tx = new JTextField("");
    JLabel label = new JLabel(" ");
    private GridBagConstraints c = new GridBagConstraints();
    private GridBagConstraints m = new GridBagConstraints();
    private JButton[][] btns = new JButton[5][4];
    private Font font = new Font("Tahoma", Font.PLAIN, 18);
    private Font font2 = new Font("Tahoma", Font.PLAIN, 16);

    CompoundBorder cbRed = BorderFactory.createCompoundBorder(
        new LineBorder(new Color(184, 0, 0)), 
        BorderFactory.createEmptyBorder(5, 5, 5, 5));

    CompoundBorder cbBlue = BorderFactory.createCompoundBorder(
        new LineBorder(new Color(12, 53, 94)), 
        BorderFactory.createEmptyBorder(5, 5, 5, 5));

    private String[][] btnLabels = {
        {"(", ".", ")", "\u00F7"},
        {"7", "8", "9", "\u00D7"},
        {"4", "5", "6", "\u2212"},
        {"1", "2", "3", "+"},
        {"\u00B1", "0", "C", "="}
    };

    private String[][] symbols = {
        {"(", ".", ")", "/"},
        {"7", "8", "9", "*"},
        {"4", "5", "6", "-"},
        {"1", "2", "3", "+"}
    };

    private Color cl1 = new Color(212, 210, 205);
    private Color cl2 = new Color(240, 240, 240);

    ActionListener al = new ActionListener() {

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton jb;
            jb = (JButton) e.getSource();
            tx.setText(tx.getText() + jb.getText());
        }
        
    };

    Frame(String title) {
        super(title);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(300, 380);
        setLayout(new GridBagLayout());
        setLocationRelativeTo(null);
    }

    public void initial() {
        p.setBackground(new Color(155, 160, 165));
        getContentPane().setBackground(new Color(155, 160, 165));
        tx.setSize(200, 500);
        tx.setBorder(new LineBorder(Color.RED));
        p.setSize(50,500);
        tx.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {changedUpdate(e);}
            public void removeUpdate(DocumentEvent e) {changedUpdate(e);}

            public void changedUpdate(DocumentEvent e) {
                tx.setBorder(cbBlue);
                label.setText(" ");
            }
        });
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 0.5;
        c.weighty = 0.5;
        c.gridy = 0;
        c.insets = new Insets(3,3,3,3);
        c.ipady = 18;
        add(tx, c);
        c.insets = new Insets(5,5,5,5);
        c.ipady = 0;
        c.gridy = 1;
        add(label, c);
        c.insets = new Insets(2,2,2,2);
        c.ipady = 16;
        c.gridy = 2;
        add(p, c);
        p.setLayout(new GridBagLayout());
        c.insets = new Insets(2, 2, 2, 2);
        tx.setBorder(cbBlue);
        label.setFont(font2);
        tx.setFont(font);
        for(int i=0; i<5; i++) {
            for(int j=0; j<4; j++) {
                btns[i][j] = new JButton(btnLabels[i][j]);
                if(i<4 && i>0 && j<3 || (i==4 && j==1))
                    {
                        btns[i][j].setBorder(new LineBorder(Color.LIGHT_GRAY));
                        btns[i][j].setBackground(cl1);
                    }
                else {
                    btns[i][j].setBorder(new LineBorder(cl1));
                    btns[i][j].setBackground(cl2);
                }
                btns[i][j].setFont(font);
                btns[i][j].setFocusPainted(false);
                c.gridx = j;
                c.gridy = i;
                p.add(btns[i][j], c);
            }
        }

        addListeners();
        
        setResizable(false);
        setVisible(true);
    }


    private void addListeners() {
        for(int i=0; i<4; i++) {
            for(int j=0; j<3; j++) {
                btns[i][j].addActionListener(al);
            }
        }

        btns[0][3].addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tx.setText(tx.getText() + "/");
            }
        });

        btns[1][3].addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tx.setText(tx.getText() + "*");
            }
        });
        btns[2][3].addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tx.setText(tx.getText() + "-");
            }
        });
        btns[3][3].addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tx.setText(tx.getText() + "+");
            }
        });
        btns[4][3].addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Calculator.calculate(tx.getText());
            }
        });
        btns[4][0].addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tx.setText("-(" + tx.getText() + ")");
            }
        });
        btns[4][1].addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tx.setText(tx.getText() + "0");
            }
        });
        btns[4][2].addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tx.setText("");
            }
        });
    }
        


}