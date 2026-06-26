package api_alunos.model;

import jakarta.persistence.*;
import lombok.Data;



@Entity
@Data
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String email;

    private String matricula;

    private Integer idade;

    private Boolean ativo;

    @ManyToOne
    @JoinColumn(name = "turma_id")
    private Turma turma;

}
