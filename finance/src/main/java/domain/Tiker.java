package domain;

public class Tiker {

    private int id;
    private String nameTiker;
    private String dealPlace;

    public Tiker() {}

    public Tiker(String nameTiker, String dealPlace) {
        this.nameTiker = nameTiker;
        this.dealPlace = dealPlace;
    }

    public Tiker(int id, String nameTiker, String dealPlace) {
        this.id = id;
        this.nameTiker = nameTiker;
        this.dealPlace = dealPlace;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNameTiker() { return nameTiker; }
    public void setNameTiker(String nameTiker) { this.nameTiker = nameTiker; }

    public String getDealPlace() { return dealPlace; }
    public void setDealPlace(String dealPlace) { this.dealPlace = dealPlace; }
}