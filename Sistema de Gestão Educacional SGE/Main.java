import repository.AlunoRepository;
import repository.CursoRepository;
import repository.ProfessorRepository;
import repository.TurmaRepository;
import service.AlunoService;
import service.CursoService;
import service.ProfessorService;
import service.TurmaService;
import ui.Menu;

/**
 * Ponto de entrada: monta as camadas do sistema.
 * repository (armazenamento) -> service (regras de negócio) -> ui (menu).
 */
public class Main {

    public static void main(String[] args) {

        // Camada repository
        AlunoRepository alunoRepository = new AlunoRepository();
        ProfessorRepository professorRepository = new ProfessorRepository();
        CursoRepository cursoRepository = new CursoRepository();
        TurmaRepository turmaRepository = new TurmaRepository();

        // Camada service
        AlunoService alunoService = new AlunoService(alunoRepository);
        ProfessorService professorService = new ProfessorService(professorRepository);
        CursoService cursoService = new CursoService(cursoRepository);
        TurmaService turmaService = new TurmaService(turmaRepository);

        // Camada ui
        Menu menu = new Menu(alunoService, professorService, cursoService, turmaService);
        menu.exibirMenu();
    }
}
