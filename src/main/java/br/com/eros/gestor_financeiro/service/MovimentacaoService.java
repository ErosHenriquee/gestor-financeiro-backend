package br.com.eros.gestor_financeiro.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.eros.gestor_financeiro.model.Movimentacao;
import br.com.eros.gestor_financeiro.model.TipoMovimentacao;
import br.com.eros.gestor_financeiro.repository.MovimentacaoRepository;

@Service
// @Service: indica ao Spring que esta classe guarda a lógica do programa
public class MovimentacaoService {
    private final MovimentacaoRepository repository;
    // Injeção de dependência: o Spring entrega o repository pronto
    // para usarmos, sem precisar criar com "new"

    public MovimentacaoService(MovimentacaoRepository repository) {
        this.repository = repository;
    }

    // Salvar uma nova movimentação no banco
    public Movimentacao salvar(Movimentacao movimentacao) {
        return repository.save(movimentacao);
    }

    // Listar todas as movimentações
    public List<Movimentacao> listarTodas() {
        return repository.findAll();
    }

    // Listar apenas as movimentações de uma categoria
    public List<Movimentacao> listarPorCategoria(String categoria) {
        return repository.findByCategoria(categoria);
    }

    // Atualizar uma movimentação existente
    public Movimentacao atualizar(String id, Movimentacao dados) {
        // Busca a movimentação pelo id; se não existir, lança um erro
        Movimentacao existente = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Movimentação não encontrada"));
        // Troca os campos antigos pelos novos
        existente.setDescricao(dados.getDescricao());
        existente.setValor(dados.getValor());
        existente.setTipo(dados.getTipo());
        existente.setCategoria(dados.getCategoria());
        existente.setData(dados.getData());

        return repository.save(existente);
    }

    // Excluir uma movimentação pelo id
    public void deletar(String id) {
        repository.deleteById(id);
    }

    // Calcular o saldo: soma das receitas menos soma das despesas
    public double calcularSaldo() {
        double saldo = 0;

        for (Movimentacao mov : repository.findAll()) {
            if (mov.getTipo() == TipoMovimentacao.RECEITA) {
                saldo += mov.getValor();   // receita aumenta o saldo
            } else {
                saldo -= mov.getValor();   // despesa diminui o saldo
            }
        }

        return saldo;
    }

}
