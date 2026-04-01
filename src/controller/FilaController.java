package controller;

import br.edu.fateczl.filagenerica.Fila;

public class FilaController {

    private int contadorPrioritario = 0;

    // Inserir
    public void inserir(Fila<Integer> fila, int senha) {
        fila.insert(senha);
    }

    // Remover
    public int remover(Fila<Integer> fila) throws Exception {
        if (fila.isEmpty()) {
            throw new Exception("Fila vazia");
        }
        return fila.remove();
    }

    // Chamada com regra 3:1
    public int chamar(Fila<Integer> normal, Fila<Integer> prioritario) throws Exception {

        // Se tem prioritário E ainda não bateu 3 chamadas
        if (!prioritario.isEmpty() && contadorPrioritario < 3) {
            contadorPrioritario++;
            return prioritario.remove();
        }

        // Se não tem prioritário
        if (prioritario.isEmpty() && !normal.isEmpty()) {
            contadorPrioritario = 0;
            return normal.remove();
        }

        // Se já chamou 3 prioritários → chama normal
        if (!normal.isEmpty()) {
            contadorPrioritario = 0;
            return normal.remove();
        }

        throw new Exception("Filas vazias");
    }
}