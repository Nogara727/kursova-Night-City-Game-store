
import javax.swing.*;
import java.awt.*;

public class Theme {

    // Cvetove na prilojenieto
    public static final Color BACKGROUND = new Color(11, 12, 20);
    public static final Color PANEL = new Color(23, 24, 36);
    public static final Color YELLOW = new Color(252, 238, 9);
    public static final Color CYAN = new Color(0, 229, 255);
    public static final Color RED = new Color(255, 65, 108);
    public static final Color PURPLE = new Color(181, 138, 255);
    public static final Color GREEN = new Color(89, 232, 161);

    // Shriftove
    public static Font font(int style, int size) {
        return new Font("Consolas", style, size);
    }

    // Dizain na butonite
    public static JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(PANEL);
        button.setForeground(color);
        button.setFont(font(Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(color),
                        BorderFactory.createEmptyBorder(13, 8, 13, 8)
                )
        );

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Dizain na poletata za vuvejdane
    public static void styleField(JTextField field) {

        field.setBackground(PANEL);
        field.setForeground(Color.WHITE);
        field.setCaretColor(CYAN);
        field.setColumns(22);
        field.setFont(font(Font.PLAIN, 14));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(CYAN),
                        BorderFactory.createEmptyBorder(8, 10, 8, 10)
                )
        );
    }

    // Paneli za broq igri i statusa
    public static JPanel createStatCard(
            String title, JLabel value, Color color) {

        JPanel card = new JPanel(new GridLayout(2, 1, 0, 8));
        card.setBackground(PANEL);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(color),
                        BorderFactory.createEmptyBorder(12, 15, 12, 15)
                )
        );

        JLabel label = new JLabel(title);
        label.setForeground(Color.LIGHT_GRAY);
        label.setFont(font(Font.PLAIN, 14));

        value.setForeground(color);
        value.setFont(font(Font.BOLD, 26));

        card.add(label);
        card.add(value);

        return card;
    }

    // Suobshteniq za greshki
    public static void showError(Component parent, String message) {

        JOptionPane.showMessageDialog(
                parent,
                message,
                "SYSTEM ERROR",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
