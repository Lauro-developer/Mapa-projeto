package src.repository;

import java.util.ArrayList;
import src.model.Professor;

public class ProfessorRepository {
  // Cria a referência para a lista de professores//
  private ArrayList<Professor> professores;

  // Inicializa a lista vazia//
  public ProfessorRepository() {
    this.professores = new ArrayList<>();
  }

  // Adiciona um professor à lista/
  public void adicionarProfessor(Professor professor) {
    professores.add(professor);
  }

  // Retorna todos os professores cadastrados//
  public ArrayList<Professor> listarProfessores() {
    return professores;
  }

}
