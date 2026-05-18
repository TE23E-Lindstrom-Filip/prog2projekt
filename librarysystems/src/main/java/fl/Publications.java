package fl;
public class Publications {
    //Attribut i klassen som barnklasserna kommer ärva (det som är gemnsammt för alla klasser)
    protected String id;
    protected String title;
    protected boolean isAvailable;

    // Konstruktor för publikationer
    public Publications( String id,String title, boolean isAvailable){
        this.id = id;
        this.title = title;
        this.isAvailable = isAvailable;
    }

    public String getId(){
        return id;
    }

    public String getTitle (){
        return title;
    }

    public boolean getIsavailable(){
        return isAvailable;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setIsavailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString(){
        return "ID: " + id + ", Titel: " + title +
        "Tillgänglig: " + (isAvailable ? "ja" : "Nej");
   }
}