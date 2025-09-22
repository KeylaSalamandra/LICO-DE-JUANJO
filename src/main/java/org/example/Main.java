package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String purpura="\u001B[35m";
        System.out.println(purpura+"Delicias Kate");

        System.out.println("1. Obleas --> 3000 🍩");
        System.out.println("2. Solteritas --> 3000 🍩 ");


        System.out.println("Bienvenido......... queremos conocerte");
        String nombreCliente;
        String nombreAcompañante;
        String telefonoClientes;
        Scanner leerTeclado= new Scanner(System.in);

        System.out.println("Cual es su nombre: 🙂");
        nombreCliente=leerTeclado.nextLine();
        System.out.println("Como se llama tu acompañante: 🐺");
        nombreAcompañante=leerTeclado.nextLine();
        System.out.println("Cual es tu telefono: 📲");
        telefonoClientes=leerTeclado.nextLine();

        System.out.println("Tus datos recogidos: ");
        System.out.println("Sunombre es: "+nombreCliente);
        System.out.println("Su acompañante es: "+nombreAcompañante);
        System.out.println("Su telefono es: "+telefonoClientes);

        System.out.println("Registrando tu orden: 💸");
        Integer opcionMenu=100;
        Integer cantidadPedidaCliente;
        Integer cantidadPedidaAcompañante;

        while (opcionMenu !=3){
            System.out.println("Quieres solteritas o obleas?");
            opcionMenu=leerTeclado.nextInt();

            //Evaluando el pedido
            if(opcionMenu==1){
                System.out.println("Elegiste obleas 🍩");
                System.out.println("Cuantos obleas lleva el pedido? ");
                cantidadPedidaCliente=leerTeclado.nextInt();
                System.out.println("El cliente pidio"+cantidadPedidaCliente);

            }else if (opcionMenu==2){
                System.out.println("Elegiste solterita 🍩 ");
                System.out.println("Cuantos solteritas lleva el pedido? ");
                cantidadPedidaAcompañante=leerTeclado.nextInt();
                System.out.println("El cliente pidio"+cantidadPedidaAcompañante);
            }else{

            }



        }


    }
}

