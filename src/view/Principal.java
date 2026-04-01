package view;

import java.util.Scanner;
import controller.FilaController;
import br.edu.fateczl.filagenerica.Fila;

public class Principal {

    public static void main(String[] args) {

        Fila<Integer> fila = new Fila<>();
        Fila<Integer> filaPrioritarios = new Fila<>();
        FilaController fc = new FilaController();

        Scanner sc = new Scanner(System.in);

        int opc = 0;
        int senha = 1;

        do {
            System.out.println("\n1 - Nova senha NORMAL");
            System.out.println("2 - Nova senha PRIORITÁRIA");
            System.out.println("3 - Chamar senha");
            System.out.println("9 - Sair");

            opc = sc.nextInt();

            try {
                switch (opc) {

                    case 1:
                        fc.inserir(fila, senha++);
                        System.out.println("Senha normal gerada");
                        break;

                    case 2:
                        fc.inserir(filaPrioritarios, senha++);
                        System.out.println("Senha prioritária gerada");
                        break;

                    case 3:
                        int chamada = fc.chamar(fila, filaPrioritarios);
                        System.out.println("Chamando senha: " + chamada);
                        break;

                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } while (opc != 9);

        sc.close();
    }
}