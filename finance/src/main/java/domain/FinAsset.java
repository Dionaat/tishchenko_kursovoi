package domain;

public class FinAsset {

    private int id;
    private int tikerId;
    private String registration;
    private String dataRegistration;
    private String emitent;
    private String formIssue;
    private double principal;
    private int amount;

    public FinAsset() {}

    public FinAsset(int tikerId, String registration, String dataRegistration,
                    String emitent, String formIssue, double principal, int amount) {
        this.tikerId = tikerId;
        this.registration = registration;
        this.dataRegistration = dataRegistration;
        this.emitent = emitent;
        this.formIssue = formIssue;
        this.principal = principal;
        this.amount = amount;
    }

    public FinAsset(int id, int tikerId, String registration, String dataRegistration,
                    String emitent, String formIssue, double principal, int amount) {
        this.id = id;
        this.tikerId = tikerId;
        this.registration = registration;
        this.dataRegistration = dataRegistration;
        this.emitent = emitent;
        this.formIssue = formIssue;
        this.principal = principal;
        this.amount = amount;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTikerId() { return tikerId; }
    public void setTikerId(int tikerId) { this.tikerId = tikerId; }

    public String getRegistration() { return registration; }
    public void setRegistration(String registration) { this.registration = registration; }

    public String getDataRegistration() { return dataRegistration; }
    public void setDataRegistration(String dataRegistration) { this.dataRegistration = dataRegistration; }

    public String getEmitent() { return emitent; }
    public void setEmitent(String emitent) { this.emitent = emitent; }

    public String getFormIssue() { return formIssue; }
    public void setFormIssue(String formIssue) { this.formIssue = formIssue; }

    public double getPrincipal() { return principal; }
    public void setPrincipal(double principal) { this.principal = principal; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }
}