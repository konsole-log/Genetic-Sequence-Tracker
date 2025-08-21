/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package geneticSequenceTracker.ui;

/**
 *
 * @author HP
 */
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BoxLayout;
import javax.swing.JScrollPane;

public class visualiseForm extends javax.swing.JFrame {

    private final String seq;

    public visualiseForm(String seqName, String seq) {
        this.seq = seq;
        initComponents();
        setLocationRelativeTo(null);
        sequenceNameLabel.setText(seqName);
        visualise();
    }

    private void visualise() {
        visualisePanel.removeAll();
        visualisePanel.repaint();

        JPanel backgroundPanel = new JPanel();
        backgroundPanel.setLayout(new BoxLayout(backgroundPanel, BoxLayout.Y_AXIS));

        // ===== Sequence Drawing Panel =====
        JPanel drawPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setFont(new Font("JetBrains Mono", Font.BOLD, 18)); // fixed font size

                String sequence = seq.toUpperCase().trim();
                int size = Math.max(20, getWidth() / 40); // responsive box size
                int spacing = size + 5;
                int charsPerRow = Math.max(1, (getWidth() - 100) / spacing);

                int x = 0, y = size + 20;
                int count = 0;

                for (char c : sequence.toCharArray()) {
                    if (count % charsPerRow == 0) {
                        int rowLength = Math.min(charsPerRow, sequence.length() - count);
                        int rowWidth = rowLength * spacing;
                        x = (getWidth() - rowWidth) / 2;
                        if (count != 0) {
                            y += size + 40; // next row
                        }
                    }

                    switch (c) {
                        case 'A' ->
                            g2.setColor(new Color(255, 99, 132));
                        case 'T' ->
                            g2.setColor(new Color(54, 162, 235));
                        case 'G' ->
                            g2.setColor(new Color(75, 192, 192));
                        case 'C' ->
                            g2.setColor(new Color(153, 102, 255));
                        default ->
                            g2.setColor(Color.GRAY);
                    }
                    g2.fillRect(x + 1, y + 1, size - 1, size - 1);

                    g2.setColor(Color.WHITE);
                    g2.drawString(String.valueOf(c), x + size / 3, y + size + 18);

                    x += spacing;
                    count++;
                }
            }
        };

        // ===== Pie Chart Panel =====
        JPanel piePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                String sequence = seq.toUpperCase().trim();
                int countA = 0, countT = 0, countG = 0, countC = 0, countOther = 0;

                for (char c : sequence.toCharArray()) {
                    switch (c) {
                        case 'A' ->
                            countA++;
                        case 'T' ->
                            countT++;
                        case 'G' ->
                            countG++;
                        case 'C' ->
                            countC++;
                        default ->
                            countOther++;
                    }
                }

                int total = sequence.length();
                if (total == 0) {
                    return;
                }

                double percA = countA * 360.0 / total;
                double percC = countC * 360.0 / total;
                double percT = countT * 360.0 / total;
                double percG = countG * 360.0 / total;

                int pieSize = Math.min(getWidth(), getHeight()) / 2;
                int pieX = (getWidth() - pieSize) / 2;
                int pieY = 60;

                // Draw title
                g2.setFont(new Font("JetBrains Mono", Font.BOLD, 18));
                g2.setColor(Color.WHITE);
                String title = "Composition of Nucleotides";
                int titleWidth = g2.getFontMetrics().stringWidth(title);
                g2.drawString(title, (getWidth() - titleWidth) / 2, 30);

                int startAngle = 0;

                // Pie slices
                g2.setColor(new Color(255, 99, 132));
                g2.fillArc(pieX, pieY, pieSize, pieSize, startAngle, (int) percA);
                startAngle += percA;

                g2.setColor(new Color(153, 102, 255));
                g2.fillArc(pieX, pieY, pieSize, pieSize, startAngle, (int) percC);
                startAngle += percC;

                g2.setColor(new Color(54, 162, 235));
                g2.fillArc(pieX, pieY, pieSize, pieSize, startAngle, (int) percT);
                startAngle += percT;

                g2.setColor(new Color(75, 192, 192));
                g2.fillArc(pieX, pieY, pieSize, pieSize, startAngle, (int) percG);

                g2.setColor(Color.WHITE);
                g2.drawOval(pieX, pieY, pieSize, pieSize);

                // Draw legends
                g2.setFont(new Font("JetBrains Mono", Font.BOLD, 16));
                int legendX = pieX + pieSize + 40;
                int legendY = pieY + 70;
                int legendStep = 30;

                g2.setColor(new Color(255, 99, 132));
                g2.fillRect(legendX, legendY, 20, 20);
                g2.setColor(Color.WHITE);
                g2.drawString("Adenine(A): " + String.format("%.2f", countA * 100.0 / total) + "%", legendX + 30, legendY + 16);

                g2.setColor(new Color(153, 102, 255));
                g2.fillRect(legendX, legendY + legendStep, 20, 20);
                g2.setColor(Color.WHITE);
                g2.drawString("Cystine(C): " + String.format("%.2f", countC * 100.0 / total) + "%", legendX + 30, legendY + legendStep + 16);

                g2.setColor(new Color(54, 162, 235));
                g2.fillRect(legendX, legendY + 2 * legendStep, 20, 20);
                g2.setColor(Color.WHITE);
                g2.drawString("Thymine(T): " + String.format("%.2f", countT * 100.0 / total) + "%", legendX + 30, legendY + 2 * legendStep + 16);

                g2.setColor(new Color(75, 192, 192));
                g2.fillRect(legendX, legendY + 3 * legendStep, 20, 20);
                g2.setColor(Color.WHITE);
                g2.drawString("Guanine(G): " + String.format("%.2f", countG * 100.0 / total) + "%", legendX + 30, legendY + 3 * legendStep + 16);
            }
        };
        piePanel.setPreferredSize(new Dimension(visualisePanel.getWidth(), 350));

        drawPanel.setBackground(new Color(36, 33, 36));
        piePanel.setBackground(new Color(36, 33, 36));

        backgroundPanel.add(drawPanel);
        backgroundPanel.add(piePanel);

        visualisePanel.setLayout(new BorderLayout());
        visualisePanel.add(new JScrollPane(backgroundPanel), BorderLayout.CENTER);

        visualisePanel.revalidate();
        visualisePanel.repaint();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        sequenceNameLabel = new javax.swing.JLabel();
        visualisePanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(900, 800));

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));

        sequenceNameLabel.setBackground(new java.awt.Color(51, 255, 153));
        sequenceNameLabel.setFont(new java.awt.Font("Lilita One", 0, 20)); // NOI18N
        sequenceNameLabel.setForeground(new java.awt.Color(0, 0, 0));
        sequenceNameLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sequenceNameLabel.setText("SEQUENCE NAME");

        visualisePanel.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout visualisePanelLayout = new javax.swing.GroupLayout(visualisePanel);
        visualisePanel.setLayout(visualisePanelLayout);
        visualisePanelLayout.setHorizontalGroup(
            visualisePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        visualisePanelLayout.setVerticalGroup(
            visualisePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 878, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sequenceNameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 1212, Short.MAX_VALUE)
            .addComponent(visualisePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(sequenceNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(visualisePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel sequenceNameLabel;
    private javax.swing.JPanel visualisePanel;
    // End of variables declaration//GEN-END:variables
}
