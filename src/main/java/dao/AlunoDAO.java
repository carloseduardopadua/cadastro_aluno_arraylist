package dao;

import model.Aluno;
import java.util.ArrayList;

public class AlunoDAO {

    private static ArrayList<Aluno> minhaLista = new ArrayList<>();

    public static ArrayList<Aluno> getMinhaLista() {
        return minhaLista;
    }

    public static void setMinhaLista(ArrayList<Aluno> minhaLista) {
        AlunoDAO.minhaLista = minhaLista;
    }

    // Inserir
    public static boolean insertAlunoBD(Aluno aluno) {
        minhaLista.add(aluno);
        return true;
    }

    // Remover por ID
    public static boolean deleteAlunoBD(int id) {
        int indice = procuraIndice(id);
        if (indice != -1) {
            minhaLista.remove(indice);
            return true;
        }
        return false;
    }

    // Atualizar por ID
    public static boolean updateAlunoBD(int id, Aluno aluno) {
        int indice = procuraIndice(id);
        if (indice != -1) {
            minhaLista.set(indice, aluno);
            return true;
        }
        return false;
    }

    // Buscar índice pelo ID
    private static int procuraIndice(int id) {
        for (int i = 0; i < minhaLista.size(); i++) {
            if (minhaLista.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }
}