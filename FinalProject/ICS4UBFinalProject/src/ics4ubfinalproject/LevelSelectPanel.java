package ics4ubfinalproject;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LevelSelectPanel extends JPanel {

    private MainGUI mainGUI;
    private JButton backBtn;

    private Color backgroundColor;
    private Color infoColor;
    private Color selectedSongColor;

    private int width;
    private int height;

    // Temporary song names
    private String[] songs = {"Tutorial", "Song 2", "Song 3"};

    // Animation attributes
    private int hoveredSong = -1;
    private int selectedSong = -1;
    private int[] slide = new int[songs.length];
    private Timer timer;

    public LevelSelectPanel(MainGUI mainGUI) {

        this.mainGUI = mainGUI;

        backgroundColor = new Color(248, 248, 235);
        infoColor = new Color(220, 220, 220);
        selectedSongColor = new Color(144, 238, 144);

        setLayout(null);
        setBackground(backgroundColor);

        // Create Back button
        backBtn = new JButton("< Back");
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);

        backBtn.addActionListener(e -> mainGUI.showMainMenu());

        add(backBtn);

        // Animation timer
        timer = new Timer(15, e -> animateSongs());

        // Detect mouse movement
        MouseAdapter mouse = new MouseAdapter() {

            @Override
            public void mouseMoved(MouseEvent e) {
                setHoveredSong(songAt(e.getX(), e.getY()));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setHoveredSong(-1);
            }

            @Override
            public void mousePressed(MouseEvent e) {

                int row = songAt(e.getX(), e.getY());

                if (row != -1 && SwingUtilities.isLeftMouseButton(e)) {
                    selectedSong = row;
                    repaint();
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                mouseMoved(e);
            }
        };

        addMouseMotionListener(mouse);
        addMouseListener(mouse);
    }

    /**
     * Updates which song the mouse is hovering over.
     */
    private void setHoveredSong(int row) {

        if (hoveredSong != row) {
            hoveredSong = row;
            timer.start();
        }
    }

    /**
     * Animates the songs moving in and out.
     */
    private void animateSongs() {

        boolean moving = false;

        for (int i = 0; i < songs.length; i++) {

            int target;

            if (i == hoveredSong) {
                target = 10;
            } else {
                target = 0;
            }

            if (slide[i] < target) {
                slide[i]++;
            } else if (slide[i] > target) {
                slide[i]--;
            }

            if (slide[i] != target) {
                moving = true;
            }
        }

        repaint();

        if (!moving) {
            timer.stop();
        }
    }

    /**
     * Calculates the position and dimensions of each song.
     */
    private Rectangle songBounds(int i) {

        int x = (int)(getWidth() * (0.62 - 0.012 * slide[i]));
        int y = (int)(getHeight() * (0.23 + 0.20 * i));

        int rightX = (int)(getWidth() * 0.975);
        int songWidth = rightX - x;
        int songHeight = (int)(getHeight() * 0.16);

        return new Rectangle(x, y, songWidth, songHeight);
    }

    /**
     * Determines which song the mouse is hovering over.
     */
    private int songAt(int x, int y) {

        for (int i = 0; i < songs.length; i++) {

            if (songBounds(i).contains(x, y)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        width = getWidth();
        height = getHeight();

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        drawInfo(g2);
        drawSongLevels(g2);
        drawBackButton(g2);
        drawFrame(g2);

        g2.dispose();
    }

    /**
     * Draws the outside border of the level selection screen.
     */
    private void drawFrame(Graphics2D g2) {

        int frameX = (int)(width * 0.025);
        int frameY = (int)(height * 0.04);

        int frameWidth = (int)(width * 0.975) - frameX;
        int frameHeight = (int)(height * 0.96) - frameY;

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(5));

        g2.drawRect(frameX, frameY, frameWidth, frameHeight);
    }

    /**
     * Draws the song information section.
     */
    public void drawInfo(Graphics2D g2) {

        int[] xPoints = {
            (int)(width * 0.025),
            (int)(width * 0.59),
            (int)(width * 0.42),
            (int)(width * 0.025)
        };

        int[] yPoints = {
            (int)(height * 0.04),
            (int)(height * 0.04),
            (int)(height * 0.345),
            (int)(height * 0.345)
        };

        // Fill information section
        g2.setColor(infoColor);
        g2.fillPolygon(xPoints, yPoints, 4);

        // Draw outline
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(5));
        g2.drawPolygon(xPoints, yPoints, 4);

        // Song title
        int fontSize = (int)Math.min(height * 0.04, width * 0.029);

        g2.setFont(new Font("Torus", Font.BOLD,
                (int)(fontSize * 1.4)));

        String title;

        if (selectedSong == -1) {
            title = "Song Title";
        } else {
            title = songs[selectedSong];
        }

        g2.drawString(title,
                (int)(width * 0.05),
                (int)(height * 0.13));

        // Song information
        g2.setFont(new Font("Torus", Font.BOLD, fontSize));

        g2.drawString("Time: 00:00",
                (int)(width * 0.05),
                (int)(height * 0.215));

        g2.drawString("Score: _____",
                (int)(width * 0.26),
                (int)(height * 0.215));

        g2.drawString("Amount of Targets: 0",
                (int)(width * 0.05),
                (int)(height * 0.30));
    }

    /**
     * Draws all available song buttons.
     */
    public void drawSongLevels(Graphics2D g2) {

        int curve = (int)(width * 0.025);

        int fontSize = (int)Math.min(
                height * 0.05, width * 0.038);

        g2.setFont(new Font("Torus", Font.BOLD, fontSize));
        g2.setStroke(new BasicStroke(5));

        FontMetrics fm = g2.getFontMetrics();

        for (int i = 0; i < songs.length; i++) {

            Rectangle r = songBounds(i);

            int rightX = r.x + r.width;
            int bottomY = r.y + r.height;

            // Change colour when hovering
            if (i == hoveredSong) {
                g2.setColor(selectedSongColor);
            } else {
                g2.setColor(infoColor);
            }

            // Fill song button
            g2.fillRoundRect(r.x, r.y, r.width,
                    r.height, curve, r.height);

            // Square off the right side
            g2.fillRect(r.x + curve, r.y,
                    r.width - curve, r.height);

            // Draw song outline
            g2.setColor(Color.BLACK);

            g2.drawLine(r.x + curve / 2, r.y,
                    rightX, r.y);

            g2.drawLine(r.x + curve / 2, bottomY,
                    rightX, bottomY);

            g2.drawArc(r.x, r.y, curve,
                    r.height, 90, 180);

            // Centre the song name
            int textX = r.x + (r.width
                    - fm.stringWidth(songs[i])) / 2;

            int textY = r.y + (r.height
                    + fm.getAscent() - fm.getDescent()) / 2;

            g2.drawString(songs[i], textX, textY);
        }
    }

    /**
     * Draws the background of the Back button.
     */
    private void drawBackButton(Graphics2D g2) {

        int[] xPoints = {
            (int)(width * 0.025),
            (int)(width * 0.35),
            (int)(width * 0.295),
            (int)(width * 0.025)
        };

        int[] yPoints = {
            (int)(height * 0.83),
            (int)(height * 0.83),
            (int)(height * 0.96),
            (int)(height * 0.96)
        };

        g2.setColor(infoColor);
        g2.fillPolygon(xPoints, yPoints, 4);

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(5));
        g2.drawPolygon(xPoints, yPoints, 4);
    }

    /**
     * Positions the Back button relative to the panel.
     */
    @Override
    public void doLayout() {

        backBtn.setBounds(
                (int)(getWidth() * 0.025),
                (int)(getHeight() * 0.83),
                (int)(getWidth() * 0.27),
                (int)(getHeight() * 0.13));

        backBtn.setFont(new Font("Torus", Font.BOLD,
                (int)(getHeight() * 0.05)));
    }
}