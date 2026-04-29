package model;

public class ViolaoFlet extends Violao {

    public ViolaoFlet() {
        super("Violao Flet", "Nylon", 6, "Eletrico", "Profissional");
        caracteristicas.add("Caixa acustica bastante fina (flat = plano/liso)");
        caracteristicas.add("Timbre mais suave em relacao aos outros tipos");
        caracteristicas.add("Encontrado quase sempre em modelos eletricos");
        caracteristicas.add("Requer amplificacao para tocar");
        caracteristicas.add("Muito utilizado por musicos profissionais");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO FLET =====");
        imprimirDados();
    }
}
