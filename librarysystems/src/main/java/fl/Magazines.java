package fl;

public class Magazines extends Publications {

    private int issueNumber;
    private String category;
    private int publishedyear;

    public Magazines( String id,String title, boolean isAvailable,
         int issueNumber, String category, int publishedyear){

            super(id, title, isAvailable);
            this.issueNumber = issueNumber;
            this.category = category;
            this.publishedyear = publishedyear;
    }

}
