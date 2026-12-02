package src.repository;

import java.util.ArrayList;
import src.model.Aluno;

public class AlunoRepository {

  // Cria a referência para a lista de alunos//
  private ArrayList<Aluno> alunos;

  // Inicializa a lista vazia//
  public AlunoRepository() {
    this.alunos = new ArrayList<>();
  }

  // Adiciona um aluno à lista//
  public void adicionarAluno(Aluno aluno) {
    alunos.add(aluno);
  }

  // Retorna todos os alunos cadastrados//
  public ArrayList<Aluno> listarAlunos() {
    return alunos;
  }
}

// Cria a referência para a lista de Cursos//
// Inicializa a lista vazia//
// Adiciona um curso à lista/
// Retorna todos os cursos cadastrados//
