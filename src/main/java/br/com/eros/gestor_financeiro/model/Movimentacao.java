package br.com.eros.gestor_financeiro.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "movimentacoes")
// @Document: indica que esta classe vira uma coleção no MongoDB
@Data
// @Data (Lombok): cria sozinho os getters, setters e toString
public class Movimentacao {

    @Id
    private String id;

    private String descricao;
    private double valor;
    private TipoMovimentacao tipo;
    private String categoria;
    private LocalDate data;

}