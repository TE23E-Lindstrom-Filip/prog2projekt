package fl;
public class Publications {
    //Attribut i klassen som barnklasserna kommer ärva (det som är gemnsammt för alla klasser)
    protected String id;
    protected String title;
    protected boolean isavailable;

    // Konstruktor för publikationer
    public Publications( String id,String title, boolean isavailable){
        this.id = id;
        this.title = title;
        this.isavailable = isavailable;
    }

    @Override
    public String toString(){
        return "ID: " + id + ", Titel: " + title +
        "Tillgänglig: " + (isavailable ? "ja" : "Nej");
   }
}