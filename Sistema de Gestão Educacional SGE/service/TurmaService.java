package service;

import java.util.List;
import java.util.stream.Collectors;
import model.Aluno;
import model.Professor;
import model.Turma;
import repository.TurmaRepository;

public class TurmaService {

  private final TurmaRepository turmaRepository;

  public TurmaService(TurmaRepository turmaRepository) {
    this.turmaRepository = turmaRepository;
  }

  // Permite à interface rejeitar um código inválido ou repetido antes de pedir o resto dos dados
  public void verificarCodigoDisponivel(int codigo) {
    if (codigo <= 0) {
      throw new IllegalArgumentException("O código da turma deve ser um número maior que zero.");
    }
    if (turmaRepository.buscarPorCodigo(codigo).isPresent()) {
      throw new IllegalArgumentException("Já existe uma turma com esse código.");
    }
  }

  public void cadastrarTurma(Turma turma) {
    if (turma == null) {
      throw new IllegalArgumentException("Turma não pode ser nula.");
    }
    verificarCodigoDisponivel(turma.getCodigo());
    turmaRepository.adicionarTurma(turma);
  }

  public List<Turma> listarTurmas() {
    return turmaRepository.listarTurmas();
  }

  public Turma buscarPorCodigo(int codigo) {
    return turmaRepository.buscarPorCodigo(codigo)
        .orElseThrow(() -> new IllegalArgumentException("Turma não encontrada."));
  }

  public List<Turma> listarTurmasDoAluno(Aluno aluno) {
    return turmaRepository.listarTurmas().stream()
        .filter(t -> t.possuiAluno(aluno))
        .collect(Collectors.toList());
  }

  public void matricularAluno(Turma turma, Aluno aluno) {
    turma.adicionarAluno(aluno); // recusa aluno repetido
  }

  // Troca o professor da turma e devolve o professor que foi substituído
  public Professor associarProfessor(Turma turma, Professor professor) {
    Professor anterior = turma.getProfessor();
    if (professor != null && anterior.getRegistro() == professor.getRegistro()) {
      throw new IllegalArgumentException("Esse professor já é o responsável por esta turma.");
    }
    turma.setProfessor(professor);
    return anterior;
  }
}
