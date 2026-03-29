/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package telas;

/**
 *
 * @author Telles
 */
import java.sql.Connection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import gestaomood.DAO;
import java.sql.SQLException;


public class listagem extends JFrame {

    JTable tabela;
    DefaultTableModel modelo;

    public listagem() {
        setTitle("Listagem");
        setSize(500, 300);

        modelo = new DefaultTableModel();
        tabela = new JTable(modelo);

        add(new JScrollPane(tabela));
    }

 public void carregarLista(String tipo) {
    modelo.setRowCount(0);
    modelo.setColumnCount(0);

    DAO dao = new DAO();
    Connection conn = dao.conexaoDB();

    try {

        switch (tipo) {

            case "produto" -> {
                modelo.setColumnIdentifiers(new String[]{
                    "Id", "categoria", "cor", "preço", "marca", "SKU", "quantidade", "id colecao", "id fornecedor"
                });

                String sql = "SELECT * FROM produto";
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("Id_produto"),
                        rs.getString("categoria"),
                        rs.getString("cor"),
                        rs.getDouble("preco"),
                        rs.getString("marca"),
                        rs.getString("SKU"),
                        rs.getInt("quantidade_em_estoque"),
                        rs.getInt("id_colecao"),
                        rs.getInt("id_fornecedor")
                    });
                }
            }

            case "colecoes" -> {
                modelo.setColumnIdentifiers(new String[]{
                    "ID", "Nome", "Tema", "Temporada", "Data de Lançamento", "Id Fornecedor"
                });

                String sql = "SELECT * FROM colecoes";
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("id_colecao"),
                        rs.getString("nome_colecao"),
                        rs.getString("tema"),
                        rs.getString("temporada"),
                        rs.getDate("data_lancamento"),
                        rs.getInt("fornecedor_id")
                    });
                }
            }

            case "fornecedores" -> {
                modelo.setColumnIdentifiers(new String[]{
                    "ID", "Nome Fornecedor", "CNPJ", "Telefone", "Email"
                });

                String sql = "SELECT * FROM fornecedores";
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("id_fornecedor"),
                        rs.getString("nome_fornecedor"),
                        rs.getString("cnpj"),
                        rs.getString("telefone"),
                        rs.getString("email")
                    });
                }
            }

        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao carregar lista: " + e.getMessage());
    }
 }
}