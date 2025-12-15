/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lcs;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author omari
 */
public class Page {
    
    private Color background = new Color(0x1B3C53);   // deep navy
    private Color panelColor = new Color(0x234C6A);   // navy blue
    private Color textFieldColor = new Color(0x456882); // steel blue
    private Color textPrimary = new Color(0xE3E3E3);  // light gray
    private Color textWhite = Color.WHITE;            // white text

    private Color buttonColor = new Color(0x234C6A);  // default button
    private Color buttonHover = new Color(0x1B3C53);  // hover darker

    private Color borderColor = new Color(0xE3E3E3);  // border color

    
    private JFrame frame;
    private String x="",y="";


    
    
    
    public Page() {
        frame = new JFrame("LCS");
        frame.setSize(1000,800);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        JPanel base = new JPanel();
        base.setBackground(background);
        base.setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(background);
        titlePanel.setPreferredSize(new Dimension(1000,60));
        
        JPanel left = new JPanel();
        left.setBackground(panelColor);
        left.setPreferredSize(new Dimension(60,800));
        
        JPanel right = new JPanel();
        right.setBackground(panelColor);
        right.setPreferredSize(new Dimension(60,800));
        
        JLabel title = new JLabel("Longest Common Subsequence");
        title.setForeground(textPrimary);
        title.setFont(new Font("Segoe UI",Font.BOLD,33));
        
        JLabel str1 = new JLabel("Enter String X:");
        str1.setForeground(textPrimary);
        str1.setFont(new Font("Segoe UI",Font.BOLD,28));
        
        JLabel str2 = new JLabel("Enter String Y:");
        str2.setForeground(textPrimary);
        str2.setFont(new Font("Segoe UI",Font.BOLD,28));
        
        JTextField txt1 = new JTextField(x);
        txt1.setBackground(textFieldColor);
        txt1.setForeground(textWhite);
        txt1.setCaretColor(textWhite);
        txt1.setFont(new Font("Segoe UI",Font.BOLD,28));
        
        JTextField txt2 = new JTextField(y);
        txt2.setBackground(textFieldColor);
        txt2.setForeground(textWhite);
        txt2.setCaretColor(textWhite);
        txt2.setFont(new Font("Segoe UI",Font.BOLD,28));
        
        JPanel bottom = new JPanel();
        bottom.setBackground(background);
        bottom.setPreferredSize(new Dimension(1000,60));
        
        JPanel input = new JPanel();
        input.setBackground(panelColor);
        input.setLayout(new BoxLayout(input, BoxLayout.Y_AXIS));
        
        JPanel row1 = new JPanel();
        row1.setBackground(panelColor);
        row1.setLayout(new GridLayout(1,2,20,20));
        
        JPanel row2 = new JPanel();
        row2.setBackground(panelColor);
        row2.setLayout(new GridLayout(1,2,20,20));
        
        JPanel row3 = new JPanel();
        row3.setBackground(panelColor);
        row3.setLayout(new FlowLayout(FlowLayout.CENTER,20,0));
        
        JButton brute = makeButton("Run Brute Force");
        JButton dynamic = makeButton("Run Dynamic");
        JButton compare = makeButton("Compare");

        dynamic.addActionListener(e->{
            x=txt1.getText();
            y=txt2.getText();
            dynamic();
            frame.setVisible(false);
        });
        
        brute.addActionListener(e->{
            x=txt1.getText();
            y=txt2.getText();
            brute();
            frame.setVisible(false);
        });
        compare.addActionListener(e->{
            x=txt1.getText();
            y=txt2.getText();
            compare();
            frame.setVisible(false);
        });
        
        
        
        row1.add(str1);
        row1.add(txt1);
        row2.add(str2);   
        row2.add(txt2);
        input.add(Box.createVerticalStrut(250));
        input.add(row1);
        input.add(Box.createVerticalStrut(20));
        input.add(row2);
        input.add(Box.createVerticalStrut(20));
        row3.add(brute);
        row3.add(dynamic);
        row3.add(compare);
        input.add(row3);
        input.add(Box.createVerticalStrut(200));
        
        titlePanel.add(title);
        base.add(titlePanel,BorderLayout.NORTH);
        base.add(input,BorderLayout.CENTER);
        base.add(left,BorderLayout.EAST);
        base.add(right,BorderLayout.WEST);
        base.add(bottom,BorderLayout.SOUTH);
        frame.add(base);
        frame.setVisible(true);
    }
        
    public void dynamic()
    {
        JFrame f = new JFrame("LCS Dynamic");
        f.setSize(1000,800);
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        
        JPanel base = new JPanel();
        base.setBackground(background);
        base.setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(background);
        titlePanel.setPreferredSize(new Dimension(1000,60));
        
        JPanel left = new JPanel();
        left.setBackground(panelColor);
        left.setPreferredSize(new Dimension(60,800));
        
        JPanel right = new JPanel();
        right.setBackground(panelColor);
        right.setPreferredSize(new Dimension(60,800));
        
        JLabel title = new JLabel("Longest Common Subsequence Dynamic");
        title.setForeground(textPrimary);
        title.setFont(new Font("Segoe UI",Font.BOLD,33));
         
        LCSDynamic lcs = new LCSDynamic();
        LCSResultDynamic r = lcs.run(x,y);
        int[][] table = r.x;
        
        JLabel str1 = new JLabel("LCS Length = " + r.length);
        str1.setForeground(textPrimary);
        str1.setFont(new Font("Segoe UI",Font.BOLD,28));
        
        JLabel str2 = new JLabel("Longest LCS is \"" + r.lcs + "\"");
        str2.setForeground(textPrimary);
        str2.setFont(new Font("Segoe UI",Font.BOLD,28));
        
        JPanel bottom = new JPanel();
        bottom.setBackground(background);
        bottom.setPreferredSize(new Dimension(1000,60));
        
        JPanel input = new JPanel();
        input.setBackground(panelColor);
        input.setLayout(new BoxLayout(input, BoxLayout.Y_AXIS));
        
        JPanel row1 = new JPanel();
        row1.setBackground(panelColor);
        row1.setLayout(new GridLayout(table.length,table[0].length,0,0));
        
        JPanel row2 = new JPanel();
        row2.setBackground(panelColor);
        row2.setLayout(new GridLayout(2,1,20,20));
        
        JPanel row3 = new JPanel();
        row3.setBackground(panelColor);
        row3.setLayout(new FlowLayout(FlowLayout.CENTER,20,0));
        
        JButton back = makeButton("Back");

        back.addActionListener(e->{
            frame.setVisible(true);
            f.dispose();
        });
        
        for(int i=0;i<table.length;i++)
        {
            for(int j=0;j<table[0].length;j++)
            {
                row1.add(makeTxtField(table[i][j]+""));
            }

        }
        
        
        row2.add(str1);
        row2.add(str2);
        input.add(Box.createVerticalStrut(50));
        input.add(row1);
        input.add(Box.createVerticalStrut(20));
        input.add(row2);
        input.add(Box.createVerticalStrut(20));
        row3.add(back);
        input.add(row3);
        input.add(Box.createVerticalStrut(50));
        
        titlePanel.add(title);
        base.add(titlePanel,BorderLayout.NORTH);
        base.add(input,BorderLayout.CENTER);
        base.add(left,BorderLayout.EAST);
        base.add(right,BorderLayout.WEST);
        base.add(bottom,BorderLayout.SOUTH);
        f.add(base);
        f.setVisible(true);
    }
    
    private void brute()
    {
        JFrame f = new JFrame("LCS Brute-Force");
        f.setSize(1000,800);
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        
        JPanel base = new JPanel();
        base.setBackground(background);
        base.setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(background);
        titlePanel.setPreferredSize(new Dimension(1000,60));
        
        JPanel left = new JPanel();
        left.setBackground(panelColor);
        left.setPreferredSize(new Dimension(60,800));
        
        JPanel right = new JPanel();
        right.setBackground(panelColor);
        right.setPreferredSize(new Dimension(60,800));
        
        JLabel title = new JLabel("Longest Common Subsequence Brute-Force");
        title.setForeground(textPrimary);
        title.setFont(new Font("Segoe UI",Font.BOLD,33));
        
        LCSBruteForce lcs = new LCSBruteForce();
        LCSResult r = lcs.run(x,y);
        
        JLabel str1 = new JLabel("LCS Length = " + r.length);
        str1.setForeground(textPrimary);
        str1.setFont(new Font("Segoe UI",Font.BOLD,28));
        
        JLabel str2 = new JLabel("Longest LCS is \"" + r.lcs + "\"");
        str2.setForeground(textPrimary);
        str2.setFont(new Font("Segoe UI",Font.BOLD,28));
        
        JPanel bottom = new JPanel();
        bottom.setBackground(background);
        bottom.setPreferredSize(new Dimension(1000,60));
        
        JPanel input = new JPanel();
        input.setBackground(panelColor);
        input.setLayout(new BoxLayout(input, BoxLayout.Y_AXIS));
               
        JPanel row2 = new JPanel();
        row2.setBackground(panelColor);
        row2.setLayout(new GridLayout(2,1,20,20));
        
        JPanel row3 = new JPanel();
        row3.setBackground(panelColor);
        row3.setLayout(new FlowLayout(FlowLayout.CENTER,20,0));
        
        JButton back = makeButton("Back");

        back.addActionListener(e->{
            frame.setVisible(true);
            f.dispose();
        });
        
        row2.add(str1);
        row2.add(str2);
        input.add(Box.createVerticalStrut(50));
        input.add(row2);
        input.add(Box.createVerticalStrut(20));
        row3.add(back);
        input.add(row3);
        input.add(Box.createVerticalStrut(50));
        
        titlePanel.add(title);
        base.add(titlePanel,BorderLayout.NORTH);
        base.add(input,BorderLayout.CENTER);
        base.add(left,BorderLayout.EAST);
        base.add(right,BorderLayout.WEST);
        base.add(bottom,BorderLayout.SOUTH);
        f.add(base);
        f.setVisible(true);
    }
    
    private void compare()
    {
        JFrame f = new JFrame("LCS Comparison");
        f.setSize(1000,800);
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        JPanel base = new JPanel();
        base.setBackground(background);
        base.setLayout(new BorderLayout());

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(background);
        titlePanel.setPreferredSize(new Dimension(1000,60));

        JLabel title = new JLabel("Brute Force vs Dynamic Programming");
        title.setForeground(textPrimary);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titlePanel.add(title);

        JPanel center = new JPanel();
        center.setBackground(panelColor);
        center.setLayout(new GridLayout(1, 2, 40, 0));
        center.setBorder(BorderFactory.createEmptyBorder(50, 60, 50, 60));

        LCSBruteForce bruteAlg = new LCSBruteForce();
        LCSDynamic dynAlg = new LCSDynamic();

        LCSResult bruteRes = bruteAlg.run(x, y);
        LCSResultDynamic dynRes = dynAlg.run(x, y);

        JPanel brutePanel = new JPanel();
        brutePanel.setBackground(panelColor);
        brutePanel.setLayout(new BoxLayout(brutePanel, BoxLayout.Y_AXIS));

        JLabel bruteTitle = new JLabel("Brute Force");
        bruteTitle.setForeground(textPrimary);
        bruteTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));

        JLabel bruteLen = new JLabel("LCS Length: " + bruteRes.length);
        JLabel bruteTime = new JLabel("Execution Time: " + bruteRes.timeMs + " ns");
        JLabel bruteStr = new JLabel("LCS: \"" + bruteRes.lcs + "\"");

        styleCompareLabel(bruteLen);
        styleCompareLabel(bruteTime);
        styleCompareLabel(bruteStr);

        brutePanel.add(bruteTitle);
        brutePanel.add(Box.createVerticalStrut(20));
        brutePanel.add(bruteLen);
        brutePanel.add(Box.createVerticalStrut(10));
        brutePanel.add(bruteTime);
        brutePanel.add(Box.createVerticalStrut(10));
        brutePanel.add(bruteStr);

        JPanel dynPanel = new JPanel();
        dynPanel.setBackground(panelColor);
        dynPanel.setLayout(new BoxLayout(dynPanel, BoxLayout.Y_AXIS));

        JLabel dynTitle = new JLabel("Dynamic Programming");
        dynTitle.setForeground(textPrimary);
        dynTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));

        JLabel dynLen = new JLabel("LCS Length: " + dynRes.length);
        JLabel dynTime = new JLabel("Execution Time: " + dynRes.timeMs + " ns");
        JLabel dynStr = new JLabel("LCS: \"" + dynRes.lcs + "\"");

        styleCompareLabel(dynLen);
        styleCompareLabel(dynTime);
        styleCompareLabel(dynStr);

        dynPanel.add(dynTitle);
        dynPanel.add(Box.createVerticalStrut(20));
        dynPanel.add(dynLen);
        dynPanel.add(Box.createVerticalStrut(10));
        dynPanel.add(dynTime);
        dynPanel.add(Box.createVerticalStrut(10));
        dynPanel.add(dynStr);

        center.add(brutePanel);
        center.add(dynPanel);

        JPanel bottom = new JPanel();
        bottom.setBackground(background);
        bottom.setPreferredSize(new Dimension(1000,70));

        JButton back = makeButton("Back");
        back.addActionListener(e -> {
            frame.setVisible(true);
            f.dispose();
        });
        bottom.add(back);

        base.add(titlePanel, BorderLayout.NORTH);
        base.add(center, BorderLayout.CENTER);
        base.add(bottom, BorderLayout.SOUTH);

        f.add(base);
        f.setVisible(true);
    }

    
    private JButton makeButton(String text) {
        JButton btn = new JButton(text);

        btn.setBackground(buttonColor);
        btn.setForeground(textPrimary);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(180, 50));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(buttonHover);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(buttonColor);
            }
        });

        return btn;
    }

    private JTextField makeTxtField(String txt)
    {
        JTextField txtf = new JTextField(txt);
        txtf.setBackground(textFieldColor);
        txtf.setForeground(textWhite);
        txtf.setCaretColor(textWhite);
        txtf.setFont(new Font("Segoe UI",Font.BOLD,28));
        txtf.setEditable(false);
        return txtf;
    }
    
    private void styleCompareLabel(JLabel lbl) 
    {
        lbl.setForeground(textPrimary);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
    }

}
