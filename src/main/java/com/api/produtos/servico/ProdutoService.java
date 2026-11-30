package com.api.produtos.servico;



import com.api.produtos.model.Produto;
import com.api.produtos.repositorio.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> saveAll(List<Produto> produtos) {
        return produtoRepository.saveAll(produtos);
    }

    public void delete(Produto produto) {
        produtoRepository.delete(produto);
    }

    public Optional<Produto> findById(Long id) {
        return produtoRepository.findById(id);
    }

    public List<Produto> buscarPorNome(String nome) {
        return produtoRepository.buscarPorNome(nome);
    }

    public Page<Produto> buscarPorNomePaginado(
            String nome, int pagina, int tamanho, String direcao) {

        Sort ordenacao;

        if (direcao.equalsIgnoreCase("desc")) {
            ordenacao = Sort.by("nome").descending();
        } else {
            ordenacao = Sort.by("nome").ascending();
        }

        Pageable pageable = PageRequest.of(pagina, tamanho, ordenacao);

        return produtoRepository.buscarPorNomePaginado(nome, pageable);
    }
    @Transactional(readOnly = true)
    public void exibirProdutoComCategoria(Long id) {

        produtoRepository.findById(id).ifPresent(produto -> {

            System.out.println("Produto: " + produto.getNome());

            System.out.println("Categoria: " +
                    produto.getCategoria().getNome());

        });
    }
}
