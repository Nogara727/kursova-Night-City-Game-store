
import java.math.BigDecimal;

public class Game {

    // Dannite za edna igra
    private int id;
    private String title;
    private String genre;
    private String platform;
    private BigDecimal price;
    private int quantity;

    // Konstruktor
    public Game(int id, String title, String genre,
                String platform, BigDecimal price, int quantity) {

        this.id = id;
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.price = price;
        this.quantity = quantity;
    }

    // Metodi za dostup do dannite
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getPlatform() {
        return platform;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}
