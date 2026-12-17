
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GameQueries {

    // Izvejdane na igrite - SELECT
    public static List<Game> getGames() throws SQLException {

        List<Game> games = new ArrayList<>();

        String sql = "SELECT id, title, genre, platform, "
                + "price, quantity FROM dbo.games ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Game game = new Game(
                        result.getInt("id"),
                        result.getString("title"),
                        result.getString("genre"),
                        result.getString("platform"),
                        result.getBigDecimal("price"),
                        result.getInt("quantity")
                );

                games.add(game);
            }
        }

        return games;
    }

    // Dobavqne na igra - INSERT
    public static boolean addGame(Game game) throws SQLException {

        String sql = "INSERT INTO dbo.games "
                + "(title, genre, platform, price, quantity) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, game.getTitle());
            statement.setString(2, game.getGenre());
            statement.setString(3, game.getPlatform());
            statement.setBigDecimal(4, game.getPrice());
            statement.setInt(5, game.getQuantity());

            return statement.executeUpdate() > 0;
        }
    }

    // Redaktirane na igra - UPDATE
    public static boolean updateGame(Game game) throws SQLException {

        String sql = "UPDATE dbo.games SET title=?, genre=?, "
                + "platform=?, price=?, quantity=? WHERE id=?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, game.getTitle());
            statement.setString(2, game.getGenre());
            statement.setString(3, game.getPlatform());
            statement.setBigDecimal(4, game.getPrice());
            statement.setInt(5, game.getQuantity());
            statement.setInt(6, game.getId());

            return statement.executeUpdate() > 0;
        }
    }

    // Iztrivane na igra - DELETE
    public static boolean deleteGame(int id) throws SQLException {

        String sql = "DELETE FROM dbo.games WHERE id=?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        }
    }
}
