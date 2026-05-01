public class Cliente {
    String id, nome, email;

    Cliente(String id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public String toString() {
        return "ID: " + id + " | " + nome + " | " + email;
    }
}
