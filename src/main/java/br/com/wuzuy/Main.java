package br.com.wuzuy;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;

public class Main {
    public static void main(String[] args) throws Exception {
        // Instanciar o servidor na porta 8080
        Server server = new Server(8080);

        // Definir a pasta padrão para localhost:8080/
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);

        // Definir a página de status do servidor para localhost:8000/status/
        context.addServlet(new ServletHolder(new TestServlet()), "/status");

        // Definir página de status para tasks
        context.addServlet(new ServletHolder(new TaskServlet()), "/tasks");

        // Inicia o servidor
        server.start();
        // Permanece ativo no cmd
        server.join();
    }
}