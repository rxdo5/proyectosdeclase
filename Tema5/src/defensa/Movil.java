package defensa;

public class Movil {

    //ATRIBUTOS

    private int phoneNumber; // Número de teléfono
    private long imei; // IMEI
    private String brand; // Marca
    private String os; // Sistema operativo
    private String company; // Compañía, operador
    private int holderId; // DNI del titular
    private char holderIdLetter; // Letra del DNI

    //CONSTRUCTORES

    public Movil(){
    }

    public Movil(int phoneNumber, String brand) {
        this.phoneNumber = phoneNumber;
        this.brand = brand;
    }

    public Movil(int phoneNumber, long imei, String brand, String os, String company, int holderId, char holderIdLetter){
        this.phoneNumber = phoneNumber;
        this.imei = imei;
        this.brand = brand;
        this.os = os;
        this.company = company;
        this.holderId = holderId;
        this.holderIdLetter = holderIdLetter;
    }

    //GETTERS

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public long getImei() {
        return imei;
    }

    public String getBrand() {
        return brand;
    }

    public String getOs() {
        return os;
    }

    public String getCompany() {
        return company;
    }

    public int getHolderId() {
        return holderId;
    }

    public char getHolderIdLetter() {
        return holderIdLetter;
    }

    //SETTERS

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setImei(long imei) {
        this.imei = imei;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setHolderId(int holderId) {
        this.holderId = holderId;
    }

    public void setHolderIdLetter(char holderIdLetter) {
        this.holderIdLetter = holderIdLetter;
    }

    public void setMovil(int phoneNumber, long imei, String brand, String os, String company, int holderId, char holderIdLetter){
        this.phoneNumber = phoneNumber;
        this.imei = imei;
        this.brand = brand;
        this.os = os;
        this.company = company;
        this.holderId = holderId;
        this.holderIdLetter = holderIdLetter;
    }

    //TOSTRING

    @Override
    public String toString() {
        return "Movil{" +
                "phoneNumber=" + phoneNumber +
                ", imei=" + imei +
                ", brand='" + brand + '\'' +
                ", os='" + os + '\'' +
                ", company='" + company + '\'' +
                ", holderId='" + holderId + '\'' +
                ", holderIdLetter='" + holderIdLetter + '\'' +
                '}';
    }

}
