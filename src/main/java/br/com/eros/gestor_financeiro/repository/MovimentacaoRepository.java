package br.com.eros.gestor_financeiro.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.com.eros.gestor_financeiro.model.Movimentacao;

// Repository = camada que acessa o banco de dados.
// Ao estender MongoRepository, o Spring já cria sozinho os métodos:
// save() (salvar/atualizar), findAll() (listar todos),
// findById() (buscar por id) e deleteById() (excluir).
// Os tipos entre <> são: a classe do documento (Movimentacao)
// e o tipo do id (String).
public interface MovimentacaoRepository extends MongoRepository<Movimentacao, String> {
    // Método extra: o Spring entende o nome e monta a busca sozinho.
    // "findByCategoria" = buscar movimentações pelo campo "categoria".
    List<Movimentacao> findByCategoria(String categoria);
}
