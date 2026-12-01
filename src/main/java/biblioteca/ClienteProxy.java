package biblioteca;

import java.util.List;

public class ClienteProxy implements ICliente {

    private Cliente clienteReal;
    private Integer matricula;

    public ClienteProxy(Integer matricula) {
        this.matricula = matricula;
    }

    @Override
    public List<String> obterDadosPublicos() {
        if (this.clienteReal == null) {
            this.clienteReal = new Cliente(this.matricula);
        }
        return this.clienteReal.obterDadosPublicos();
    }

    @Override
    public List<Float> obterHistoricoFinanceiro(Bibliotecario bibliotecario) {
        if (bibliotecario == null) {
            throw new IllegalArgumentException("Bibliotecário não autorizado");
        }
        if (this.clienteReal == null) {
            this.clienteReal = new Cliente(this.matricula);
        }
        return this.clienteReal.obterHistoricoFinanceiro(bibliotecario);
    }
}
