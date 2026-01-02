package Telas;

import Dados.AtendenteDAO;
import Dados.ClienteDAO;
import Dados.FornecedorDAO;
import Dados.PedidoDAO;
import Dados.ProdutoDAO;
import Dados.Usuario;
import Dados.UsuarioDAO;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;



public class TelaMenu extends javax.swing.JFrame {

    private Usuario usuario;
    private String listagemAtual;

   public TelaMenu(Usuario usuario) {
    initComponents();
    this.usuario = usuario;

    if (this.usuario == null) {
        JOptionPane.showMessageDialog(this, "Usuário inválido");
        dispose();
        return;
    }

    telaPronta = false;   //  bloqueia eventos
    aplicarPermissoes();
    telaPronta = true;    // libera eventos

    this.pack();
    this.setLocationRelativeTo(null);
}

    
    private boolean telaPronta = false;


  private void aplicarPermissoes() {

    String tipo = usuario.getTipo().trim().toUpperCase();

    jComboBox4.removeAllItems(); // Cadastro
    jComboBox3.removeAllItems(); // Listagem

    if (tipo.equals("GERENTE")) {

        jComboBox4.addItem("Atendentes");
        jComboBox4.addItem("Fornecedores");
        jComboBox4.addItem("Produtos");
        jComboBox4.addItem("Clientes");
        jComboBox4.addItem("Pedidos");

        jComboBox3.addItem("Atendentes");
        jComboBox3.addItem("Fornecedores");
        jComboBox3.addItem("Produtos");
        jComboBox3.addItem("Clientes");
        jComboBox3.addItem("Pedidos");

        jButton3.setEnabled(true); // Excluir liberado

    } else if (tipo.equals("ATENDENTE")) {

        jComboBox4.addItem("Produtos");
        jComboBox4.addItem("Clientes");
        jComboBox4.addItem("Pedidos");

        jComboBox3.addItem("Produtos");
        jComboBox3.addItem("Clientes");
        jComboBox3.addItem("Pedidos");

        jButton3.setEnabled(false); // Não pode excluir

    } else if (tipo.equals("FINANCEIRO")) {

        jComboBox4.addItem("Fornecedores");

        jComboBox3.addItem("Fornecedores");

        jButton3.setEnabled(false); // Não pode excluir
    }
}



    
     // ================== LISTAR CLIENTES ==================
    private void listarClientes() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Nome", "CPF", "Email", "Telefone"}, 0
        );
        jTable1.setModel(model);

        List<Dados.Cliente> lista = ClienteDAO.listar();

        for (Dados.Cliente c : lista) {
            model.addRow(new Object[]{
                c.getNome(),
                c.getCpf(),
                c.getEmail(),
                c.getTelefone()
            });
        }
    }

    // ================== LISTAR ATENDENTES ==================
   private void listarAtendentes() {
    DefaultTableModel model = new DefaultTableModel(
            new String[]{"Nome", "CPF", "Cargo", "Turno", "Salário"}, 0
    );
    jTable1.setModel(model);

    List<Dados.Atendente> lista = AtendenteDAO.listar();

    for (Dados.Atendente a : lista) {
        model.addRow(new Object[]{
            a.getNome(),
            a.getCpf(),
            a.getCargo(),
            a.getTurno(),
            a.getSalario()
        });
    }
}

   private void listarProdutos() {
    DefaultTableModel model = new DefaultTableModel(
            new String[]{"Nome", "Categoria", "Preço", "Estoque"}, 0
    );
    jTable1.setModel(model);

    List<Dados.Produto> lista = ProdutoDAO.listar();

    for (Dados.Produto p : lista) {
        model.addRow(new Object[]{
            p.getNome(),
            p.getCategoria(),
            p.getPreco(),
            p.getEstoque()
        });
    }
}

   private void listarFornecedores() {
    DefaultTableModel model = new DefaultTableModel(
            new String[]{"Nome", "CNPJ", "Cidade", "Estado", "Email", "Telefone"}, 0
    );
    jTable1.setModel(model);

    List<Dados.Fornecedor> lista = FornecedorDAO.listar();

    for (Dados.Fornecedor f : lista) {
        model.addRow(new Object[]{
            f.getNome(),
            f.getCnpj(),
            f.getCidade(),
            f.getEstado(),
            f.getEmail(),
            f.getTelefone()
        });
    }
}

  private void listarPedidos() {
    DefaultTableModel model = new DefaultTableModel(
            new String[]{"Produto", "Prazo", "Local"}, 0
    );
    jTable1.setModel(model);

    List<Dados.Pedido> lista = PedidoDAO.listar();

    for (Dados.Pedido p : lista) {
        model.addRow(new Object[]{
            p.getProduto(),
            p.getPrazo(),
            p.getLocal()
        });
    }
}

    @SuppressWarnings("unchecked")
     
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jComboBox3 = new javax.swing.JComboBox<>();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(916, 646));

        jPanel2.setBackground(new java.awt.Color(51, 204, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 32)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Selecione uma opção para ter acesso aos registros");

        jComboBox3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Fornecedores", "Clientes", "Produtos", "Atendentes", "Pedidos" }));
        jComboBox3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox3ActionPerformed(evt);
            }
        });

        jComboBox4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Fornecedores", "Clientes", "Produtos", "Atendentes", "Pedidos" }));
        jComboBox4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox4ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Listagens:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Cadastrar:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(150, 150, 150)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(175, 175, 175))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(276, 276, 276)
                        .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(232, 232, 232))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nome", "CNPJ", "Cidade", "Estado", "E-mail", "Telefone"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton2.setBackground(new java.awt.Color(71, 180, 57));
        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Sair");
        jButton2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(71, 180, 57));
        jButton3.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Excluir");
        jButton3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 825, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(101, 101, 101)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(93, 93, 93))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addGap(38, 38, 38))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox4ActionPerformed
    // Bloqueia evento enquanto a tela ainda está sendo montada
    if (!telaPronta) return;

    if (jComboBox4.getSelectedItem() == null) return;

    String opcao = jComboBox4.getSelectedItem().toString();

    switch (opcao) {
        case "Atendentes":
            new TelaCadastroAtendente(this, usuario).setVisible(true);
            break;

        case "Clientes":
            new TelaCadastroCliente(this, usuario).setVisible(true);
            break;

        case "Fornecedores":
            new TelaCadastroFornecedor(this, usuario).setVisible(true);
            break;

        case "Produtos":
            new TelaCadastroProduto(this, usuario).setVisible(true);
            break;

        case "Pedidos":
            new TelaCadastroPedido(this, usuario).setVisible(true);
            break;
    }
    }//GEN-LAST:event_jComboBox4ActionPerformed

    
    private void jComboBox3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox3ActionPerformed
         if (!telaPronta) return;
    if (jComboBox3.getSelectedItem() == null) return;

    listagemAtual = jComboBox3.getSelectedItem().toString(); // ✅ usa a variável da classe

    switch (listagemAtual) {
        case "Clientes":
            listarClientes();
            break;

        case "Atendentes":
            listarAtendentes();
            break;

        case "Fornecedores":
            listarFornecedores();
            break;

        case "Produtos":
            listarProdutos();
            break;

        case "Pedidos":
            listarPedidos();
            break;
    }

    }//GEN-LAST:event_jComboBox3ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
          if (usuario == null) {
        JOptionPane.showMessageDialog(this, "Usuário inválido.");
        return;
    }

    if (listagemAtual == null) {
        JOptionPane.showMessageDialog(this, "Selecione uma listagem antes de excluir.");
        return;
    }

    String tipo = usuario.getTipo().trim().toUpperCase();

    // ===== CONTROLE DE PERMISSÕES =====
    if (!tipo.equals("GERENTE")) {

        switch (listagemAtual) {

            case "Clientes":
            case "Produtos":
            case "Pedidos":
                if (!tipo.equals("ATENDENTE")) {
                    JOptionPane.showMessageDialog(this, "Você não tem permissão para excluir " + listagemAtual + ".");
                    return;
                }
                break;

            case "Fornecedores":
                if (!tipo.equals("FINANCEIRO")) {
                    JOptionPane.showMessageDialog(this, "Você não tem permissão para excluir fornecedores.");
                    return;
                }
                break;

            case "Atendentes":
                JOptionPane.showMessageDialog(this, "Somente o gerente pode excluir atendentes.");
                return;
        }
    }

    // ===== VERIFICA SE HÁ LINHA SELECIONADA =====
    int linha = jTable1.getSelectedRow();

    if (linha == -1) {
        JOptionPane.showMessageDialog(this, "Selecione um registro para excluir.");
        return;
    }

    // ===== EXCLUSÃO =====
    try {
        switch (listagemAtual) {
            case "Clientes":
                String cpf = jTable1.getValueAt(linha, 1).toString();
                ClienteDAO.excluirPorCpf(cpf);
                listarClientes();
                break;

            case "Atendentes":
                String cpfAtendente = jTable1.getValueAt(linha, 1).toString();
                AtendenteDAO.excluirPorCpf(cpfAtendente);
                listarAtendentes();
                break;

            case "Fornecedores":
                String cnpj = jTable1.getValueAt(linha, 1).toString();
                FornecedorDAO.excluirPorCnpj(cnpj);
                listarFornecedores();
                break;

            case "Produtos":
                String nomeProduto = jTable1.getValueAt(linha, 0).toString();
                ProdutoDAO.excluirPorNome(nomeProduto);
                listarProdutos();
                break;

            case "Pedidos":
                String produtoPedido = jTable1.getValueAt(linha, 0).toString();
                PedidoDAO.excluirPorProduto(produtoPedido);
                listarPedidos();
                break;
        }

        JOptionPane.showMessageDialog(this, "Registro excluído com sucesso!");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage());
    }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
          new TelaLogin().setVisible(true);
        this.dispose(); 
    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
