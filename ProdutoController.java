package example.pagina.login.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import example.pagina.dto.ProdutoDto;
import example.pagina.dto.UsuarioDto;
import example.pagina.login.entity.Produto;
import example.pagina.login.repositories.ProdutoRepositories;
import jakarta.validation.Valid;

@RestController
public class ProdutoController {

	@Autowired
	ProdutoRepositories produtoRepository;

	@PostMapping
	public Produto saveUser(@Valid @RequestBody ProdutoDto user) {
		Produto produto = new Produto(user.getNome(), user.getQuantidade());
		produtoRepository.save(produto);
		return produto;
	}

	@GetMapping(value = "Banana")
	public List<Produto> listarProdutos1() {
		List<Produto> listaDeProdutos = produtoRepository.findAll();
		return listaDeProdutos;
	}

	@GetMapping(value = "tomate")
	public List<Produto> listarProdutos() {
		return produtoRepository.findAll();
	}

}
