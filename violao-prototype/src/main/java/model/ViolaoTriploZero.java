package model;

public class ViolaoTriploZero extends Violao {

    public ViolaoTriploZero() {
        super("Violao Triplo Zero (Parlor)", "Nylon", 6, "Acustico", "Intermediario");
        caracteristicas.add("Categoria Parlor - tamanho intermediario");
        caracteristicas.add("Timbre mais peculiar e distinto");
        caracteristicas.add("Maior que o Duplo Zero e menor que modelos padrao");
        caracteristicas.add("Bom equilibrio entre portabilidade e qualidade sonora");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO TRIPLO ZERO (PARLOR) =====");
        imprimirDados();
    }
}
