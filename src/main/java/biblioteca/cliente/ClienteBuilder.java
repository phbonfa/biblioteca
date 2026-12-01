package biblioteca.cliente;

public class ClienteBuilder {

    private Cliente cliente;

    public ClienteBuilder() {
        this.cliente = new Cliente();
    }

    public ClienteBuilder setMatricula(int matricula) {
        this.cliente.setMatricula(matricula);
        return this;
    }

    public ClienteBuilder setNome(String nome) {
        this.cliente.setNome(nome);
        return this;
    }

    public ClienteBuilder setEmail(String email) {
        this.cliente.setEmail(email);
        return this;
    }

    public ClienteBuilder setSaldoDevedor(Float saldoDevedor) {
        this.cliente.setSaldoDevedor(saldoDevedor);
        return this;
    }

    public ClienteBuilder setTotalGasto(Float totalGasto) {
        this.cliente.setTotalGasto(totalGasto);
        return this;
    }

    public Cliente build() {
        if (this.cliente.getMatricula() <= 0) {
            throw new IllegalArgumentException("Matrícula inválida");
        }
        if (this.cliente.getNome() == null || this.cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome obrigatório");
        }
        if (this.cliente.getEmail() == null || !this.cliente.getEmail().contains("@")) {
            throw new IllegalArgumentException("E-mail inválido");
        }
        return this.cliente;
    }
}
