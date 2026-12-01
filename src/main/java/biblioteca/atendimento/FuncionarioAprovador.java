package biblioteca.atendimento;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class FuncionarioAprovador {

    protected List<String> listaSolicitacoes = new ArrayList<>();
    protected Map<String, Float> politicasDesconto = new HashMap<>();
    private FuncionarioAprovador superior;

    public FuncionarioAprovador getSuperior() {
        return superior;
    }

    public void setSuperior(FuncionarioAprovador superior) {
        this.superior = superior;
    }

    public abstract String getDescricaoCargo();

    public String aprovarSolicitacao(String tipoSolicitacao) {
        if (listaSolicitacoes.contains(tipoSolicitacao)) {
            return getDescricaoCargo();
        } else {
            if (superior != null) {
                return superior.aprovarSolicitacao(tipoSolicitacao);
            } else {
                return "Sem aprovação";
            }
        }
    }

    public float obterPercentualDesconto(String tipoSolicitacao) {
        if (listaSolicitacoes.contains(tipoSolicitacao)) {
            return politicasDesconto.getOrDefault(tipoSolicitacao, 0.0f);
        } else {
            if (superior != null) {
                return superior.obterPercentualDesconto(tipoSolicitacao);
            } else {
                return 0.0f;
            }
        }
    }
}
