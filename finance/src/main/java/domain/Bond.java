package domain;

public class Bond {

    private int id;
    private int finAssetId;
    private String dataRepayment;
    private int couponsAmount;
    private double couponsRate;

    public Bond() {}

    public Bond(int finAssetId, String dataRepayment, int couponsAmount, double couponsRate) {
        this.finAssetId = finAssetId;
        this.dataRepayment = dataRepayment;
        this.couponsAmount = couponsAmount;
        this.couponsRate = couponsRate;
    }

    public Bond(int id, int finAssetId, String dataRepayment, int couponsAmount, double couponsRate) {
        this.id = id;
        this.finAssetId = finAssetId;
        this.dataRepayment = dataRepayment;
        this.couponsAmount = couponsAmount;
        this.couponsRate = couponsRate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getFinAssetId() { return finAssetId; }
    public void setFinAssetId(int finAssetId) { this.finAssetId = finAssetId; }

    public String getDataRepayment() { return dataRepayment; }
    public void setDataRepayment(String dataRepayment) { this.dataRepayment = dataRepayment; }

    public int getCouponsAmount() { return couponsAmount; }
    public void setCouponsAmount(int couponsAmount) { this.couponsAmount = couponsAmount; }

    public double getCouponsRate() { return couponsRate; }
    public void setCouponsRate(double couponsRate) { this.couponsRate = couponsRate; }
}