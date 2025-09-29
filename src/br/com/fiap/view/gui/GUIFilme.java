package br.com.fiap.view.gui;

import br.com.fiap.controller.FilmeController;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GUIFilme extends JPanel {
    private JLabel lbCodigo, lbTitulo, lbGenero, lbProdutora, lbImagem;
    private JTextField tfCodigo, tfTitulo, tfProdutora;
    private JButton btPesquisa, btNovo, btAtualiza, btApaga, btCancelar;
    private JList<String> liGenero;
    private ImageIcon imagem1;
    private JScrollPane sp;

    public GUIFilme() {
        inicializarComponentes();
        definirEventos();
    }

    private void inicializarComponentes() {
        setLayout(null);
        setBackground(Color.orange);

        // campos novos: Código + Título + Produtora
        lbCodigo = new JLabel("Código:", JLabel.RIGHT);
        tfCodigo = new JTextField();

        lbTitulo = new JLabel("Título:", JLabel.RIGHT);
        tfTitulo = new JTextField();

        lbGenero = new JLabel("Gênero:", JLabel.RIGHT);
        String[] generos = {"Drama", "Comédia", "Suspense", "Ficção"};
        liGenero = new JList<String>(generos);
        sp = new JScrollPane(liGenero);

        imagem1 = new ImageIcon();
        lbImagem = new JLabel(imagem1);

        lbProdutora = new JLabel("Produtora:", JLabel.RIGHT);
        tfProdutora = new JTextField();

        btPesquisa = new JButton(new ImageIcon(getClass().getResource("images/search_icon.png")));
        btNovo = new JButton(new ImageIcon(getClass().getResource("images/new_icon.png")));
        btAtualiza = new JButton(new ImageIcon(getClass().getResource("images/update_icon.png")));
        btApaga = new JButton(new ImageIcon(getClass().getResource("images/delete_icon.png")));
        btCancelar = new JButton(new ImageIcon(getClass().getResource("images/exit_icon.png")));

        // posicionamento (ajuste conforme layout desejado)
        lbCodigo.setBounds(10, 5, 80, 25);
        tfCodigo.setBounds(100, 5, 120, 25);

        lbTitulo.setBounds(10, 35, 80, 25);
        tfTitulo.setBounds(100, 35, 240, 25);

        lbGenero.setBounds(360, 5, 80, 25);
        sp.setBounds(360, 35, 80, 80);

        lbImagem.setBounds(460, 5, 128, 128);

        lbProdutora.setBounds(10, 125, 80, 25);
        tfProdutora.setBounds(100, 125, 240, 25);

        btPesquisa.setBounds(50, 200, 60, 40);
        btNovo.setBounds(120, 200, 60, 40);
        btAtualiza.setBounds(190, 200, 60, 40);
        btApaga.setBounds(260, 200, 60, 40);
        btCancelar.setBounds(330, 200, 60, 40);

        // adiciona componentes
        add(lbCodigo);
        add(tfCodigo);
        add(lbTitulo);
        add(tfTitulo);
        add(lbGenero);
        add(sp);
        add(lbImagem);
        add(lbProdutora);
        add(tfProdutora);
        add(btPesquisa);
        add(btNovo);
        add(btAtualiza);
        add(btApaga);
        add(btCancelar);
    }

    private void definirEventos() {
        btCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        liGenero.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!liGenero.isSelectionEmpty()) {
                    imagem1 = new ImageIcon(getClass().getResource("colors/"
                            + liGenero.getSelectedValue() + ".png"));
                    lbImagem.setIcon(imagem1);
                }
            }
        });

        btApaga.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FilmeController filmeController = new FilmeController();
                try {
                    if (tfCodigo.getText().trim().equals("")) {
                        JOptionPane.showMessageDialog(null, "Preencha o código");
                        tfCodigo.requestFocus();
                        return;
                    }
                    try {
                        int codigo = Integer.parseInt(tfCodigo.getText().trim());
                        JOptionPane.showMessageDialog(null, filmeController.excluirFilme(codigo));
                        tfCodigo.setText("");
                        tfTitulo.setText("");
                        tfProdutora.setText("");
                        lbImagem.setIcon(null);
                        liGenero.clearSelection();
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(null, "Código inválido. Digite apenas números.");
                        tfCodigo.requestFocus();
                    }
                } catch (Exception e2) {
                    JOptionPane.showMessageDialog(null, e2.getMessage());
                }
            }
        });

        btAtualiza.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FilmeController filmeController = new FilmeController();
                try {
                    if (tfCodigo.getText().trim().equals("")
                            || tfTitulo.getText().trim().equals("")
                            || liGenero.isSelectionEmpty()
                            || tfProdutora.getText().trim().equals("")) {
                        JOptionPane.showMessageDialog(null, "Preencha todos os campos (Código, Título, Gênero e Produtora)");
                        return;
                    }
                    try {
                        int codigo = Integer.parseInt(tfCodigo.getText().trim());
                        String genero = liGenero.getSelectedValue();
                        String titulo = tfTitulo.getText().trim();
                        String produtora = tfProdutora.getText().trim();

                        // ATENÇÃO: garanta que alterarFilme tem assinatura compatível no seu controller.
                        JOptionPane.showMessageDialog(null,
                                filmeController.alterarFilme(codigo, titulo, genero, produtora));

                        tfCodigo.setText("");
                        tfTitulo.setText("");
                        tfProdutora.setText("");
                        lbImagem.setIcon(null);
                        liGenero.clearSelection();
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(null, "Código inválido. Digite um número inteiro.");
                        tfCodigo.requestFocus();
                    }
                } catch (Exception e2) {
                    JOptionPane.showMessageDialog(null, e2.getMessage());
                }
            }
        });

        btNovo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FilmeController filemController = new FilmeController();
                try {
                    if (tfTitulo.getText().trim().equals("") || liGenero.isSelectionEmpty()
                            || tfProdutora.getText().trim().equals("")) {
                        JOptionPane.showMessageDialog(null, "Preencha todos os campos");
                    } else {
                        String genero = liGenero.getSelectedValue();
                        JOptionPane.showMessageDialog(null, filemController.inserirFilme(
                                tfTitulo.getText().trim(), genero, tfProdutora.getText().trim()));
                        tfTitulo.setText("");
                        tfProdutora.setText("");
                        lbImagem.setIcon(null);
                        liGenero.clearSelection();
                    }
                } catch (Exception e2) {
                    JOptionPane.showMessageDialog(null, e2.getMessage());
                }
            }
        });

        btPesquisa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FilmeController filmeController = new FilmeController();
                try {
                    if (tfCodigo.getText().trim().equals("")) {
                        JOptionPane.showMessageDialog(null, "Preencha o código");
                        tfCodigo.requestFocus();
                        return;
                    }
                    try {;
                        String filme = filmeController.listarTodosFilmes();

                        Pattern pattern = Pattern.compile("Gênero: (.*)");
                        Matcher matcher = pattern.matcher(filme);
                        String genero;
                        if (matcher.find()) {
                            genero = matcher.group(1);
                        } else {
                            genero = null;
                        }
                        ImageIcon icone = new ImageIcon();
                        if (genero != null) {
                            if (genero.equals("Drama")) {
                                icone = new ImageIcon(getClass().getResource("colors/amarelo.png"));
                            } else if (genero.equals("Comédia")) {
                                icone = new ImageIcon(getClass().getResource("colors/azul.png"));
                            } else if (genero.equals("Suspense")) {
                                icone = new ImageIcon(getClass().getResource("colors/branco.png"));
                            } else if (genero.equals("Ficção")) {
                                icone = new ImageIcon(getClass().getResource("colors/vermelho.png"));
                            } else {
                                icone = null;
                            }
                        }
                        JOptionPane.showMessageDialog(null, filme, "Filme", JOptionPane.INFORMATION_MESSAGE, icone);

                        tfCodigo.setText("");
                        tfTitulo.setText("");
                        tfProdutora.setText("");
                        lbImagem.setIcon(null);
                        liGenero.clearSelection();
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(null, "Código inválido. Digite apenas números.");
                        tfCodigo.requestFocus();
                    }
                } catch (Exception e2) {
                    JOptionPane.showMessageDialog(null, e2.getMessage());
                }
            }
        });
    }
}
