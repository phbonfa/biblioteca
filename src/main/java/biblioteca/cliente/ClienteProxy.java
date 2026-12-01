package biblioteca.cliente;

import java.util.List;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.dados.BD;

public class ClienteProxy implements ICliente {

    private Cliente clienteReal;
    private Integer matricula;

    public ClienteProxy(Integer matricula) {
        this.matricula = matricula;
    }

    private Cliente carregarCliente() {
        if (this.clienteReal == null) {
            Cliente encontrado = BD.getInstance().getCliente(this.matricula);
            if (encontrado == null) {
                throw new IllegalArgumentException("Cliente não encontrado");
            }
            this.clienteReal = encontrado;
        }
        return this.clienteReal;
    }

    public boolean isCarregado() {
        return this.clienteReal != null;
    }

    @Override
    public List<String> obterDadosPublicos() {
        return carregarCliente().obterDadosPublicos();
    }

    @Override
    public List<Float> obterHistoricoFinanceiro(Bibliotecario bibliotecario) {
        if (bibliotecario == null || bibliotecario.getRegistro() <= 0) {
            throw new IllegalArgumentException("Bibliotecário não autorizado");
        }
        return carregarCliente().obterHistoricoFinanceiro(bibliotecario);
    }
}
