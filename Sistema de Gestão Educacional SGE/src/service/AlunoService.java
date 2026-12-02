package src.service;

import java.util.ArrayList;
import src.model.Aluno;
import src.repository.AlunoRepository;

public class AlunoService {

  private AlunoRepository alunoRepository;

  public AlunoService() {
    this.alunoRepository = new AlunoRepository();
  }

  public void cadastrarAluno(Aluno aluno) {
    alunoRepository.adicionarAluno(aluno);
  }

  public ArrayList<Aluno> listarAlunos() {
    return alunoRepository.listarAlunos();
  }
}
