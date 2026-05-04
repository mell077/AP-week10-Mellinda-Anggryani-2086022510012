package comexample.demo;

public class BookBook {
    private String name;
    private String author;
    private String description;

    public BookBook(String name, String author, String description) {
        this.name = name;
        this.author = author;
        this.description = description;
    }

    public String getName() {
        return name;
    }
    
    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return description; 
    }

    public String formattedTitle() {
        return this.name + " By " + this.author;
    }
}