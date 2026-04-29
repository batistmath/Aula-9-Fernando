package model;

import java.util.ArrayList;
import java.util.List;

public abstract class Violao implements Cloneable {

    protected String tipo;
    protected String tipoCorda;
    protected int numeroDeCordas;
    protected String estilo;
    protected String nivel;
    protected List<String> caracteristicas;

    public Violao(String tipo, String tipoCorda, int numeroDeCordas, String estilo, String nivel) {
        this.tipo = tipo;
        this.tipoCorda = tipoCorda;
        this.numeroDeCordas = numeroDeCordas;
        this.estilo = estilo;
        this.nivel = nivel;
        this.caracteristicas = new ArrayList<>();
    }

    // Clonagem Rasa: copia a referencia da lista (objeto mutavel compartilhado)
    public Violao clonarRaso() {
        try {
            return (Violao) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Falha na clonagem rasa.", e);
        }
    }

    // Clonagem Profunda: cria uma nova lista independente
    public Violao clonarProfundo() {
        try {
            Violao clone = (Violao) super.clone();
            clone.caracteristicas = new ArrayList<>(this.caracteristicas);
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Falha na clonagem profunda.", e);
        }
    }

    public void adicionarCaracteristica(String caracteristica) {
        this.caracteristicas.add(caracteristica);
    }

    public abstract void exibirInfo();

    public String getTipo() { return tipo; }
    public String getTipoCorda() { return tipoCorda; }
    public int getNumeroDeCordas() { return numeroDeCordas; }
    public String getEstilo() { return estilo; }
    public String getNivel() { return nivel; }
    public List<String> getCaracteristicas() { return caracteristicas; }

    protected void imprimirDados() {
        System.out.println("+-------------------------------------------------+");
        System.out.println("  Tipo        : " + tipo);
        System.out.println("  Cordas      : " + numeroDeCordas + " (" + tipoCorda + ")");
        System.out.println("  Estilo      : " + estilo);
        System.out.println("  Nivel       : " + nivel);
        System.out.println("  Caracteristicas:");
        for (String c : caracteristicas) {
            System.out.println("    -> " + c);
        }
        System.out.println("  [Referencia lista]: " + System.identityHashCode(caracteristicas));
        System.out.println("+-------------------------------------------------+");
    }
}
