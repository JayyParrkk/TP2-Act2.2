package serverPackage;

import java.net.*;
import java.io.*;
import Client_server.Operation;

public class Server {

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(1010);
        System.out.println("Serveur en attente de connexion...");

        Socket socket = serverSocket.accept();
        System.out.println("Client connecté : " + socket.getInetAddress());

        // lire lobject recuu de la client
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        Operation operation = (Operation) ois.readObject();

        // les donnnee de lobject 
        double operand1 = operation.getOperand1();
        double operand2 = operation.getOperand2();
        String operator = operation.getOperator();

        // Calcul du résultat
        double res = 0;
        String message;
    //J'utilise le messaage et valueof pour rendre le resulta sous form de String nond 
        switch (operator) {
            case "+": res = operand1 + operand2;
                        message = String.valueOf(res); break;
            case "-": res = operand1 - operand2;
                        message = String.valueOf(res); break;
            case "*": res = operand1 * operand2;
                        message = String.valueOf(res); break;
            case "/":
                if (operand2 != 0)
                    message = String.valueOf(operand1 / operand2);
                else
                    message = "division par zéro";
                break;
            default:
                message = "Opérateur invalide";
        }

        // envoyer le résultat au client
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        oos.writeObject(message);

        // Fermeture
        oos.close();
        ois.close();
        socket.close();
        serverSocket.close();
        System.out.println("Serveur terminé.");
    }
}
