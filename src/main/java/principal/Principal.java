package principal;

import model.Aluno;
import dao.AlunoDAO;

public class Principal {

    public static void main(String[] args) {

        // Inserindo alunos
        AlunoDAO.insertAlunoBD(new Aluno(1, "João", 20, "Sistemas", 2));
        AlunoDAO.insertAlunoBD(new Aluno(2, "Maria", 22, "Computação", 3));

        System.out.println("### LISTA INICIAL ###");
        for (Aluno a : AlunoDAO.getMinhaLista()) {
            System.out.println(a);
        }

        // Atualizando aluno
        AlunoDAO.updateAlunoBD(1, new Aluno(1, "João Silva", 21, "Sistemas", 3));

        System.out.println("\n### APÓS UPDATE ###");
        for (Aluno a : AlunoDAO.getMinhaLista()) {
            System.out.println(a);
        }

        // Removendo aluno
        AlunoDAO.deleteAlunoBD(2);

        System.out.println("\n### APÓS DELETE ###");
        for (Aluno a : AlunoDAO.getMinhaLista()) {
            System.out.println(a);
        }
    }
}
