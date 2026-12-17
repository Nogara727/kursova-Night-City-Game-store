
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import java.awt.*;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Pattern;

public class App extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JLabel gameCount;
    private JLabel dbStatus;
    private JLabel status;
    private JTextField searchField;

    public App() {

        // Nastroiki na prilojenieto
        setTitle("Night City GameStore");
        setIconImage(new ImageIcon("assets/icon.png").getImage());
        setSize(1150, 750);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Theme.BACKGROUND);

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 15, 25)
        );

        setContentPane(mainPanel);

        createMenu();

        // Zaglavie
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 8));
        header.setBackground(Theme.BACKGROUND);

        JLabel title = new JLabel(
                "NIGHT CITY // GAMESTORE",
                SwingConstants.CENTER
        );

        title.setForeground(Theme.YELLOW);
        title.setFont(Theme.font(Font.BOLD, 32));

        JLabel subtitle = new JLabel(
                "VIDEO GAME DATABASE SYSTEM",
                SwingConstants.CENTER
        );

        subtitle.setForeground(Theme.CYAN);
        subtitle.setFont(Theme.font(Font.PLAIN, 16));

        header.add(title);
        header.add(subtitle);

        mainPanel.add(header, BorderLayout.NORTH);

        // Osnovna chast na interfeisa
        JPanel dashboard = new JPanel(new BorderLayout(10, 12));
        dashboard.setBackground(Theme.BACKGROUND);

        // Broi igri i status na bazata
        JPanel stats = new JPanel(new GridLayout(1, 2, 15, 0));
        stats.setBackground(Theme.BACKGROUND);

        gameCount = new JLabel("0");
        dbStatus = new JLabel("CONNECTING...");

        stats.add(
                Theme.createStatCard(
                        "TOTAL GAMES", gameCount, Theme.CYAN
                )
        );

        stats.add(
                Theme.createStatCard(
                        "DATABASE STATUS", dbStatus, Theme.YELLOW
                )
        );

        // Tursachka
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(Theme.BACKGROUND);

        JLabel searchLabel = new JLabel("SEARCH //");
        searchLabel.setForeground(Theme.CYAN);
        searchLabel.setFont(Theme.font(Font.BOLD, 14));

        searchField = new JTextField();
        Theme.styleField(searchField);

        searchPanel.add(searchLabel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout(0, 15));
        topPanel.setBackground(Theme.BACKGROUND);

        topPanel.add(stats, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        dashboard.add(topPanel, BorderLayout.NORTH);

        // Tablica s igrite
        createTable();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Theme.PANEL);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(Theme.CYAN)
        );

        dashboard.add(scrollPane, BorderLayout.CENTER);

        // Butoni
        JPanel buttons = new JPanel(new GridLayout(1, 4, 12, 0));
        buttons.setBackground(Theme.BACKGROUND);

        JButton addButton =
                Theme.createButton("ADD GAME", Theme.YELLOW);

        JButton showButton =
                Theme.createButton("SHOW GAMES", Theme.CYAN);

        JButton deleteButton =
                Theme.createButton("DELETE GAME", Theme.RED);

        JButton editButton =
                Theme.createButton("EDIT GAME", Theme.PURPLE);

        addButton.addActionListener(e -> addGame());
        showButton.addActionListener(e -> loadGames());
        deleteButton.addActionListener(e -> deleteGame());
        editButton.addActionListener(e -> editGame());

        buttons.add(addButton);
        buttons.add(showButton);
        buttons.add(deleteButton);
        buttons.add(editButton);

        dashboard.add(buttons, BorderLayout.SOUTH);

        mainPanel.add(dashboard, BorderLayout.CENTER);

        // Status na prilojenieto
        status = new JLabel("SYSTEM READY");
        status.setForeground(Theme.CYAN);
        status.setFont(Theme.font(Font.PLAIN, 13));

        mainPanel.add(status, BorderLayout.SOUTH);

        loadGames();
    }

    // Suzdavane na tablicata
    private void createTable() {

        String[] columns = {
                "ID", "TITLE", "GENRE",
                "PLATFORM", "PRICE", "QUANTITY"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int column) {

                if (column == 0 || column == 5) {
                    return Integer.class;
                }

                if (column == 4) {
                    return BigDecimal.class;
                }

                return String.class;
            }
        };

        table = new JTable(model);

        table.setBackground(Theme.PANEL);
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(45, 46, 60));
        table.setSelectionBackground(Theme.CYAN);
        table.setSelectionForeground(Theme.BACKGROUND);
        table.setRowHeight(29);
        table.setFont(Theme.font(Font.PLAIN, 13));

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JTableHeader tableHeader = table.getTableHeader();

        tableHeader.setBackground(Theme.BACKGROUND);
        tableHeader.setForeground(Theme.YELLOW);
        tableHeader.setFont(Theme.font(Font.BOLD, 14));
        tableHeader.setPreferredSize(new Dimension(0, 35));

        table.getColumnModel().getColumn(0).setPreferredWidth(45);
        table.getColumnModel().getColumn(1).setPreferredWidth(330);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(90);
        table.getColumnModel().getColumn(5).setPreferredWidth(90);

        // Tursene i sortirane
        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

            private void filter() {

                String text = searchField.getText();

                sorter.setRowFilter(
                        RowFilter.regexFilter(
                                "(?i)" + Pattern.quote(text), 1
                        )
                );
            }

            public void insertUpdate(DocumentEvent e) {
                filter();
            }

            public void removeUpdate(DocumentEvent e) {
                filter();
            }

            public void changedUpdate(DocumentEvent e) {
                filter();
            }
        });
    }

    // Glavno menu
    private void createMenu() {

        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(Theme.PANEL);

        menuBar.setBorder(
                BorderFactory.createMatteBorder(
                        0, 0, 1, 0, Theme.CYAN
                )
        );

        JMenu fileMenu = new JMenu("File");
        JMenu gamesMenu = new JMenu("Games");
    

        fileMenu.setForeground(Theme.CYAN);
        gamesMenu.setForeground(Theme.CYAN);
       
        JMenuItem exit = new JMenuItem("Exit");
        JMenuItem add = new JMenuItem("Add Game");
        JMenuItem show = new JMenuItem("Show Games");
        JMenuItem delete = new JMenuItem("Delete Game");
        JMenuItem edit = new JMenuItem("Edit Game");
        JMenuItem about = new JMenuItem("About");
        about.setForeground(Theme.CYAN);
        about.setBackground(menuBar.getBackground());
        about.setOpaque(false);
        about.setBorderPainted(false);
        about.setMaximumSize(about.getPreferredSize());
        about.setForeground(Theme.CYAN);
        about.setMaximumSize(about.getPreferredSize());

        exit.addActionListener(e -> dispose());
        add.addActionListener(e -> addGame());
        show.addActionListener(e -> loadGames());
        delete.addActionListener(e -> deleteGame());
        edit.addActionListener(e -> editGame());

about.addActionListener(e ->
        JOptionPane.showMessageDialog(
                this,
                "Night City GameStore\n"
                + "Video Game Database System\n"
                + "Java Swing + MS SQL Server\n\n"
                + "Курсова работа\n"
                + "Автор: Калоян Начев\n"
                + "Факултетен номер: 24180252",
                "About",
                JOptionPane.INFORMATION_MESSAGE
        )
);

        fileMenu.add(exit);

        gamesMenu.add(add);
        gamesMenu.add(show);
        gamesMenu.add(delete);
        gamesMenu.add(edit);

        

        menuBar.add(fileMenu);
        menuBar.add(gamesMenu);
        menuBar.add(about);
        setJMenuBar(menuBar);
    }

    // Zarejdane na igrite v tablicata
    private void loadGames() {

        try {

            List<Game> games = GameQueries.getGames();

            model.setRowCount(0);

            for (Game game : games) {

                model.addRow(new Object[]{
                        game.getId(),
                        game.getTitle(),
                        game.getGenre(),
                        game.getPlatform(),
                        game.getPrice(),
                        game.getQuantity()
                });
            }

            gameCount.setText(String.valueOf(games.size()));

            dbStatus.setText("ONLINE");
            dbStatus.setForeground(Theme.GREEN);

            status.setText(
                    "SYSTEM ONLINE // "
                    + games.size()
                    + " GAMES LOADED"
            );

        } catch (SQLException e) {

            dbStatus.setText("OFFLINE");
            dbStatus.setForeground(Theme.RED);
            status.setText("DATABASE CONNECTION ERROR");

            Theme.showError(this, e.getMessage());
        }
    }

    // Vzimane na izbranata igra
    private Game getSelectedGame() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            return null;
        }

        int row = table.convertRowIndexToModel(selectedRow);

        return new Game(
                (Integer) model.getValueAt(row, 0),
                (String) model.getValueAt(row, 1),
                (String) model.getValueAt(row, 2),
                (String) model.getValueAt(row, 3),
                (BigDecimal) model.getValueAt(row, 4),
                (Integer) model.getValueAt(row, 5)
        );
    }

    // Dobavqne na igra
    private void addGame() {

        if (GameForm.showForm(this, null)) {
            loadGames();
        }
    }

    // Redaktirane na igra
    private void editGame() {

        Game game = getSelectedGame();

        if (game == null) {

            Theme.showError(this, "Select a game to edit.");
            return;
        }

        if (GameForm.showForm(this, game)) {
            loadGames();
        }
    }

    // Iztrivane na igra
    private void deleteGame() {

        Game game = getSelectedGame();

        if (game == null) {

            Theme.showError(this, "Select a game to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete " + game.getTitle() + " from the database?",
                "CONFIRM DELETE",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            if (GameQueries.deleteGame(game.getId())) {

                JOptionPane.showMessageDialog(
                        this,
                        "Game deleted successfully!"
                );

            } else {

                Theme.showError(this, "Game no longer exists.");
            }

            loadGames();

        } catch (SQLException e) {

            Theme.showError(this, e.getMessage());
        }
    }

    // Startirane na prilojenieto
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            App app = new App();
            app.setVisible(true);
        });
    }
}
