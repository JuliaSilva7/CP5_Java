package br.com.fiap.view;

import br.com.fiap.controller.FilmeController;
import br.com.fiap.model.dto.Filme;

import javax.swing.*;

public class FilmeView {
    public static void main(String[] args) {
        int codigo;
        String titulo, genero, produtora;
        String[] escolha = {"Inserir um filme","Alterar um filme","Excluir um filme","Listar todos os filmes"};
        int opcao;
        FilmeController filmeController = new FilmeController();

        do {
            try {
                opcao = JOptionPane.showOptionDialog(null, "Escolha uma das opções abaixo", "Escolha", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, escolha, escolha[0]);
                switch (opcao) {
                    case 0:
                        // Inserir um filme
                        titulo = JOptionPane.showInputDialog("Digite o título do filme");
                        genero = JOptionPane.showInputDialog("Digite o gênero do filme (Exemplo: ação, comédia, drama)");
                        produtora = JOptionPane.showInputDialog("Digite a produtora do filme");
                        System.out.println(filmeController.inserirFilme(titulo, genero, produtora));
                        break;
                    case 1:
                        // Alterar um filme
                        codigo = Integer.parseInt(JOptionPane.showInputDialog("Insira o código do filme que deseja alterar"));
                        titulo = JOptionPane.showInputDialog("Digite o NOVO título do filme");
                        genero = JOptionPane.showInputDialog("Digite o NOVO gênero do filme (Exemplo: ação, comédia, drama)");
                        produtora = JOptionPane.showInputDialog("Digite a NOVA produtora do filme");
                        System.out.println(filmeController.alterarFilme(codigo, titulo, genero, produtora));
                        break;
                    case 2:
                        // Excluir um filme
                        codigo = Integer.parseInt(JOptionPane.showInputDialog("Insira o código do filme que deseja excluir"));
                        System.out.println(filmeController.excluirFilme(codigo));
                        break;
                    case 3:
                        // Listar todos os filmes
                        JOptionPane.showMessageDialog(null, filmeController.listarTodosFilmes());
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());;
            }
        } while (JOptionPane.showConfirmDialog(null, "Deseja continuar?", "Atenção", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0);
        JOptionPane.showMessageDialog(null, "Fim de Programa");
    }
}
