

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.util.Arrays;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class TableroPanel extends JPanel {

    private int[] reinas;
    private int filaInicial;
    private int columnaInicial;
    private Image imgReina;

    public TableroPanel() {
        reinas = new int[8];
        Arrays.fill(reinas, -1);
        filaInicial = -1;
        columnaInicial = -1;
        setPreferredSize(new Dimension(560, 560));
        
        try {
            java.net.URL imgUrl = getClass().getResource("/reina.png");
            if (imgUrl != null) {
                imgReina = ImageIO.read(imgUrl);
            } else {
                File f = new File("src/reina.png");
                if (!f.exists()) f = new File("TrabajoReinas-main/src/reina.png");
                if (f.exists()) imgReina = ImageIO.read(f);
                else imgReina = null;
            }
        } catch (Exception e) {
            imgReina = null;
        }
    }

    public void actualizarTablero(int[] nuevasReinas, int filaInicial, int columnaInicial) {
        this.reinas = nuevasReinas.clone();
        this.filaInicial = filaInicial;
        this.columnaInicial = columnaInicial;
        repaint();
    }

    public void limpiar() {
        Arrays.fill(reinas, -1);
        filaInicial = -1;
        columnaInicial = -1;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int tamCasilla = Math.min(getWidth(), getHeight()) / 8;
        int anchoTablero = tamCasilla * 8;
        int altoTablero = tamCasilla * 8;
        int xInicial = (getWidth() - anchoTablero) / 2;
        int yInicial = (getHeight() - altoTablero) / 2;

        for (int fila = 0; fila < 8; fila++) {
            for (int columna = 0; columna < 8; columna++) {
                if ((fila + columna) % 2 == 0) {
                    g.setColor(new Color(240, 217, 181));
                } else {
                    g.setColor(new Color(181, 136, 99));
                }

                int x = xInicial + columna * tamCasilla;
                int y = yInicial + fila * tamCasilla;

                g.fillRect(x, y, tamCasilla, tamCasilla);

                g.setColor(Color.BLACK);
                g.drawRect(x, y, tamCasilla, tamCasilla);

                if (reinas[fila] == columna) {
                    if (imgReina != null) {
                        g.drawImage(imgReina, x + 5, y + 5, tamCasilla - 10, tamCasilla - 10, null);
                        
                        if (fila == filaInicial && columna == columnaInicial) {
                            g.setColor(Color.RED);
                            g.drawRect(x + 2, y + 2, tamCasilla - 4, tamCasilla - 4);
                            g.drawRect(x + 3, y + 3, tamCasilla - 6, tamCasilla - 6);
                        }
                    } else {
                        if (fila == filaInicial && columna == columnaInicial) {
                            g.setColor(Color.RED);
                        } else {
                            g.setColor(Color.BLACK);
                        }

                        g.setFont(new Font("Arial", Font.BOLD, tamCasilla / 2));
                        String texto = "Q";
                        FontMetrics fm = g.getFontMetrics();

                        int textoX = x + (tamCasilla - fm.stringWidth(texto)) / 2;
                        int textoY = y + ((tamCasilla - fm.getHeight()) / 2) + fm.getAscent();

                        g.drawString(texto, textoX, textoY);
                    }
                }
            }
        }
    }
}