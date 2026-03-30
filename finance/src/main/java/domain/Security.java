package domain;

public class Security {

    private int id;
    private int finAssetId;
    private String dateAccommodation;
    private String dateReport;

    public Security() {}

    public Security(int finAssetId, String dateAccommodation, String dateReport) {
        this.finAssetId = finAssetId;
        this.dateAccommodation = dateAccommodation;
        this.dateReport = dateReport;
    }

    public Security(int id, int finAssetId, String dateAccommodation, String dateReport) {
        this.id = id;
        this.finAssetId = finAssetId;
        this.dateAccommodation = dateAccommodation;
        this.dateReport = dateReport;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getFinAssetId() { return finAssetId; }
    public void setFinAssetId(int finAssetId) { this.finAssetId = finAssetId; }

    public String getDateAccommodation() { return dateAccommodation; }
    public void setDateAccommodation(String dateAccommodation) { this.dateAccommodation = dateAccommodation; }

    public String getDateReport() { return dateReport; }
    public void setDateReport(String dateReport) { this.dateReport = dateReport; }
}