package br.com.projetoescola.escola.entity;

import jakarta.persistence.Id;

@Entity
public class Aluno {

    @Id
    @GeneratedValue(Strategy = GenerationType.AUTO)
    private Integer idAluno;

    @Column(nullable = false, lenght = 40)
    private String nomeAluno;
    
    @Column(nullable = false, lenght = 11)
    private String telefoneAluno;

    @Column(nullable = false, lenght = 40)
    private String enderecoAluno;

    @Column(nullable = false)
    private Integer rmAluno;

    @Column(nullable = false, lenght = 11)
    private String cpfAluno;
    
}
