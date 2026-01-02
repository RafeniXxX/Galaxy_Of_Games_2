package Dados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AtendenteDAO {

    public static void inserir(Atendente a) {
        String sql = "INSERT INTO atendente (nome, cpf, cargo, turno, salario) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexao.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, a.getNome());
            ps.setString(2, a.getCpf());
            ps.setString(3, a.getCargo());
            ps.setString(4, a.getTurno());
            ps.setDouble(5, a.getSalario());

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
      // === LISTAR ===
    public static List<Atendente> listar() {
        List<Atendente> lista = new ArrayList<>();
        String sql = "SELECT * FROM atendente";

        try (Connection con = Conexao.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Atendente a = new Atendente(
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getString("cargo"),
                    rs.getString("turno"),
                    rs.getDouble("salario")
                );
                lista.add(a);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }
    public static void excluirPorCpf(String cpf) {
    String sql = "DELETE FROM atendente WHERE cpf = ?";

    try (Connection con = Conexao.get();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, cpf);
        ps.executeUpdate();

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}

    
}

