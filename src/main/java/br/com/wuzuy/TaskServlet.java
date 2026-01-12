package br.com.wuzuy;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class TaskServlet extends HttpServlet {

    // Simula o banco de dados na memória
    private final Gson gson = new Gson();
    private final TaskService service = new TaskService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String json = gson.toJson(service.listarTodas());

        // Coloca o JSON na resposta HTTP
        resp.getWriter().write(json);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Lê o JSON e transforma em objeto Java
        Task novaTask = gson.fromJson(req.getReader(), Task.class);

        try {
          // Tenta criar o objeto em via Service
          service.criarTarefa(novaTask);

          resp.setStatus(201);
          resp.setContentType("application/json");
          resp.getWriter().write("{\"mensagem\": \"Criado via Service\"}");

        } catch (IllegalArgumentException e) {
            resp.setStatus(400);
            resp.setContentType("application/json");
            resp.getWriter().write("{\"erro\": " + e.getMessage() + "\"}");
        }
    }
}