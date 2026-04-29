import factory.FabricaDeViolaos;
import model.Violao;

import java.util.Scanner;

public class MainProfunda {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   PADRAO PROTOTYPE - CLONAGEM PROFUNDA (DEEP)    ║");
        System.out.println("╚══════════════════════════════════════════════════╝");

        FabricaDeViolaos fabrica = FabricaDeViolaos.getInstancia();
        fabrica.exibirMenu();

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEscolha o tipo de violao (1-9): ");
        String opcao = scanner.nextLine().trim();

        System.out.println("\n>> Clonando violao (clonagem PROFUNDA)...");
        Violao original = fabrica.clonarProfundo(opcao);
        Violao clone    = fabrica.clonarProfundo(opcao);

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
        System.out.println("[ORIGINAL] <- deve permanecer intacto");
        original.exibirInfo();
        System.out.println("[CLONE]");
        clone.exibirInfo();

        System.out.println(">> CONCLUSAO DA CLONAGEM PROFUNDA:");
        System.out.println("   A lista 'caracteristicas' foi copiada com novos objetos.");
        System.out.println("   Ao modificar o clone, o ORIGINAL permaneceu INTACTO!");
        System.out.println("   Cada objeto possui sua propria lista na memoria (hashcodes distintos).");

        boolean mesmaReferencia = original.getCaracteristicas() == clone.getCaracteristicas();
        System.out.println("\n   Mesma referencia de lista? " + mesmaReferencia);

        scanner.close();
    }
}
