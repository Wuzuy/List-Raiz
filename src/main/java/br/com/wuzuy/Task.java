package br.com.wuzuy;


    // Criado para a informação de requisições
public class Task {
    private int id;
    private String title;

    // Serialização
    public Task() {}

    public Task(int id, String title) {
        this.id = id;
        this.title = title;


    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
