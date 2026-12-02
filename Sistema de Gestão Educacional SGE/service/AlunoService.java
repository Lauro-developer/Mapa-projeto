package service;

import java.util.ArrayList;
import model.Aluno;
import repository.AlunoRepository;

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
