/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ics4ubfinalproject;

import java.awt.*;
import javax.swing.*;

public class MenuPanel extends JPanel {
    private MainGUI mainGUI;
    private javax.swing.JButton settingsBtn;
    private javax.swing.JButton playBtn;
    private javax.swing.JButton exitBtn;
    private Color backgroundColor;
    private Color logoColor;
    private Color playBtnColor;
    private Color settingsBtnColor;
    private Color exitBtnColor;
    private int width;
    private int height;

    public MenuPanel(MainGUI mainGUI) {
        this.mainGUI = mainGUI;
        backgroundColor = new Color(248, 248, 235);
        logoColor = new Color(211,211,211);
        playBtnColor = new Color(144, 238, 144);
        settingsBtnColor = new Color(220, 220, 220);
        exitBtnColor = new Color(255, 204, 203);
        setLayout(null);
        settingsBtn = new JButton("⚙ Settings");
        playBtn = new JButton("▶︎ Play");
        exitBtn = new JButton("⊗ Exit");
        settingsBtn.setBackground(settingsBtnColor);
        playBtn.setBackground(playBtnColor);
        exitBtn.setBackground(exitBtnColor);
        settingsBtn.setFont(new Font("Torus", Font.BOLD, 32));
        playBtn.setFont(new Font("Torus", Font.BOLD, 32));
        exitBtn.setFont(new Font("Torus", Font.BOLD, 32));
        add(settingsBtn);
        add(playBtn);
        add(exitBtn);
        //Add action listeners here
        playBtn.addActionListener(e -> mainGUI.showLevelSelect());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        width = getWidth();
        height = getHeight();
        positionButtons();
        Graphics2D g2 = (Graphics2D) g;
        drawBackground(g2);
        drawMenuFrame(g2);
        drawDiamond(g2);
        drawTitle(g2);
    }

    private void drawBackground(Graphics2D g2) {
        g2.setColor(backgroundColor);
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.setColor(Color.BLACK);

    }

    private void drawMenuFrame(Graphics2D g2) {

        int frameX = (int) (width * 0.36);
        int frameY = (int) (height * 0.25);

        int frameWidth = (int) (width * 0.50);
        int frameHeight = (int) (height * 0.50);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(7));
        g2.drawLine(frameX - (int)(width * 0.055), frameY, frameX + frameWidth + (int) (width * 0.05), frameY);
        g2.drawLine(frameX + (int)(width * 0.04), frameY + frameHeight / 3, frameX + frameWidth + (int) (width * 0.05), frameY + frameHeight / 3);
        g2.drawLine(frameX + (int)(width * 0.04), frameY + 2 * frameHeight / 3, frameX + frameWidth + (int) (width * 0.05), frameY + 2 * frameHeight / 3);
        g2.drawLine(frameX - (int)(width * 0.055), frameY + frameHeight, frameX + frameWidth + (int) (width * 0.05), frameY + frameHeight);
        g2.drawLine(frameX + frameWidth + (int)(width * 0.05), frameY, frameX + frameWidth + (int) (width * 0.05), frameY + frameHeight);
    }

    /**
     * Draw the diamond in respect to the canvas's width and height
     *
     * @param g2
     */
    private void drawDiamond(Graphics2D g2) {
        int centerX = width / 4;
        int centerY = height / 2;
        int diamondWidth = (int)(width * 0.23) ;
        int diamondHeight = (int)(height*0.38);
        g2.setColor(logoColor);
        int[] xPoints = new int[]{centerX, centerX + diamondWidth, centerX, centerX - diamondWidth};
        int[] yPoints = new int[]{centerY - diamondHeight, centerY, centerY + diamondHeight, centerY};
        g2.fillPolygon(xPoints, yPoints,4);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(6));
        g2.drawLine(centerX, centerY - diamondHeight, centerX + diamondWidth, centerY);
        g2.drawLine(centerX + diamondWidth, centerY, centerX, centerY + diamondHeight);
        g2.drawLine(centerX, centerY + diamondHeight, centerX - diamondWidth, centerY);
        g2.drawLine(centerX - diamondWidth, centerY, centerX, centerY - diamondHeight);
    }

    private void drawTitle(Graphics2D g2) {
        int fontSize = (int)(height * 0.12);
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Torus", Font.BOLD, fontSize));
        int titleX = (int)(width * 0.17);
        int titleY = (int)(height * 0.53);
        g2.drawString("¡nso", titleX, titleY);

    }
    private void positionButtons() {
    int buttonWidth = (int)(width * 0.40);
    int buttonHeight = (int)(height * 0.1);
    int buttonX = (int)(width * 0.50);
    int settingsY = (int)(height * 0.285);
    int playY = (int)(height * 0.455);
    int exitY = (int)(height * 0.625);
    settingsBtn.setBounds(buttonX, settingsY, buttonWidth, buttonHeight);
    playBtn.setBounds(buttonX, playY, buttonWidth, buttonHeight);
    exitBtn.setBounds(buttonX, exitY, buttonWidth, buttonHeight);
}

}
