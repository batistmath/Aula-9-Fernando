package model;

public class ViolaoZero extends Violao {

    public ViolaoZero() {
        super("Violao Zero (Parlor)", "Nylon", 6, "Acustico", "Casual");
        caracteristicas.add("Categoria Parlor - o menor dos tres tipos");
        caracteristicas.add("Estrutura compacta e confortavel");
        caracteristicas.add("Ideal para tocar por longos periodos");
        caracteristicas.add("Mais indicado para uso casual");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO ZERO (PARLOR) =====");
        imprimirDados();
    }
}
