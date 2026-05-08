package fl;

public class Books extends Publications{
    // Individuella attribut för böcker 
    private String author;
    private String genre;
    private int pages;
    
    // konstruktor för böcker
    public Books(String id, String title, boolean 
        isavailable, String author, String genre, int pages){

            super(id, title, isavailable); // super anropar barnklassens konstruktor
            this.author = author;
            this.genre = genre;
            this.pages = pages;
        }

    @Override
    public String toString(){
        return "Bok - " + super.toString() + "författare: + author: " + ", Genre: " + genre + ", Sidor: " + pages; 
    }
}