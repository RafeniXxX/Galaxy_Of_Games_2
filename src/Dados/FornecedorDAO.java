package Dados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {

    public static void inserir(Fornecedor f) {
        String sql = "INSERT INTO fornecedor (nome, cnpj, cidade, estado, email, telefone) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getNome());
            ps.setString(2, f.getCnpj());
            ps.setString(3, f.getCidade());
            ps.setString(4, f.getEstado());
            ps.setString(5, f.getEmail());
            ps.setString(6, f.getTelefone());

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
     // === LISTAR ===
    public static List<Fornecedor> listar() {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM fornecedor";

        try (Connection con = Conexao.get();
             PreparedStatement ps = con.prepareStatement(sql);
             var rs = ps.executeQuery()) {

            while (rs.next()) {
                Fornecedor f = new Fornecedor(
                    rs.getString("nome"),
                    rs.getString("cnpj"),
                    rs.getString("cidade"),
                    rs.getString("estado"),
                    rs.getString("email"),
                    rs.getString("telefone")
                );
                lista.add(f);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }
    public static void excluirPorCnpj(String cnpj) {
    String sql = "DELETE FROM fornecedor WHERE cnpj = ?";

    try (Connection con = Conexao.get();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, cnpj);
        ps.executeUpdate();

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}

}
