import factory.FabricaDeViolaos;
import model.Violao;

import java.util.Scanner;

public class MainRasa {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   PADRAO PROTOTYPE - CLONAGEM RASA (SHALLOW)     ║");
        System.out.println("╚══════════════════════════════════════════════════╝");

        FabricaDeViolaos fabrica = FabricaDeViolaos.getInstancia();
        fabrica.exibirMenu();

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEscolha o tipo de violao (1-9): ");
        String opcao = scanner.nextLine().trim();

        System.out.println("\n>> Clonando violao (clonagem RASA)...");
        Violao original = fabrica.clonarRaso(opcao);
        Violao clone    = fabrica.clonarRaso(opcao);

        System.out.println("\n--- ESTADO INICIAL ---");
        System.out.println("[ORIGINAL]");
        original.exibirInfo();
        System.out.println("[CLONE]");
        clone.exibirInfo();

        System.out.println("=======================================================");
        System.out.println("MODIFICANDO: adicionando caracteristica APENAS ao clone");
        System.out.println("=======================================================");
        clone.adicionarCaracteristica("*** Caracteristica adicionada SOMENTE ao clone ***");

        System.out.println("\n--- ESTADO APOS MODIFICACAO DO CLONE ---");
        System.out.println("[ORIGINAL] <- deveria estar intacto, mas...");
        original.exibirInfo();
        System.out.println("[CLONE]");
        clone.exibirInfo();

        System.out.println(">> CONCLUSAO DA CLONAGEM RASA:");
        System.out.println("   A lista 'caracteristicas' e compartilhada entre original e clone.");
        System.out.println("   Ao modificar o clone, o ORIGINAL tambem foi alterado!");
        System.out.println("   Ambos apontam para o mesmo objeto na memoria (hashcode identico).");

        boolean mesmaReferencia = original.getCaracteristicas() == clone.getCaracteristicas();
        System.out.println("\n   Mesma referencia de lista? " + mesmaReferencia);

        scanner.close();
    }
}
