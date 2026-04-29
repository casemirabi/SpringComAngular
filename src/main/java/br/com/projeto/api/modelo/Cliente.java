package br.com.projeto.api.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "clientes")
@Getter
@Setter

//  Gerar tabela no banco de dados e trafegar informações com a API
public class Cliente {

    //  O JPA entende que o código é a chave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long codigo;
    private String nome;
    private int idade;
    private String cidade;


}
