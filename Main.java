import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Chamado> chamados = new ArrayList<>();
        List<Usuario> usuarios = new ArrayList<>();
        List<Admin> admins = new ArrayList<>();

        // exemplos iniciais simples
        Usuario u1 = new Usuario("Gustavo", 2000f, 12983);
        Usuario u2 = new Usuario("Ana", 1800f, 12984);
        usuarios.add(u1);
        usuarios.add(u2);

        Admin a1 = new Admin("Jorge", 3000f, 23948, 50f); // comissaoPorChamado = 50 (valor simples)
        admins.add(a1);

        Scanner sc = new Scanner(System.in);
        int opc = -1;

        while (opc != 0) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Listar usuários");
            System.out.println("2 - Listar admins");
            System.out.println("3 - Usuário abre chamado");
            System.out.println("4 - Listar chamados");
            System.out.println("5 - Atribuir chamado a admin");
            System.out.println("6 - Fechar chamado");
            System.out.println("7 - Mostrar dados de admin");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                opc = -1;
            }

            switch (opc) {
                case 1:
                    System.out.println("-- Usuários cadastrados --");
                    for (int i = 0; i < usuarios.size(); i++) {
                        Usuario uu = usuarios.get(i);
                        System.out.println(i + " - " + uu.getNome() + " (Mat: " + uu.getMatricula() + ")");
                    }
                    break;
                case 2:
                    System.out.println("-- Admins cadastrados --");
                    for (int i = 0; i < admins.size(); i++) {
                        Admin aa = admins.get(i);
                        System.out.println(i + " - " + aa.getNome() + " (Mat: " + aa.getMatricula() + ")");
                    }
                    break;
                case 3:
                    System.out.println("-- Abrir chamado --");
                    System.out.print("Indice do usuário (ex: 0): ");
                    int idxU = Integer.parseInt(sc.nextLine());
                    if (idxU < 0 || idxU >= usuarios.size()) {
                        System.out.println("Usuário inválido.");
                    } else {
                        System.out.print("Descrição do chamado: ");
                        String desc = sc.nextLine();
                        usuarios.get(idxU).abrirChamado(desc, chamados);
                    }
                    break;
                case 4:
                    System.out.println("-- Chamados --");
                    if (chamados.isEmpty()) {
                        System.out.println("Nenhum chamado.");
                    } else {
                        for (Chamado c : chamados) {
                            c.mostrarResumo();
                            System.out.println("-------------------");
                        }
                    }
                    break;
                case 5:
                    System.out.println("-- Atribuir chamado --");
                    System.out.print("Indice do chamado (ID): ");
                    int idEscolhido = Integer.parseInt(sc.nextLine());
                    Chamado escolhido = null;
                    for (Chamado c : chamados) {
                        if (c.getId() == idEscolhido) {
                            escolhido = c;
                            break;
                        }
                    }
                    if (escolhido == null) {
                        System.out.println("Chamado não encontrado.");
                        break;
                    }
                    System.out.print("Indice do admin (ex: 0): ");
                    int idxA = Integer.parseInt(sc.nextLine());
                    if (idxA < 0 || idxA >= admins.size()) {
                        System.out.println("Admin inválido.");
                    } else {
                        admins.get(idxA).receberChamado(escolhido);
                    }
                    break;
                case 6:
                    System.out.println("-- Fechar chamado --");
                    System.out.print("ID do chamado: ");
                    int idFechar = Integer.parseInt(sc.nextLine());
                    Chamado chFechar = null;
                    for (Chamado c : chamados) {
                        if (c.getId() == idFechar) {
                            chFechar = c;
                            break;
                        }
                    }
                    if (chFechar != null) {
                        chFechar.fechar();
                        System.out.println("Chamado fechado.");
                    } else {
                        System.out.println("Chamado não encontrado.");
                    }
                    break;
                case 7:
                    System.out.print("Indice do admin (ex: 0): ");
                    int idxAdm = Integer.parseInt(sc.nextLine());
                    if (idxAdm < 0 || idxAdm >= admins.size()) {
                        System.out.println("Admin inválido.");
                    } else {
                        admins.get(idxAdm).mostrarDados();
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}
