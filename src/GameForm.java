
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;

public class GameForm {

    // Forma za dobavqne i redaktirane
    public static boolean showForm(Component parent, Game game) {

        boolean editing = game != null;

        JTextField titleField = new JTextField();
        JTextField genreField = new JTextField();
        JTextField platformField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();

        // Populvane na dannite pri redaktirane
        if (editing) {

            titleField.setText(game.getTitle());
            genreField.setText(game.getGenre());
            platformField.setText(game.getPlatform());
            priceField.setText(game.getPrice().toPlainString());
            quantityField.setText(String.valueOf(game.getQuantity()));
        }

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBackground(Theme.PANEL);

        form.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        addField(form, "TITLE", titleField);
        addField(form, "GENRE", genreField);
        addField(form, "PLATFORM", platformField);
        addField(form, "PRICE", priceField);
        addField(form, "QUANTITY", quantityField);

        while (true) {

            int option = JOptionPane.showConfirmDialog(
                    parent,
                    form,
                    editing ? "EDIT GAME" : "ADD GAME",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (option != JOptionPane.OK_OPTION) {
                return false;
            }

            try {

                String title = titleField.getText().trim();
                String genre = genreField.getText().trim();
                String platform = platformField.getText().trim();

                // Proverka na vuvedenite danni
                if (title.isEmpty() || genre.isEmpty()
                        || platform.isEmpty()) {

                    throw new IllegalArgumentException(
                            "All fields are required."
                    );
                }

                if (title.length() > 100 || genre.length() > 50
                        || platform.length() > 50) {

                    throw new IllegalArgumentException(
                            "Text exceeds the allowed length."
                    );
                }

                BigDecimal price = new BigDecimal(
                        priceField.getText().trim().replace(',', '.')
                );

                int quantity = Integer.parseInt(
                        quantityField.getText().trim()
                );

                if (price.signum() < 0 || quantity < 0) {

                    throw new IllegalArgumentException(
                            "Price and quantity cannot be negative."
                    );
                }

                price = price.setScale(2, RoundingMode.UNNECESSARY);

                if (price.precision() > 10) {

                    throw new IllegalArgumentException(
                            "Price is too large."
                    );
                }

                int id = editing ? game.getId() : 0;

                Game newGame = new Game(
                        id, title, genre, platform, price, quantity
                );

                // Zapisvane na dannite v bazata
                boolean success;

                if (editing) {
                    success = GameQueries.updateGame(newGame);
                } else {
                    success = GameQueries.addGame(newGame);
                }

                if (success) {

                    JOptionPane.showMessageDialog(
                            parent,
                            editing
                                    ? "Game updated successfully!"
                                    : "Game added successfully!"
                    );

                } else {

                    Theme.showError(parent, "Game no longer exists.");
                }

                return true;

            } catch (NumberFormatException e) {

                Theme.showError(
                        parent, "Enter a valid price and quantity."
                );

            } catch (ArithmeticException e) {

                Theme.showError(
                        parent, "Price must have up to two decimal places."
                );

            } catch (IllegalArgumentException e) {

                Theme.showError(parent, e.getMessage());

            } catch (SQLException e) {

                Theme.showError(parent, e.getMessage());
            }
        }
    }

    // Suzdavane na poletata
    private static void addField(
            JPanel form, String name, JTextField field) {

        JLabel label = new JLabel(name);
        label.setForeground(Theme.CYAN);
        label.setFont(Theme.font(Font.BOLD, 14));

        Theme.styleField(field);

        form.add(label);
        form.add(field);
    }
}
