import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * Pantalla de bienvenida mejorada con arte personalizado.
 * Proyecto: PokeProgramación — POO 1º DAM
 */
public class Bienvenida {

//    public static void main(String[] args)
//    {
//        Bienvenida.mostrar();
//    }

    // ── Paleta de colores ──────────────────────────────────────────────────────
    private static final Color ROJO_POKE   = new Color(220, 30,  30);
    private static final Color ROJO_OSCURO = new Color(150, 10,  10);
    private static final Color BLANCO      = new Color(245, 245, 245);
    private static final Color GRIS_MEDIO  = new Color(180, 180, 180);
    private static final Color NEGRO       = new Color(20,  20,  20);
    private static final Color AMARILLO    = new Color(255, 215,  0);

    // ── Dimensiones del panel ──────────────────────────────────────────────────
    private static final int ANCHO = 540;
    private static final int ALTO  = 340;

    // ══════════════════════════════════════════════════════════════════════════
    //  Método público
    // ══════════════════════════════════════════════════════════════════════════
    public static void mostrar() {
        JPanel panel = construirPanel();

        JOptionPane.showMessageDialog(
                null,
                panel,
                "PokéProgramación · 1º DAM",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  Construcción del panel principal
    // ══════════════════════════════════════════════════════════════════════════
    private static JPanel construirPanel()
    {

        JPanel panel = new JPanel(null)
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                dibujarFondo(g2, getWidth(), getHeight());
                dibujarPokeball(g2, getWidth(), getHeight());
                dibujarBannerSuperior(g2, getWidth());
                dibujarTitulo(g2, getWidth());
                dibujarPuntosDecoracion(g2, getWidth(), getHeight());
            }
        };

        panel.setPreferredSize(new Dimension(ANCHO, ALTO));

        // ── Subtítulo HTML centrado ────────────────────────────────────────────
        JLabel sub = new JLabel(
                "<html><div style='text-align:center;'>" +
                        "<span style='font-size:11px; color:#f5f5f5; " +
                        "font-family:monospace; letter-spacing:4px;'>" +
                        "PROGRAMACIÓN  ORIENTADA  A  OBJETOS</span>" +
                        "</div></html>",
                SwingConstants.CENTER
        );
        sub.setBounds(0, 218, ANCHO, 24);
        sub.setOpaque(false);
        panel.add(sub);

        // ── Línea separadora dorada ────────────────────────────────────────────
        JLabel linea = new JLabel(
                "<html><div style='text-align:center; color:#f5c518; " +
                        "font-size:10px; letter-spacing:6px;'>" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━</div></html>",
                SwingConstants.CENTER
        );
        linea.setBounds(0, 246, ANCHO, 20);
        linea.setOpaque(false);
        panel.add(linea);

        // ── Mensaje de inicio ──────────────────────────────────────────────────
        JLabel inicio = new JLabel(
                "<html><div style='text-align:center; color:#f5f5f5; " +
                        "font-size:13px; font-family:serif;'>" +
                        "¡Prepárate para convertirte en Maestro Pokémon!</div></html>",
                SwingConstants.CENTER
        );
        inicio.setBounds(0, 272, ANCHO, 28);
        inicio.setOpaque(false);
        panel.add(inicio);

        // ── Crédito inferior ───────────────────────────────────────────────────
        JLabel credito = new JLabel(
                "<html><div style='text-align:center; color:#aaaaaa; font-size:9px;'>" +
                        "Pulsa OK para comenzar la aventura</div></html>",
                SwingConstants.CENTER
        );
        credito.setBounds(0, 308, ANCHO, 20);
        credito.setOpaque(false);
        panel.add(credito);

        return panel;
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  Capas de dibujo
    // ══════════════════════════════════════════════════════════════════════════

    /** Fondo degradado de rojo oscuro a negro. */
    private static void dibujarFondo(Graphics2D g2, int w, int h) {
        GradientPaint gp = new GradientPaint(0, 0, ROJO_OSCURO, 0, h, NEGRO);
        g2.setPaint(gp);
        g2.fillRect(0, 0, w, h);
    }

    /**
     * Pokéball decorativa gigante semitransparente en la esquina derecha,
     * dibujada únicamente con Java2D (sin imágenes externas).
     */
    private static void dibujarPokeball(Graphics2D g2, int w, int h)
    {
        int cx = w + 30;
        int cy = h / 2 - 10;
        int r  = 170;

        Composite original = g2.getComposite();

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.10f));
        g2.setColor(ROJO_POKE);
        g2.fillArc(cx - r, cy - r, r * 2, r * 2, 0, 180);
        g2.setColor(BLANCO);
        g2.fillArc(cx - r, cy - r, r * 2, r * 2, 180, 180);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.20f));
        g2.setColor(NEGRO);
        g2.setStroke(new BasicStroke(14f));
        g2.drawLine(cx - r, cy, cx + r, cy);

        int br = 28;
        g2.setColor(NEGRO);
        g2.fillOval(cx - br, cy - br, br * 2, br * 2);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.15f));
        g2.setColor(GRIS_MEDIO);
        int ir = 18;
        g2.fillOval(cx - ir, cy - ir, ir * 2, ir * 2);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.18f));
        g2.setColor(NEGRO);
        g2.setStroke(new BasicStroke(10f));
        g2.drawOval(cx - r, cy - r, r * 2, r * 2);

        g2.setComposite(original);
    }

    /** Banner rojo superior con borde dorado inferior y escamas decorativas. */
    private static void dibujarBannerSuperior(Graphics2D g2, int w) {
        GradientPaint gp = new GradientPaint(0, 0, ROJO_POKE, 0, 80, ROJO_OSCURO);
        g2.setPaint(gp);
        g2.fillRect(0, 0, w, 80);

        // Línea dorada inferior
        g2.setColor(AMARILLO);
        g2.setStroke(new BasicStroke(3f));
        g2.drawLine(0, 80, w, 80);

        // Escamas decorativas semitransparentes
        g2.setColor(new Color(255, 255, 255, 18));
        g2.setStroke(new BasicStroke(1f));
        for (int x = -20; x < w + 20; x += 30) {
            g2.drawArc(x, 50, 30, 30, 0, 180);
        }

        // Pokéballs pequeñas en los extremos del banner
        dibujarPokeballMini(g2, 38,     40, 22);
        dibujarPokeballMini(g2, w - 38, 40, 22);
    }

    /** Pokéball pequeña centrada en (cx, cy) con radio r. */
    private static void dibujarPokeballMini(Graphics2D g2, int cx, int cy, int r) {
        Composite orig = g2.getComposite();
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.85f));

        g2.setColor(new Color(255, 80, 80));
        g2.fillArc(cx - r, cy - r, r * 2, r * 2, 0, 180);
        g2.setColor(BLANCO);
        g2.fillArc(cx - r, cy - r, r * 2, r * 2, 180, 180);

        g2.setColor(NEGRO);
        g2.setStroke(new BasicStroke(3f));
        g2.drawLine(cx - r, cy, cx + r, cy);

        g2.setColor(NEGRO);
        g2.fillOval(cx - 6, cy - 6, 12, 12);
        g2.setColor(GRIS_MEDIO);
        g2.fillOval(cx - 4, cy - 4, 8, 8);

        g2.setColor(NEGRO);
        g2.setStroke(new BasicStroke(2.5f));
        g2.drawOval(cx - r, cy - r, r * 2, r * 2);

        g2.setComposite(orig);
    }

    /** Título principal "POKÉ" (dorado) + "PROGRAMACIÓN" (blanco) con sombra. */
    private static void dibujarTitulo(Graphics2D g2, int w)
    {
        Font fontGrande  = new Font("Arial Black", Font.BOLD, 40);
        g2.setFont(fontGrande);

        String poke  = "POKÉ";
        String prog  = "PROGRAMACIÓN";

        FontMetrics fm   = g2.getFontMetrics(fontGrande);
        int anchoPoke    = fm.stringWidth(poke);
        int anchoProg    = fm.stringWidth(prog);
        int anchoTotal   = anchoPoke + anchoProg;
        int x0           = (w - anchoTotal) / 2;
        int y            = 148;

        // Sombra
        g2.setColor(new Color(0, 0, 0, 120));
        g2.drawString(poke, x0 + 2,           y + 2);
        g2.drawString(prog, x0 + anchoPoke + 2, y + 2);

        // Texto "POKÉ" dorado
        g2.setColor(AMARILLO);
        g2.drawString(poke, x0, y);

        // Texto "PROGRAMACIÓN" blanco
        g2.setColor(BLANCO);
        g2.drawString(prog, x0 + anchoPoke, y);
    }

    /** Puntos decorativos dorados en la parte inferior, estilo retro. */
    private static void dibujarPuntosDecoracion(Graphics2D g2, int w, int h)
    {
        g2.setColor(new Color(255, 215, 0, 80));
        int[] xs = {16, 30, 44, w - 44, w - 30, w - 16};
        for (int x : xs) {
            g2.fillOval(x - 4, h - 22, 8, 8);
        }
    }
}