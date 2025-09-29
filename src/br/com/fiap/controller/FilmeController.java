package br.com.fiap.controller;

import br.com.fiap.model.dao.FilmeDAO;
import br.com.fiap.model.dao.ConnectionFactory;
import br.com.fiap.model.dto.Filme;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class FilmeController {
    public String inserirFilme(String titulo, String genero, String produtora) throws ClassNotFoundException, SQLException {
        String resultado;
        Connection con = ConnectionFactory.abrirConexao();

        Filme filme = new Filme(titulo, genero, produtora);

        FilmeDAO filmeDAO = new FilmeDAO(con);
        resultado = filmeDAO.inserir(filme);
        ConnectionFactory.fecharConexao(con);
        return resultado;
    }

    public String alterarFilme(int codigo, String titulo, String genero, String produtora) throws ClassNotFoundException, SQLException {
        String resultado;
        Connection con = ConnectionFactory.abrirConexao();

        Filme filme = new Filme(codigo, titulo, genero, produtora);

        FilmeDAO filmeDAO = new FilmeDAO(con);
        resultado = filmeDAO.alterar(filme);
        ConnectionFactory.fecharConexao(con);
        return resultado;
    }

    public String excluirFilme(int codigo) throws ClassNotFoundException, SQLException {
        String resultado;
        Connection con = ConnectionFactory.abrirConexao();

        Filme filme = new Filme();
        filme.setCodigo(codigo);

        FilmeDAO filmeDAO = new FilmeDAO(con);
        resultado = filmeDAO.excluir(filme);
        ConnectionFactory.fecharConexao(con);
        return resultado;
    }

    public String listarTodosFilmes() throws ClassNotFoundException, SQLException {
        ArrayList<Filme> filmes;
        Connection con = ConnectionFactory.abrirConexao();
        FilmeDAO filmeDAO = new FilmeDAO(con);
        filmes = filmeDAO.listarTodos();

        String filmesFormatados = "";

        for (Filme filme : filmes) {
            filmesFormatados += String.format("Título: %s \nGênero: %s \nProdutora: %s \nCódigo: %d \n", filme.getTitulo(), filme.getGenero(), filme.getProdutora(), filme.getCodigo());
            filmesFormatados += "+=".repeat(20) + "\n";
        }

        ConnectionFactory.fecharConexao(con);
        return filmesFormatados;
    }
}
