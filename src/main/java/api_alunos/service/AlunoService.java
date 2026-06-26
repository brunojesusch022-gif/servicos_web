package api_alunos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import api_alunos.model.Aluno;
import api_alunos.model.Turma;
import api_alunos.repository.AlunoRepository;
import api_alunos.repository.TurmaRepository;
import api_alunos.exception.AlunoNaoEncontradoException;
import api_alunos.exception.TurmaNaoEncontradaException;
import api_alunos.dto.AlunoDTO;

@Service
public class AlunoService {

	private final AlunoRepository repository;

	private final TurmaRepository turmaRepository;

	public AlunoService(AlunoRepository repository, TurmaRepository turmaRepository) {
		this.repository = repository;
		this.turmaRepository = turmaRepository;
	}
	public List<Aluno> listar() {

		return repository.findAll();

	}

	public Aluno buscar(Long id) {

		return repository.findById(id)
				.orElseThrow(() -> new AlunoNaoEncontradoException(id));

	}

	public Aluno salvar(Aluno aluno) {

		if (aluno.getTurma() != null && aluno.getTurma().getId() != null) {

			Turma turma = turmaRepository.findById(aluno.getTurma().getId())
					.orElseThrow(() -> new RuntimeException("Turma não encontrada"));

			aluno.setTurma(turma);
		}

		return repository.save(aluno);
	}

	public Aluno criarAluno(AlunoDTO dto) {

		Aluno aluno = new Aluno();

		aluno.setNome(dto.getNome());
		aluno.setEmail(dto.getEmail());
		aluno.setMatricula(dto.getMatricula());
		aluno.setIdade(dto.getIdade());
		aluno.setAtivo(dto.getAtivo());

		if (dto.getTurmaId() != null) {

			Turma turma = turmaRepository.findById(dto.getTurmaId())
					.orElseThrow(() -> new TurmaNaoEncontradaException(dto.getTurmaId()));

			aluno.setTurma(turma);
		}

		return repository.save(aluno);
	}
	
	public void remover(Long id) {

		Aluno aluno = buscar(id);

		repository.delete(aluno);

	}

}