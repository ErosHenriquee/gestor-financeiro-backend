package br.com.eros.gestor_financeiro.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.eros.gestor_financeiro.model.Movimentacao;
import br.com.eros.gestor_financeiro.service.MovimentacaoService;

// @RestController: esta classe recebe requisições HTTP e responde em JSON
@RestController
// Todas as rotas desta classe começam com /movimentacoes
@RequestMapping("/movimentacoes")
// CORS: permite que o Angular (porta 4200) acesse esta API
@CrossOrigin(origins = "http://localhost:4200")

public class MovimentacaoController {

    private final MovimentacaoService service;
    // O Spring entrega o service pronto (injeção de dependência)
    public MovimentacaoController(MovimentacaoService service) {
        this.service = service;
    }

    // POST /movimentacoes -> cria uma nova movimentação
    // @RequestBody: pega o JSON enviado e transforma em objeto Movimentacao
    @PostMapping
    public Movimentacao criar(@RequestBody Movimentacao movimentacao) {
        return service.salvar(movimentacao);
    }

    // GET /movimentacoes -> lista todas
    // GET /movimentacoes?categoria=Lazer -> lista só de uma categoria
    @GetMapping
    public List<Movimentacao> listar(@RequestParam(required = false) String categoria) {
        if (categoria != null) {
            return service.listarPorCategoria(categoria);
        }
        return service.listarTodas();
    }

    // GET /movimentacoes/saldo -> devolve o saldo (receitas - despesas)
    @GetMapping("/saldo")
    public double saldo() {
        return service.calcularSaldo();
    }

    // PUT /movimentacoes/{id} -> atualiza uma movimentação
    // @PathVariable: pega o id que vem na URL
    @PutMapping("/{id}")
    public Movimentacao atualizar(@PathVariable String id, @RequestBody Movimentacao movimentacao) {
        return service.atualizar(id, movimentacao);
    }

    // DELETE /movimentacoes/{id} -> exclui uma movimentação
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id) {
        service.deletar(id);
    }
    
}
