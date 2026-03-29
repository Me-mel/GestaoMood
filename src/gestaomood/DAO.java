/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestaomood;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Telles
 */
public class DAO {

    public Connection conexaoDB() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gestaomood",
                "root",
                "123456"
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean login(String usuario, String senha) {
       String sql = "SELECT * FROM usuarios WHERE email = ? AND senha = ?";

        try {
            Connection conn = conexaoDB();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, usuario);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

public void cadastrarCliente(cliente c) {

    String sql = "INSERT INTO cliente (nome_cliente, email, CPF, telefone_para_contato, endereco) VALUES (?, ?, ?, ?, ?)";

    try {
        Connection conn = conexaoDB();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, c.getNomeC());
        stmt.setString(2, c.getEmailc());
        stmt.setString(3, c.getCPF());
        stmt.setString(4, c.getTelefonec());
        stmt.setString(5, c.getEndereco());

        stmt.executeUpdate();

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
}

 public void registrarVenda(vendas v) {

    String sql = "INSERT INTO vendas (data_venda, valor_total, forma_de_pagamento, id_cliente, id_funcionario) VALUES (?, ?, ?, ?, ?)";

    try {
        Connection conn = conexaoDB();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setDate(1, java.sql.Date.valueOf(v.getDataV()));
        stmt.setBigDecimal(2, v.getValorT());
        stmt.setString(3, v.getPagamento());
        stmt.setInt(4, v.getIdCliente());
        stmt.setInt(5, v.getIdFuncionario());

        stmt.executeUpdate();

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
}
}