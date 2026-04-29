package model;

public class ViolaoDuploZero extends Violao {

    public ViolaoDuploZero() {
        super("Violao Duplo Zero (Parlor)", "Nylon", 6, "Acustico", "Intermediario");
        caracteristicas.add("Categoria Parlor - tamanho medio entre Zero e Triplo Zero");
        caracteristicas.add("Boa sonoridade para seu tamanho");
        caracteristicas.add("Indicado para tecnicas de fingerstyle");
        caracteristicas.add("Equilibrio entre conforto e qualidade sonora");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n===== VIOLAO DUPLO ZERO (PARLOR) =====");
        imprimirDados();
    }
}
