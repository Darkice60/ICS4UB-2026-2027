/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ics4ubfinalproject;
import java.awt.*;
import javax.swing.*;
public class MenuPanel extends JPanel {
    private javax.swing.JButton settingsBtn;
    private javax.swing.JButton playBtn;
    private javax.swing.JButton exitBtn;
    private Color backgroundColor;
    private Color logoColor;
    private Color playBtnColor;
    private Color settingsBtnColor;
    private Color exitBtnColor;
    public MenuPanel(){
        backgroundColor = new Color(248,248,235);
        logoColor = Color.BLACK;
        playBtnColor = new Color(144,238,144);
        settingsBtnColor = new Color(220,220,220);
        exitBtnColor = new Color(255,204,203);
        setLayout(null);
        setPreferredSize(new Dimension(740,565));
        settingsBtn = new JButton("Settings");
        playBtn = new JButton("Play");
        exitBtn = new JButton("Exit");
        settingsBtn.setBounds(420, 175, 210, 65);
        playBtn.setBounds(420, 285, 210, 65);
        exitBtn.setBounds(420, 390, 210, 65);
        settingsBtn.setBackground(settingsBtnColor);
        playBtn.setBackground(playBtnColor);
        exitBtn.setBackground(exitBtnColor);
        settingsBtn.setFont(new Font("Arial", Font.BOLD, 22));
        playBtn.setFont(new Font("Arial", Font.BOLD, 22));
        exitBtn.setFont(new Font("Arial", Font.BOLD, 22));
        add(settingsBtn);
        add(playBtn);
        add(exitBtn);
        //Add action listeners here
        
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        drawBackground(g2);
        drawMenuFrame(g2);
        drawDiamond(g2);
        drawTitle(g2);
    }
    private void drawBackground(Graphics2D g2){
        g2.setColor(backgroundColor);
        g2.fillRect(0,0,getWidth(),getHeight());
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3));
        g2.drawRect(18, 85, 680, 450);
        
    }
    private void drawMenuFrame(Graphics2D g2){
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3));
        g2.drawRect(270, 155, 375, 305);
        g2.drawLine(270, 260, 645, 260);
        g2.drawLine(270, 380, 645, 380);
    }
    private void drawDiamond(Graphics2D g2){
        g2.setColor(logoColor);
        g2.setStroke(new BasicStroke(6));
        g2.drawLine(253, 130, 420, 313);
        g2.drawLine(420, 313, 253, 493);
        g2.drawLine(253, 493, 85, 313);
        g2.drawLine(85, 313, 253, 130);
    }
    private void drawTitle(Graphics2D g2){
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Torus",Font.BOLD,48));
        g2.drawString("¡nso", 190, 325);
        
    }
    
}
