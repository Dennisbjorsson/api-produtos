package com.api.produtos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.api.produtos.model.Categoria;
import com.api.produtos.model.Produto;
import com.api.produtos.servico.CategoriaService;
import com.api.produtos.servico.ProdutoService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class ProdutosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProdutosApplication.class, args);
	}

	@Bean
	public CommandLineRunner executar(
			CategoriaService categoriaService,
			ProdutoService produtoService) {

		return args -> {

			Categoria pingentes = categoriaService.save(
					new Categoria("Pingentes", "Acessórios nórdicos")
			);

			Categoria camisetas = categoriaService.save(
					new Categoria("Camisetas", "Roupas temáticas")
			);

			Produto produto1 = new Produto(
					"Martelo de Thor",
					"Pingente de prata",
					new BigDecimal("49.90"),
					pingentes
			);

			Produto produto2 = new Produto(
					"Lobo Fenrir",
					"Pingente nórdico",
					new BigDecimal("39.90"),
					pingentes
			);

			Produto produto3 = new Produto(
					"Camiseta Viking",
					"Camiseta preta",
					new BigDecimal("59.90"),
					camisetas
			);

			produtoService.saveAll(
					List.of(produto1, produto2, produto3)
			);

			System.out.println("Produtos cadastrados com sucesso!");

			System.out.println("\n=== BUSCAR PRODUTO POR ID ===");

			produtoService.findById(produto1.getId()).ifPresent(produto -> {

				System.out.println("ID: " + produto.getId());
				System.out.println("Nome: " + produto.getNome());
				System.out.println("Descrição: " + produto.getDescricao());
				System.out.println("Preço: R$ " + produto.getPreco());

			});

			System.out.println("\n=== BUSCAR PRODUTO POR NOME ===");

			List<Produto> produtosEncontrados =
					produtoService.buscarPorNome("Martelo");

			for (Produto produto : produtosEncontrados) {

				System.out.println("ID: " + produto.getId());
				System.out.println("Nome: " + produto.getNome());
				System.out.println("Preço: R$ " + produto.getPreco());

			}

			System.out.println("\n=== PAGINAÇÃO E ORDENAÇÃO ===");

			Page<Produto> paginaProdutos =
					produtoService.buscarPorNomePaginado("", 0, 2, "asc");

			for (Produto produto : paginaProdutos.getContent()) {

				System.out.println("Nome: " + produto.getNome());
				System.out.println("Preço: R$ " + produto.getPreco());

			}

			System.out.println("Total de produtos: " + paginaProdutos.getTotalElements());
			System.out.println("Total de páginas: " + paginaProdutos.getTotalPages());
			System.out.println("Página atual: " + paginaProdutos.getNumber());

			System.out.println("\n=== ORDENAÇÃO DESCENDENTE ===");

			Page<Produto> paginaDescendente =
					produtoService.buscarPorNomePaginado("", 0, 3, "desc");

			for (Produto produto : paginaDescendente.getContent()) {

				System.out.println("Nome: " + produto.getNome());
				System.out.println("Preço: R$ " + produto.getPreco());

			}

			System.out.println("\n=== PAGINAÇÃO COM FILTRO ===");

			Page<Produto> paginaFiltrada =
					produtoService.buscarPorNomePaginado("martelo", 0, 2, "asc");

			for (Produto produto : paginaFiltrada.getContent()) {

				System.out.println("Nome: " + produto.getNome());
				System.out.println("Preço: R$ " + produto.getPreco());

			}

			System.out.println("Total encontrado: " + paginaFiltrada.getTotalElements());

			System.out.println("\n=== EXCLUIR PRODUTO ===");

			produtoService.delete(produto2);

			System.out.println("Produto excluído com sucesso!");

			if (produtoService.findById(produto2.getId()).isEmpty()) {

				System.out.println("O produto não existe mais no banco de dados!");

			} else {

				System.out.println("O produto ainda está cadastrado!");

			}

			System.out.println("\n=== CADASTRAR NOVO PRODUTO ===");

			Produto novoProduto = new Produto(
					"Pingente de Odin",
					"Pingente de aço",
					new BigDecimal("79.90"),
					pingentes
			);

			Produto produtoSalvo = produtoService.save(novoProduto);

			System.out.println("ID: " + produtoSalvo.getId());
			System.out.println("Nome: " + produtoSalvo.getNome());
			System.out.println("Preço: R$ " + produtoSalvo.getPreco());

			System.out.println("\n=== BUSCAR CATEGORIA POR ID ===");

			categoriaService.findById(pingentes.getId()).ifPresent(categoria -> {

				System.out.println("ID: " + categoria.getId());
				System.out.println("Nome: " + categoria.getNome());
				System.out.println("Descrição: " + categoria.getDescricao());

			});

			System.out.println("\n=== CADASTRAR NOVAS CATEGORIAS ===");

			Categoria aneis = new Categoria(
					"Anéis", "Anéis nórdicos"
			);

			Categoria braceletes = new Categoria(
					"Braceletes", "Braceletes vikings"
			);

			List<Categoria> categoriasSalvas =
					categoriaService.saveAll(List.of(aneis, braceletes));

			for (Categoria categoria : categoriasSalvas) {

				System.out.println("ID: " + categoria.getId());
				System.out.println("Nome: " + categoria.getNome());
				System.out.println("Descrição: " + categoria.getDescricao());

			}

			System.out.println("\n=== EXCLUIR CATEGORIA ===");

			categoriaService.delete(aneis);

			if (categoriaService.findById(aneis.getId()).isEmpty()) {

				System.out.println("Categoria excluída com sucesso!");

			} else {

				System.out.println("A categoria ainda existe!");

			}

			System.out.println("\n=== TESTANDO LAZY LOADING ===");

			produtoService.exibirProdutoComCategoria(produto1.getId());

		};


	}

}
