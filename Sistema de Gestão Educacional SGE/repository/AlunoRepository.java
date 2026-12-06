package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import model.Aluno;

public class AlunoRepository {

  // Armazenamento temporário em lista (somente em memória)
  private final ArrayList<Aluno> alunos = new ArrayList<>();

  public void adicionarAluno(Aluno aluno) {
    alunos.add(aluno);
  }

  // Visão somente leitura: quem consome não altera a lista interna
  public List<Aluno> listarAlunos() {
    return Collections.unmodifiableList(alunos);
  }

  public Optional<Aluno> buscarPorMatricula(int matricula) {
    return alunos.stream().filter(a -> a.getMatricula() == matricula).findFirst();
  }
}
