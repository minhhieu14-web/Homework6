package Code1_OOP_Book;

public abstract class Book implements IBook {

    private String id;
    private String title;
    private double basePrice;

    public Book(String id, String title, double basePrice) {
        this.id = id;
        this.title = title;
        this.basePrice = basePrice;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public void addBook(Book book) {

    }

    @Override
    public boolean dateBookById(String id) {
        return false;
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + this.getId()
                + " ,Title: " + this.getTitle()
                + " ,Base Price: " + this.getBasePrice());
    }

    @Override
    public abstract double calculatePrice();
}
