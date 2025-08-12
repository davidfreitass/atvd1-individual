
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Main {
    private static List<Lanche> listaDeLanches = new ArrayList<>();
    private static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {  
        int opcao;
        do {
            System.out.println("1 - cadastrar produto\n"
                    + "2 - editar\n"
                    + "3 - excluir\n"
                    + "4 - listar\n"
                    + "5 - vender\n"
                    + "0 - sair");
            opcao = scan.nextInt();
            scan.nextLine();
            
            switch(opcao){
                case 1:
                    Lanche lanche = new Lanche();
                    System.out.println("Digite o codigo do produto: ");
                    int codigo = scan.nextInt();
                    scan.nextLine();
                    
                    lanche.setCodigo(codigo);
                    System.out.println("Digite a descricao do produto: ");
                    String descricao = scan.nextLine();
                    lanche.setDescricao(descricao);
                    System.out.println("Digite o preco do produto: ");
                    float preco = scan.nextFloat();
                    scan.nextLine();
                    
                    lanche.setPreco(preco);
                    System.out.println("Digite o caminho da imagem: ");
                    String caminhoOrigem = scan.nextLine();

                    String pastaDocumentos = System.getProperty("user.home") + File.separator + "Documents" + File.separator + "LanchesImagens" + File.separator;
                    File dir = new File(pastaDocumentos);
                    if (!dir.exists()) {
                        dir.mkdirs();
                    }

                    try {
                        Path origem = Path.of(caminhoOrigem);
                        String nomeArquivo = origem.getFileName().toString();
                        Path destino = Path.of(pastaDocumentos + nomeArquivo);

                        Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);

                        lanche.setCaminho_imagem(destino.toString());

                        System.out.println("Imagem copiada para: " + destino);
                    } catch (IOException e) {
                        System.out.println("Erro ao copiar a imagem: " + e.getMessage());
                    }

                    listaDeLanches.add(lanche);
                    break;
                case 2:
                    if (listaDeLanches.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado para editar.");
                        break;
                    }

                    for (int i = 0; i < listaDeLanches.size(); i++) {
                        Lanche l = listaDeLanches.get(i);
                        System.out.println((i + 1) + " - " + l.getDescricao() + " (Codigo: " + l.getCodigo() + ")");
                    }
                    
                    System.out.println("Escolha o numero do produto que deseja editar: ");
                    int indiceEdicao = scan.nextInt() - 1;
                    scan.nextLine();

                    if (indiceEdicao < 0 || indiceEdicao >= listaDeLanches.size()) {
                        System.out.println("Opcao invalida!");
                        break;
                    }
                    
                    Lanche lancheParaEditar = listaDeLanches.get(indiceEdicao);

                    System.out.println("Digite o novo codigo do produto: ");
                    int novo_codigo = scan.nextInt();
                    lancheParaEditar.setCodigo(novo_codigo);
                    scan.nextLine();

                    System.out.println("Digite a nova descricao do produto: ");
                    String nova_descricao = scan.nextLine();
                    lancheParaEditar.setDescricao(nova_descricao);

                    System.out.println("Digite o novo preco do produto: ");
                    float novo_preco = scan.nextFloat();
                    lancheParaEditar.setPreco(novo_preco);
                    scan.nextLine();

                    System.out.println("Produto atualizado com sucesso!");
                    break;
                case 3:
                    if (listaDeLanches.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado para excluir.");
                        break;
                    }
                    for (int i = 0; i < listaDeLanches.size(); i++) {
                        Lanche l = listaDeLanches.get(i);
                        System.out.println((i + 1) + " - " + l.getDescricao() + " (Codigo: " + l.getCodigo() + ")");
                    }
                    System.out.println("Escolha o numero do produto que deseja excluir: ");
                    int indiceExclusao = scan.nextInt() - 1;
                    scan.nextLine();

                    if (indiceExclusao < 0 || indiceExclusao >= listaDeLanches.size()) {
                        System.out.println("Opcao invalida!");
                        break;
                    }

                    Lanche removido = listaDeLanches.remove(indiceExclusao);
                    System.out.println("Produto \"" + removido.getDescricao() + "\" removido com sucesso!");
                    break;
                case 4:
                    if (listaDeLanches.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                        break;
                    }
                    for (int i = 0; i < listaDeLanches.size(); i++) {
                        Lanche l = listaDeLanches.get(i);
                        System.out.println((i + 1) + " - " + l.getDescricao() + " (Codigo: " + l.getCodigo() + ")");
                    }
                    System.out.println("-------------------");
                    break;
                case 5:
                    if (listaDeLanches.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado para vender.");
                        break;
                    }
                    
                    for (int i = 0; i < listaDeLanches.size(); i++) {
                        Lanche l = listaDeLanches.get(i);
                        System.out.printf("%d - %s (Codigo: %d) - R$ %.2f%n", (i + 1), l.getDescricao(), l.getCodigo(), l.getPreco());
                    }
                    
                    System.out.println("Escolha o numero do produto que deseja vender: ");
                    int indiceVenda = scan.nextInt() - 1;
                    scan.nextLine();

                    if (indiceVenda < 0 || indiceVenda >= listaDeLanches.size()) {
                        System.out.println("Opcao invalida!");
                        break;
                    }
                    
                    Lanche vendido = listaDeLanches.get(indiceVenda);
                    System.out.println("Quantas unidades deseja vender? ");
                    int quantidade = scan.nextInt();
                    scan.nextLine();

                    float total = vendido.getPreco() * quantidade;
                    System.out.printf("Total: R$ %.2f%n", total);
                    System.out.println("-------------------");
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        } while (opcao != 0);
    } 
}
