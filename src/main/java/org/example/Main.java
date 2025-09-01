package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Sistema de control de ascenso de personas");

        Scanner leerTeclado=new Scanner(System.in);

        Integer pesoUsuarios;
        Double alturaUsuarios;

        System.out.println("Digita el peso de 5 usuarios");
        pesoUsuarios=leerTeclado.nextInt();

        System.out.println("Digita la altura de 5 usuarios");
        alturaUsuarios=leerTeclado.nextDouble();

            if (pesoUsuarios<150){
                System.out.println("Sigue tu destino.");
            }else {
                System.out.println("Lo sentimos, hay mucho peso a bordo.");
            }
        }

    }
