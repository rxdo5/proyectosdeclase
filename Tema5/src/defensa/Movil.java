package defensa;

import java.util.Scanner;

// RICARDO ARROYO ÍÑIGUEZ
// IES ÁGORA
public class Movil {

    //ATRIBUTOS

    Scanner sc=new Scanner(System.in);

    private int phoneNumber; // Número de teléfono
    private long imei; // IMEI
    private String brand; // Marca
    private String os; // Sistema operativo
    private String company; // Compañía, operador
    private int holderId; // DNI del titular
    private char holderIdLetter; // Letra del DNI
    private int availableGb; // DEFENSA, GB de datos disponibles

    private static int counter; // DEFENSA

    //CONSTRUCTORES

    public Movil(){
        counter++; // DEFENSA
    }

    public Movil(int phoneNumber, String brand) {
        this.phoneNumber = phoneNumber;
        this.brand = brand;
        counter++; // DEFENSA
    }

    public Movil(int phoneNumber, long imei, String brand, String os, String company, int holderId, char holderIdLetter, int availableGb){
        this.phoneNumber = phoneNumber;
        this.imei = imei;
        this.brand = brand;
        this.os = os;
        this.company = company;
        this.holderId = holderId;
        this.holderIdLetter = holderIdLetter;
        counter++; // DEFENSA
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

    public static int getCounter() {
        return counter;
    } // DEFENSA

    public int getAvailableGb() {
        return availableGb;
    } // DEFENSA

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

    public void setAvailableGb(int availableGb) {
        this.availableGb=availableGb;
    } // DEFENSA

    // A PARTIR DE AQUÍ Y HASTA EL TO STRING DEFENSA

    public void renovarTarifa(Scanner sc){

        if (getAvailableGb()==0){

            System.out.println("Introduzca el nuevo operador:");
            company=sc.next();

            System.out.println("Introduzca los GB a contratar:");
            int availableGb=sc.nextInt();

            if (AplicacionTelefonos.verifyAvailableGb(availableGb)){
                System.out.println("GB contratados válidos!");
                setCompany(company);
                setAvailableGb(availableGb);
            } else System.out.println("GB contratados inválidos. Vuelva a intentalo.");

        }

    }

    public void consumirGiga(){

        if (getAvailableGb()>0){
            setAvailableGb(getAvailableGb()-1);
        } else if (getAvailableGb()==0){
            System.out.println("No puede consumir gigas. Ha acabado su bono de datos.");
        }

    }

    public void mostrar(){
        System.out.println("*----Datos del teléfono----*");
        System.out.println("*    Teléfono:\t"+getPhoneNumber());
        System.out.println("*    IMEI:\t\t"+getImei());
        System.out.println("*    Marca:\t\t"+getBrand());
        System.out.println("*    SO:\t\t"+getOs());
        System.out.println("*    Operador:\t"+getCompany());
        System.out.println("*    DNI/NIF:\t"+getHolderId());
        System.out.println("*    Letra DNI:\t"+getHolderIdLetter());
        System.out.println("*    GB disp.:\t"+getAvailableGb());
        System.out.println("*******************************");
    }

    //TO STRING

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
                ", availableGb='" + availableGb + '\'' +
                '}';
    }

}
