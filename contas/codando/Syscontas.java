package codando;

import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


public class Syscontas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Conta> listaContas = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Adicionar Conta");
            System.out.println("2. Listar Contas");
            System.out.println("3. Total a PAGAR");
            System.out.println("4. Total a RECEBER");
            System.out.println("5. Totais PENDENTES");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao;
            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Opção inválida! Tente novamente.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    double valor = 0;
                    while (true) {
                        try {
                            System.out.print("Valor: ");
                            valor = Double.parseDouble(sc.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Valor inválido! Use ponto para decimais.");
                        }
                    }

                    LocalDate dataVencimento = null;
                    while (true) {
                        try {
                            System.out.print("Data de vencimento (formato AAAA-MM-DD): ");
                            dataVencimento = LocalDate.parse(sc.nextLine(), formatter);
                            break;
                        } catch (DateTimeParseException e) {
                            System.out.println("Data inválida! Use o formato correto.");
                        }
                    }

                    String tipo;
                    while (true) {
                        System.out.print("Tipo (PAGAR/RECEBER): ");
                        tipo = sc.nextLine().toUpperCase();
                        if (tipo.equals("PAGAR") || tipo.equals("RECEBER")) break;
                        System.out.println("Tipo inválido! Digite apenas PAGAR ou RECEBER.");
                    }

                    String status;
                    while (true) {
                        System.out.print("Status (PAGO/PENDENTE): ");
                        status = sc.nextLine().toUpperCase();
                        if (status.equals("PAGO") || status.equals("PENDENTE")) break;
                        System.out.println("Status inválido! Digite apenas PAGO ou PENDENTE.");
                    }

                    Conta novaConta = new Conta(descricao, valor, dataVencimento, tipo, status);
                    listaContas.add(novaConta);
                    System.out.println("Conta adicionada com sucesso!");
                    break;

                case 2:
                    if (listaContas.isEmpty()) {
                        System.out.println("Nenhuma conta registrada.");
                    } else {
                        for (Conta c : listaContas) {
                            System.out.println("Descrição: " + c.getDescricao());
                            System.out.println("Valor: R$ " + c.getValor());
                            System.out.println("Data de Vencimento: " + c.getDataVencimento());
                            System.out.println("Tipo: " + c.getTipo());
                            System.out.println("Status: " + c.getStatus());
                            System.out.println("-----------------------");
                        }
                    }
                    break;

                case 3:
                    double totalPagar = 0;
                    for (Conta c : listaContas) {
                        if ("PAGAR".equalsIgnoreCase(c.getTipo()) && "PENDENTE".equalsIgnoreCase(c.getStatus())) {
                            totalPagar += c.getValor();
                        }
                    }
                    System.out.println("Total a PAGAR (pendentes): R$ " + totalPagar);
                    break;

                case 4:
                    double totalReceber = 0;
                    for (Conta c : listaContas) {
                        if ("RECEBER".equalsIgnoreCase(c.getTipo()) && "PENDENTE".equalsIgnoreCase(c.getStatus())) {
                            totalReceber += c.getValor();
                        }
                    }
                    System.out.println("Total a RECEBER (pendentes): R$ " + totalReceber);
                    break;

                case 5:
                    double totalPagarPend = 0;
                    double totalReceberPend = 0;
                    for (Conta c : listaContas) {
                        if ("PENDENTE".equalsIgnoreCase(c.getStatus())) {
                            if ("PAGAR".equalsIgnoreCase(c.getTipo())) {
                                totalPagarPend += c.getValor();
                            } else if ("RECEBER".equalsIgnoreCase(c.getTipo())) {
                                totalReceberPend += c.getValor();
                            }
                        }
                    }
                    double totalGeralPend = totalReceberPend - totalPagarPend;
                    System.out.println("Total a PAGAR (pendentes): R$ " + totalPagarPend);
                    System.out.println("Total a RECEBER (pendentes): R$ " + totalReceberPend);
                    System.out.println("TOTAL GERAL (pendentes): R$ " + totalGeralPend);
                    break;

                case 6:
                    System.out.println("Encerrando...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}