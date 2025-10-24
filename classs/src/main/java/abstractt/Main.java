package abstractt;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CuentaAhorro ahorro = new CuentaAhorro();
        CuentaCorriente corriente = new CuentaCorriente();
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int elec, cifras;
        boolean func = true;

        while (func) {
            System.out.println("Elige la cuenta: 1.Ahorro   2.Corriente   3.Salir");
            elec = sc.nextInt();
            switch (elec) {
                case 1:
                    if (ahorro.getTitular() == null) {
                        sc.nextLine();
                        System.out.println("Pon nombre");
                        ahorro.setTitular(sc.nextLine());
                        System.out.println("Cuanto dinero quieres pasar a tu cuenta?");
                        ahorro.setSaldo(sc.nextDouble());
                        ahorro.setNumeroCuenta(rand.nextInt(100000));
                        ahorro.setInteresMensual(1.12);
                    }
                    System.out.println("Que quieres hacer: 1.depositar   2.retirar   3.decir crifras   4.mostrar informacion");
                    elec = sc.nextInt();
                    switch (elec) {
                        case 1:
                            System.out.println("Cuanto quieres depositar");
                            ahorro.depositar(sc.nextDouble());
                            break;
                        case 2:
                            System.out.println("Cuanto quiere retirar");
                            ahorro.retirar(sc.nextDouble());
                            break;
                        case 3:
                            cifras = String.valueOf(Math.abs(ahorro.getNumeroCuenta())).length();
                            System.out.println("numero de cuenta:   " + ahorro.getNumeroCuenta() + "   cifras:   " + cifras);
                            break;
                        case 4:
                            ahorro.mostrarInfo();
                            break;
                        default:
                            System.out.println("Pusiste algo distinto");
                            break;
                    }
                    
                    break;
                case 2:
                    if (corriente.getTitular() == null) {
                        sc.nextLine();
                        System.out.println("Pon nombre");
                        corriente.setTitular(sc.nextLine());
                        System.out.println("Cuanto dinero quieres pasar a tu cuenta?");
                        corriente.setSaldo(sc.nextDouble());
                        corriente.setNumeroCuenta(rand.nextInt(100000));
                        System.out.println("Dame el limite");
                        corriente.setLimite(sc.nextDouble());;
                    }
                    System.out.println("Que quieres hacer: 1.depositar   2.retirar   3.decir crifras   4.mostrar informacion");
                    elec = sc.nextInt();
                    switch (elec) {
                        case 1:
                            System.out.println("Cuanto quieres depositar");
                            corriente.depositar(sc.nextDouble());
                            break;
                        case 2:
                            System.out.println("Cuanto quiere retirar");
                            corriente.retirar(sc.nextDouble());
                            break;
                        case 3:
                            cifras = String.valueOf(Math.abs(corriente.getNumeroCuenta())).length();
                            System.out.println("numero de cuenta:   " + corriente.getNumeroCuenta() + "   cifras:   " + cifras);
                            break;
                        case 4:
                            corriente.mostrarInfo();
                            break;
                        default:
                            System.out.println("Pusiste algo distinto");
                            break;
                    }
                    
                    break;
                case 3:
                    func = false;
                    break;
                default:
                    System.out.println("Pusiste algo distinto");
                    break;
            }
        }
        
        sc.close();
    }
}