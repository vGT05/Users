package Classes.Repositorios;
import Classes.Entidades.Usuario;

import java.sql.*;
import java.util.*;

public class RepUsuario {
    //Campos
    private Connection conexao;

    public RepUsuario(String url) throws SQLException{
        conexao = DriverManager.getConnection(url);
        criarTabela();
    }

    /// Método para criar uma tabela no banco caso ela não exista.
    /// @throws SQLException
    public void criarTabela() throws SQLException{
        String consulta = "" +
                "create table if not exists Usuarios(" +
                "Id integer primary key," +
                "Nome text not null," +
                "Email text not null," +
                "Senha text not null," +
                "Pefil text not null," +
                "Status integer not null" +
                ")";
        Statement sql = conexao.createStatement();
        sql.execute(consulta);
    }

    public void fecharConexao() throws SQLException{
        if (conexao != null & !conexao.isClosed()){
            conexao.close();
        }
    }

    private int pesquisarLastID() throws SQLException{
        String query = "select max(Id) from Usuarios";
        Statement consulta = conexao.createStatement();
        ResultSet resultado = consulta.executeQuery(query);
        return resultado.getInt(1);
    }

    private Usuario montarUsuario(ResultSet resultado) throws SQLException{
        return new Usuario(
                resultado.getInt(1),
                resultado.getString(2),
                resultado.getString(3),
                resultado.getString(4),
                resultado.getString(5),
                resultado.getInt("Status") == 1
        );
    }

    private Usuario consultarEmail(String email)throws SQLException{
        String query = "select * from Usuarios where Email like ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, email);
        ResultSet resultado = sql.executeQuery();
        if (resultado.next()) {
            Usuario qualquer = new Usuario(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getString(3),
                    resultado.getString(4),
                    resultado.getString(5),
                    resultado.getInt("Status") == 1 );
            return qualquer;
        }
        return null;
    }

    //Create -----------------------------------------------------------
    public boolean cadastrarUsuario(Usuario usuario)throws SQLException{
        if (consultarEmail(usuario.getEmail()) != null){
            IO.println("Esse e-mail já existe!");
            return false; // email ja cadastrado
        }

        int novoId = pesquisarLastID() + 1;
        String query = "insert into Usuarios (Id, Nome, Email, Senha, Pefil, Status) values (?, ?, ?, ?, ?, ?)";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setInt(1, novoId);
        sql.setString(2, usuario.getNome());
        sql.setString(3, usuario.getEmail());
        sql.setString(4, usuario.getSenha());
        sql.setString(5, usuario.getPerfil());
        sql.setInt(6,usuario.isStatus() ? 1 : 0);
        sql.executeUpdate();
        return true;
    }

    //Read -------------------------------------------------------------
    // 1 - ID
    public Usuario consultarUserID(int id) throws SQLException{
        String query = "select * from Usuarios where Id = ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setInt(1, id);
        ResultSet resultado = sql.executeQuery();
        Usuario qualquer = new Usuario(
                resultado.getInt(1),
                resultado.getString(2),
                resultado.getString(3),
                resultado.getString(4),
                resultado.getString(5),
                resultado.getInt("Status") == 1
        );
        return qualquer;
    }

    // 2 - E-mail exato
    public Usuario consultarPorEmail(String email) throws SQLException{
        String query = "select * from Usuarios where Email like ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, email);
        ResultSet resultado = sql.executeQuery();
        if (resultado.next()){
            return montarUsuario(resultado);
        }
        IO.println("Conta não encontrada");
        return null;
    }

    // 3 - Login | Autenticação
    public Usuario autenticar(String email, String senha) throws SQLException{
        String query = "select * from Usuarios where Email like ? and Senha like ? and Status = 1";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, email);
        sql.setString(2, senha);
        ResultSet resultado = sql.executeQuery();
        if (resultado.next()){
            return montarUsuario(resultado);
        }
        return null;
    }

    // 4 - Busca parcial por nome
    public List<Usuario> consultarPorNome(String nome) throws SQLException{
        List<Usuario> lista = new ArrayList<>();
        String query = "select * from Usuarios where Nome like ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, "%" + nome + "%");
        ResultSet resultado = sql.executeQuery();
        while (resultado.next()){
            lista.add(montarUsuario(resultado));
        }
        return lista;
    }

    // 5 - Listar por perfil
    public List<Usuario> listarPorPerfil(String perfil) throws SQLException{
        List<Usuario> lista = new ArrayList<>();
        String query = "select * from Usuarios where Pefil like ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, perfil);
        ResultSet resultado = sql.executeQuery();
        while (resultado.next()){
            lista.add(montarUsuario(resultado));
        }
        return lista;
    }

    //Update -----------------------------------------------------------
    // 1 - Nome e perfil
    public void atualizarDados(int Id, String novoNome, String novoPerfil)throws SQLException{
        String query = "update Usuarios set Nome = ?, Pefil = ? where Id = ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, novoNome);
        sql.setString(2, novoPerfil);
        sql.setInt(3,Id);
        sql.executeUpdate();
    }

    // 2 - Alterar senha
    public void alterarSenha(int id, String novaSenha) throws SQLException{
        String query = "update Usuarios set Senha = ? where Id = ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, novaSenha);
        sql.setInt(2, id);
        sql.executeUpdate();
    }

    // 3 - Ativar ou desativar uma conta
    public void alterarStatus(int id, boolean ativo) throws SQLException{
        String query = "update Usuarios set Status = ? where Id = ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setInt(1, ativo ? 1 : 0);
        sql.setInt(2,id);
        sql.executeUpdate();
    }

    //Delete -----------------------------------------------------------
    public void deletarConta(int id)throws SQLException{
        String query = "delete from Usuarios where ID like ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setInt(1, id);
        sql.executeUpdate();
    }
}
