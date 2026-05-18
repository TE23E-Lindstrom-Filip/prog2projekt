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

    public int getIssuenumber() {
        return issueNumber;
    }

    public String getCategory() {
        return category;
    }

    public int getPublishedyear () {
        return publishedyear;
    }

    public void setIssuenumber(int issuenumber) {
        this.issueNumber = issuenumber;
    }

    public void setCategory(String category) {
        this.category = category;   
    }

    public void setPublishedyear(int publishedyear) {
        this.publishedyear = publishedyear;
    }

    @Override 
    public String toString() {
        return "Tidning - " + super.toString() +  ", Utgåvenummer: " + issueNumber + 
        ", katergori: " + category + ", Utgivningsår:" + publishedyear;
    }
}