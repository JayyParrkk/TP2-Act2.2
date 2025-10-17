package ClientPackage;

import java.net.*;
import java.io.*;
import java.util.Scanner;
import Client_server.Operation;

public class Client {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 1010);
        System.out.println("Connecté au serveur.");

        Scanner s = new Scanner(System.in);

        System.out.print("Premier opérande : ");
        double op1 = s.nextDouble();

        System.out.print("Opérateur (+ - * /) : ");
        String operator = s.next();

        System.out.print("Deuxième opérande : ");
        double op2 = s.nextDouble();

        // Créeationn de l'objet opération
        Operation operation = new Operation(op1, operator, op2);

        // Envoyer l'objet au serveur
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        oos.writeObject(operation);

        // Recevoir le résultat du serveur
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        Object response = ois.readObject();

        System.out.println("Résultat reçu : " + response);

        // Fermeture
        ois.close();
        oos.close();
        socket.close();
        s.close();
    }
}
