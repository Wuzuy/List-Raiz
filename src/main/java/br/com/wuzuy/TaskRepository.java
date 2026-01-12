package br.com.wuzuy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    // save method
    public void save(Task task) {
        String sql = "INSERT INTO tasks (title) VALUES (?)";

        // Try-with-resources: Fecha a conexão automaticamente no final
        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Troca o primeiro '?' pelo título da tarefa
            stmt.setString(1, task.getTitle());

            // Executa o comando
            stmt.execute();

            } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar a tarefa: " + e);

        }
    }

    public List<Task> findAll() {
        String sql = "SELECT id, title FROM tasks";
        List<Task> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

                //Enquanto tiver linhas na tabela, percorra...
                while (rs.next()) {
                    // Pega os dados das colunas
                    int id = rs.getInt("id");
                    String title = rs.getString("title");

                    // Cria o objeto e adiciona na lista de retorno
                    lista.add(new Task(id, title));
                }
            } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar tarefas: " + ex);
        }

        return lista;
    }
}