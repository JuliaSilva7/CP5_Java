package br.com.fiap.model.dao;

import br.com.fiap.model.dto.Filme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class FilmeDAO {
    private Connection con;

    public FilmeDAO(Connection con) {
        this.con = con;
    }
    public Connection getCon() {
        return con;
    }

    public String inserir(Filme filme) {
        String sql = "insert into ddd_filme(titulo,genero,produtora) values(?,?,?)";
        try (PreparedStatement ps = getCon().prepareStatement(sql)) {
            ps.setString(1, filme.getTitulo());
            ps.setString(2, filme.getGenero());
            ps.setString(3, filme.getProdutora());
            if (ps.executeUpdate() > 0) {
                return "Inserido com sucesso";
            } else {
                return "Erro ao inserir";
            }
        } catch (SQLException e) {
            return "Erro de SQL: " + e.getMessage();
        }
    }

    public String alterar(Filme filme) {
        String sql = "update ddd_filme set titulo=?,genero=?,produtora=? where codigo=?";
        try (PreparedStatement ps = getCon().prepareStatement(sql)) {
            ps.setString(3, filme.getTitulo());
            ps.setString(1, filme.getGenero());
            ps.setString(2, filme.getProdutora());
            if (ps.executeUpdate() > 0) {
                return "Alterado com sucesso";
            } else {
                return "Erro ao alterar";
            }
        } catch (SQLException e) {
            return "Erro de SQL: " + e.getMessage();
        }
    }

    public String excluir(Filme filme) {
        String sql = "delete from ddd_filme where codigo=?";
        try (PreparedStatement ps = getCon().prepareStatement(sql)) {
            ps.setInt(1, filme.getCodigo());
            if (ps.executeUpdate() > 0) {
                return "Excluído com sucesso";
            } else {
                return "Erro ao excluir";
            }
        } catch (SQLException e) {
            return "Erro de SQL: " + e.getMessage();
        }
    }

    public ArrayList<Filme> listarTodos() {
        ArrayList<Filme> filmes = new ArrayList<>();

        String sql = "select * from ddd_filme";
        try (PreparedStatement ps = getCon().prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Filme filme = new Filme();

                filme.setTitulo(rs.getString("titulo"));
                filme.setGenero((rs.getString("genero")));
                filme.setCodigo(rs.getInt("codigo"));
                filme.setProdutora(rs.getString(("produtora")));

                filmes.add(filme);

            }
        } catch (SQLException e) {
            System.out.println("Erro de SQL: " + e.getMessage());
        }

        return filmes;
    }
}
