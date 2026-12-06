package service;

import java.util.List;
import java.util.OptionalDouble;
import model.Aluno;
import model.Avaliacao;
import model.Turma;
import repository.AlunoRepository;

public class AlunoService {

  private final AlunoRepository alunoRepository;

  // O repositório é recebido pelo construtor (montado na classe Main)
  public AlunoService(AlunoRepository alunoRepository) {
    this.alunoRepository = alunoRepository;
  }

  public void cadastrarAluno(Aluno aluno) {
    if (aluno == null) {
      throw new IllegalArgumentException("Aluno não pode ser nulo.");
    }
    if (alunoRepository.buscarPorMatricula(aluno.getMatricula()).isPresent()) {
      throw new IllegalArgumentException("Já existe um aluno com essa matrícula.");
    }
    alunoRepository.adicionarAluno(aluno);
  }

  public List<Aluno> listarAlunos() {
    return alunoRepository.listarAlunos();
  }

  public Aluno buscarPorMatricula(int matricula) {
    return alunoRepository.buscarPorMatricula(matricula)
        .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));
  }

  // Associa a avaliação ao aluno dentro de uma turma (Fase 3).
  // Nada é gravado se alguma validação falhar.
  public void registrarAvaliacao(Aluno aluno, Turma turma, String descricao, double nota) {
    if (aluno == null || turma == null) {
      throw new IllegalArgumentException("Aluno e turma são obrigatórios.");
    }
    if (!turma.possuiAluno(aluno)) {
      throw new IllegalArgumentException("O aluno não está matriculado nesta turma.");
    }
    Avaliacao avaliacao = new Avaliacao(descricao, turma); // valida a descrição
    avaliacao.atribuirNota(nota);                          // valida a nota (0 a 10)
    aluno.adicionarAvaliacao(avaliacao);
  }

  // Média de todas as notas registradas, de todos os alunos
  public OptionalDouble calcularMediaGeral() {
    return alunoRepository.listarAlunos().stream()
        .flatMap(a -> a.getAvaliacoes().stream())
        .mapToDouble(Avaliacao::getNota)
        .average();
  }
}
