package br.com.wuzuy;

import java.util.List;

public class TaskService {
    private final TaskRepository repository = new TaskRepository();

    public List<Task> listarTodas() {
        return repository.findAll();
    }

    public void criarTarefa(Task task) {

        // Validação
        if (task.getTitle() == null || task.getTitle().length() < 3) {
            // Se a regra estiver quebrada, lança erro
            throw new IllegalArgumentException("O título deve ter pelo menos 3 caracteres.");
        }

        repository.save(task);
    }
}