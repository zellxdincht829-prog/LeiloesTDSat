/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
   public void cadastrarProduto(ProdutosDTO produto) {

    try {
        conn = new conectaDAO().connectDB();

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        prep = conn.prepareStatement(sql);

        prep.setString(1, produto.getNome());
        prep.setInt(2, produto.getValor());
        prep.setString(3, produto.getStatus());

        prep.executeUpdate();

        JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");

        conn.close();

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null, "Erro ao cadastrar produto: " + erro.getMessage());
    }
}
    
   public ArrayList<ProdutosDTO> listarProdutos() {

    try {
        conn = new conectaDAO().connectDB();

        String sql = "SELECT * FROM produtos";

        prep = conn.prepareStatement(sql);

        resultset = prep.executeQuery();

        listagem.clear();

        while (resultset.next()) {

            ProdutosDTO produto = new ProdutosDTO();

            produto.setId(resultset.getInt("id"));
            produto.setNome(resultset.getString("nome"));
            produto.setValor(resultset.getInt("valor"));
            produto.setStatus(resultset.getString("status"));

            listagem.add(produto);
        }

        conn.close();

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos: " + erro.getMessage());
    }

    return listagem;
}
    public void venderProduto(Integer id) {

    try {
        conn = new conectaDAO().connectDB();

        String sql = "UPDATE produtos SET status = ? WHERE id = ? AND status = ?";

        prep = conn.prepareStatement(sql);

        prep.setString(1, "Vendido");
        prep.setInt(2, id);
        prep.setString(3, "A Venda");

        int resultado = prep.executeUpdate();

      if (resultado > 0) {
    JOptionPane.showMessageDialog(null,
            "Produto vendido com sucesso!");
}   else {
    JOptionPane.showMessageDialog(null,
            "Produto não encontrado ou já vendido!");
}

        conn.close();

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null,
                "Erro ao vender produto: " + erro.getMessage());
    }
}     public ArrayList<ProdutosDTO> listarProdutosVendidos() {

       ArrayList<ProdutosDTO> produtosVendidos = new ArrayList<>();

        String sql = "SELECT * FROM produtos WHERE status = ?";

         try (Connection conexao = new conectaDAO().connectDB();
         PreparedStatement comando = conexao.prepareStatement(sql)) {

        comando.setString(1, "Vendido");

        try (ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                ProdutosDTO produto = new ProdutosDTO();

                produto.setId(resultado.getInt("id"));
                produto.setNome(resultado.getString("nome"));
                produto.setValor(resultado.getInt("valor"));
                produto.setStatus(resultado.getString("status"));

                produtosVendidos.add(produto);
            }
        }

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos vendidos: " + erro.getMessage());
    }

    return produtosVendidos;
}
      }

    
        
