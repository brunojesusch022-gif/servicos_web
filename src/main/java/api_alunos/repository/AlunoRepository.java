package api_alunos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import api_alunos.model.Aluno;

public interface AlunoRepository
        extends JpaRepository<Aluno, Long> {

}
