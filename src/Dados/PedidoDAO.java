package Dados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

   public static void inserir(Pedido p) {
       String sql = "INSERT INTO pedido (produto, prazo, local) VALUES (?, ?, ?)";
       try (Connection con = Conexao.get();
            PreparedStatement ps = con.prepareStatement(sql)) {

           // Produto
           ps.setString(1, p.getProduto());

           // Prazo: converte de String "dd/MM/yyyy" para java.sql.Date
           SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
           java.util.Date utilDate = sdf.parse(p.getPrazo());
           java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
           ps.setDate(2, sqlDate);

           // Local
           ps.setString(3, p.getLocal());

           ps.executeUpdate();
       } catch (Exception e) {
           throw new RuntimeException("Erro ao inserir pedido: " + e.getMessage(), e);
       }
   }
   // === LISTAR ===
    public static List<Pedido> listar() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedido";

        try (Connection con = Conexao.get();
             PreparedStatement ps = con.prepareStatement(sql);
             var rs = ps.executeQuery()) {

            while (rs.next()) {
                Pedido p = new Pedido(
                    rs.getString("produto"),
                    rs.getString("prazo"),
                    rs.getString("local")
                );
                lista.add(p);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }
    public static void excluirPorProduto(String produto) {
    String sql = "DELETE FROM pedido WHERE produto = ?";

    try (Connection con = Conexao.get();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, produto);
        ps.executeUpdate();

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}

}
