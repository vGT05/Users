import Classes.Entidades.Usuario;
import Classes.Repositorios.RepUsuario;
import java.sql.SQLException;
import java.util.*;

final String url = "jdbc:sqlite:Usuarios.sqlite";

Scanner input = new Scanner(System.in);

void main() throws SQLException {
    RepUsuario rep = new RepUsuario(url);

    String opc = "";
    while (!opc.equals("5")){
        IO.println("\n --- Plataforma para Usuários --- " +
                "\n\t 1 - Cadastrar novo usuário" +
                "\n\t 2 - Consultar/Gerenciar usuário por ID" +
                "\n\t 3 - Autenticar usuário" +
                "\n\t 4 - Relatório" +
                "\n\t 5 - Sair");
        IO.print("Escolha uma opção: ");
        opc = input.next();
        switch (opc){
            case "1":
                //Cadastrar
                cadastrar();
                break;
            case "2":
                //consultar
                consultar();
                break;
            case "3":
                //autenticar
                autenticar();
                break;
            case "4":
                //relatórios
                relatorio();
                break;
            case "5":
                IO.println("Encerrando...");
                break;
            default:
                IO.print("Opção inválida, tente novamente");
                break;
        }
    }
}
void cadastrar() throws SQLException{
    IO.println("\n --- Cadastro de usuário ---");
    IO.print("Digite o nome completo: ");
    String nome = input.next();
    IO.print("Digite o e-mail: ");
    String email = input.next();
    IO.print("Digite a senha: ");
    String senha = input.next();
    IO.print("Perfil [ 1 - ADM | 2 - Usuário] - ");
    String op = input.next();
    String perfil = op.equals("1") ? "Admin" : "User";
    Usuario novoUsuario = new Usuario(nome, email, senha, perfil);
    RepUsuario repo = new RepUsuario(url);
    boolean sucesso = repo.cadastrarUsuario(novoUsuario);
    repo.fecharConexao();
    if (sucesso){
        IO.println("\nConta cadastrada com sucesso!" +
                "\n" + novoUsuario.toString());
    }
}

void consultar() throws SQLException{
    IO.println("\n --- Consultar Usuário --- ");
    IO.print("Digite o ID: ");
    int id = input.nextInt();
    RepUsuario repo = new RepUsuario(url);
    Usuario consulta = repo.consultarUserID(id);
    repo.fecharConexao();
    if (consulta == null){
        IO.println("Usuário não encontrado");
        return;
    }
    IO.println("\n --- Dados do usuário --- " +
            "" + consulta.toString());

}

void autenticar() throws SQLException{
    IO.println("\n --- Login no Sistema --- ");
    IO.print("E-mail: ");
    String email = input.next();
    IO.print("Senha: ");
    String senha = input.next();
    RepUsuario repo = new RepUsuario(url);
    Usuario login = repo.autenticar(email, senha);
    repo.fecharConexao();
    if (login != null){
        IO.println("Login realizado com sucesso" +
                "\nBem Vindo!");
    }else{
        IO.println("Falha no login. E-mail/senha inválidos ou usuário bloqueado.");
    }
}

void relatorio() throws SQLException{
    IO.println(" --- Relatórios de usuários --- " +
            "\n\t 1 - Buscar por nome" +
            "\n\t 2 - Buscar por perfil");
    IO.print("Escolha uma opção: ");
    String opc = input.next();
    RepUsuario repo = new RepUsuario(url);
    List <Usuario> resultados;
    if (opc.equals("1")){
        //Busca por nome
        IO.print("Digite parte do nome: ");
        String nome = input.next();
        resultados = repo.consultarPorNome(nome);
    } else if (opc.equals("2")){
        //Busca por perfil
        IO.println("Qual perfil deseja listar? [1 - ADM | 2 - Usuário]");
        String pernil = input.next().equals("1") ? "Admin" : "User";
        resultados = repo.listarPorPerfil(pernil);

    } else{
        //Opção inválida
        IO.println("Opção inválida, tente novamente");
        repo.fecharConexao();
        return;
    }
    repo.fecharConexao();
    IO.println("Resultados encontrados: " + resultados.size());
    for (Usuario u : resultados){
        IO.println(u.toString());
    }
}

void gerenciamento(int id) throws SQLException{
    String escolha = "";
    while (!escolha.equals("5"));
    IO.println(" --- Gerenciar Usuário --- " +
            "\n\t 1 - Alterar nome e perfil" +
            "\n\t 2 - Redefinir senha" +
            "\n\t 3 - Ativar / Bloquear acesso" +
            "\n\t 4 - Excluir usuário" +
            "\n\t 5 - Voltar ao menu principal");
    IO.print("Escolha uma opção: ");
    escolha = input.next();
    RepUsuario repo = new RepUsuario(url);
    switch (escolha){
        case "1":
            IO.print("Novo nome: ");
            String novoNome = input.next();
            IO.print("Novo Perfil [1 - ADM | 2 - Usuário");
            String novoPerfil = input.next().equals("1") ? "Admin" : "User";
            repo.atualizarDados(id, novoNome, novoPerfil);
            IO.println("Dados atualizados com sucesso");
            break;
        case "2":
            IO.print("");
            break;
    }
}