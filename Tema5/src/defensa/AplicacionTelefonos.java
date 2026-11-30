package defensa;

import java.util.Scanner;

public class AplicacionTelefonos {

    public static boolean verifyPhoneNumber(int phoneNumber){

        int contador=0;
        int firstNumber=phoneNumber;

        while (firstNumber>=10){
            firstNumber=firstNumber/10;
        }

        int aux=phoneNumber;

        while(aux>0){
            contador++;
            aux=aux/10;
        }

        return contador==9 && firstNumber>=6;

    }

    public static boolean verifyImei(long imei){

        int contador=0;
        long aux=imei;

        if (imei <= 0){
            return false;
        }

        while (aux>0){
            contador++;
            aux=aux/10;
        }

        return contador == 15;

    }

    public static boolean verifyHolderId(int holderId){

        int contador = 0;
        int aux = holderId;

        while (aux > 0){ // SIN USAR STRING NO SE PUEDE EXCEPCIONAR A LOS QUE EMPIEZAN POR 0, EL DNI DEBE EMPEZAR POR 1 O MÁS
            contador++;
            aux = aux/10;
        }

        return contador == 8;

    }

    public static boolean verifyHolderIdLetter(char holderIdLetter){

        return holderIdLetter>='A'&&holderIdLetter<='Z';

    }

    public static void main(String[] args) {

        int option;
        Scanner sc=new Scanner(System.in);

        Movil miMovil=null;

        do {

            System.out.println("*----Menú de Aplicación Teléfonos----*");
            System.out.println("*    1. Crear móvil");
            System.out.println("*    2. Mostrar información del móvil");
            System.out.println("*    3. ???");
            System.out.println("*    4. Salir");

            option=sc.nextInt();

            switch (option) {
                case 1:

                    int phoneNumber;

                    do {
                        System.out.println("Introduzca el número de teléfono:");
                        phoneNumber = sc.nextInt();

                        if (verifyPhoneNumber(phoneNumber)){
                            System.out.println("Número válido!");
                        } else System.out.println("Número inválido, vuelva a intentarlo.");

                    } while (!verifyPhoneNumber(phoneNumber));

                    long imei;

                    do {
                        System.out.println("Introduzca el IMEI:");
                        imei = sc.nextLong();

                        if (verifyImei(imei)){
                            System.out.println("IMEI válido!");
                        } else System.out.println("IMEI inválido, vuelva a intentarlo.");

                    } while (!verifyImei(imei));

                    System.out.println("Introduzca la marca del teléfono:");
                    String brand = sc.next();

                    System.out.println("Introduzca el sistema operativo:");
                    String os = sc.next();

                    System.out.println("Introduzca el operador:");
                    String company = sc.next();

                    int holderId;
                    char holderIdLetter=0;

                    do {
                        System.out.println("Introduzca el DNI (12345678 X):");
                        holderId = sc.nextInt();
                        if (holderIdLetter==0){
                            System.out.println("Introduzca la letra del DNI:");
                        }
                        holderIdLetter = sc.next().toUpperCase().charAt(0);

                        if (verifyHolderId(holderId)){
                            System.out.println("Número del DNI válido!");
                        } else System.out.println("Num. del DNI inválido, vuelva a intentarlo.");

                        if (verifyHolderIdLetter(holderIdLetter)){
                            System.out.println("Letra del DNI válida!");
                        } else System.out.println("Letra del DNI inválida, vuelva a intentarlo.");

                    } while (!verifyHolderId(holderId)&&!verifyHolderIdLetter(holderIdLetter));

                    miMovil=new Movil(phoneNumber,imei,brand,os,company,holderId,holderIdLetter);
                    System.out.println("Nuevo móvil creado!");

                    break;
                case 2:
                    if(miMovil!=null){
                        System.out.println("*----Datos del teléfono----*");
                        System.out.println("*    Teléfono:\t"+miMovil.getPhoneNumber());
                        System.out.println("*    IMEI:\t\t"+miMovil.getImei());
                        System.out.println("*    Marca:\t\t"+miMovil.getBrand());
                        System.out.println("*    SO:\t\t"+miMovil.getOs());
                        System.out.println("*    Operador:\t"+miMovil.getCompany());
                        System.out.println("*    DNI/NIF:\t"+miMovil.getHolderId());
                        System.out.println("*    Letra DNI:\t"+miMovil.getHolderIdLetter());
                        System.out.println("*******************************");
                    } else {
                        System.out.println("Todavía no has creado ningún móvil...");
                    }
                    break;
                case 3:
                    System.out.println("???");
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Introduzca una opción correcta...");
                    break;
            }

        } while (option!=4);

    }

}
