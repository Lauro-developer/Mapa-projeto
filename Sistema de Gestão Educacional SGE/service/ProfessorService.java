package service;

import java.util.ArrayList;
import repository.ProfessorRepository;
import model.Professor;

public class ProfessorService {
  // Cria uma referência para o Repository que será responsável pelo armazenamento
  // dos professores//
  private ProfessorRepository professorRepository;

  public ProfessorService() {
    // Inicializa um objeto ProfessorRepository//
    this.professorRepository = new ProfessorRepository();
  }

  // Recebe um professor e encaminha para o Repository armazenar//
  public void cadastrarProfessor(Professor professor) {
    professorRepository.adicionarProfessor(professor);
  }

  // Solicita ao Repository a lista de professores e retorna o resultado//
  public ArrayList<Professor> listarProfessores() {
    return professorRepository.listarProfessores();
  }
}
