package view;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import controller.ControllerFuncionario;
import controller.ControllerMedicamento;
import controller.ControllerVenda;
import model.Funcionario;
import model.Medicamento;
import model.ItemVenda;
import model.Venda;

public class Menu {

    public static void main(String[] args) {
        login();
    }

    static void login() {

        Scanner sc = new Scanner(System.in);

        String isAdmin = "admin";
        String senhaAdmin = "1234";
        String isFunc = "funcionario";
        String senhaFunc = "123";

        System.out.println("=================== LOGIN ===================");
        System.out.print("Digite seu usuário: ");
        String user = sc.nextLine();
        System.out.print("Digite sua senha: ");
        String password = sc.nextLine();
        System.out.println("=============================================");

        if (user.equals(isAdmin) && password.equals(senhaAdmin)) {
            System.out.println("\n\nAdministrador autorizado!\n\n");
            menuAdministrador();
        } else if (user.equals(isFunc) && password.equals(senhaFunc)) {
            System.out.println("\n\nFuncionario autorizado!\n\n");
            menuFuncionario();
        } else {
            System.out.println("\nAcesso negado!");
            login();
        }
    }

    static void menuAdministrador() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n========= SISTEMA ADMINISTRAÇÃO ========");
        System.out.println("1 - Administrar Funcionários.");
        System.out.println("2 - Acessar Sistema Farmácia.");
        System.out.println("3 - Fechar programa.");
        System.out.println("========================================");
        System.out.print("Digite a opção desejada: ");
        int op = sc.nextInt();
        System.out.println("========================================");

        switch(op) {
            case 1:
                menuAdministrarFuncionario();
                break;
            case 2:
                menuFuncionario();
                break;
            case 3:
                System.out.println("Obrigado, volte sempre!");
                break;
            default:
                System.out.println("Opção inválida.");
                login();
        }
    }

    static void menuAdministrarFuncionario() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=========== MENU FUNCIONÁRIO ===========");
        System.out.println("Escolha uma das opcões abaixo:");
        System.out.println("1 - Adicionar um funcionário.");
        System.out.println("2 - Atualizar um funcionário.");
        System.out.println("3 - Listar todos funcionários.");
        System.out.println("4 - Remover um funcionário.");
        System.out.println("5 - Voltar menu administração");
        System.out.println("6 - Fechar o programa.");
        System.out.println("========================================");
        System.out.print("Digite a opção desejada: ");
        int op = sc.nextInt();
        System.out.println("========================================");

        switch (op) {
            case 1:
                System.out.println("\n1 - Adicionar um funcionario.");
                adicionarFuncionario();
                menuAdministrarFuncionario();
                break;
            case 2:
                System.out.println("\n2 - Atualizar um funcionario");
                atualizarFuncionario();
                menuAdministrarFuncionario();
                break;
            case 3:
                System.out.println("\n3 - Listar todos funcionarios.");
                listarFuncionarios();
                menuAdministrarFuncionario();
                break;
            case 4:
                System.out.println("\n4 - Remover um funcionario.");
                deletarFuncionario();
                menuAdministrarFuncionario();
                break;
            case 5:
                menuAdministrador();
                break;
            case 6:
                System.out.println("Obrigado, volte sempre!");
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    static void menuMedicamento() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=========== MENU MEDICAMENTO ===========");
        System.out.println("Escolha uma das opcões abaixo:");
        System.out.println("1 - Adicionar um medicamento.");
        System.out.println("2 - Atualizar um medicamento.");
        System.out.println("3 - Listar todos os medicamentos.");
        System.out.println("4 - Remover um medicamento.");
        System.out.println("5 - Voltar menu principal");
        System.out.println("6 - Fechar o programa.");
        System.out.println("========================================");
        System.out.print("Digite a opcão desejada: ");
        int op = sc.nextInt();
        System.out.println("========================================");

        switch (op) {
            case 1:
                System.out.println("\n1 - Adicionar um medicamento.");
                adicionarMedicamento();
                menuMedicamento();
                break;
            case 2:
                System.out.println("\n2 - Atualizar um medicamento");
                atualizarMedicamento();
                menuMedicamento();
                break;
            case 3:
                System.out.println("\n3 - Listar todos medicamentos.");
                listarMedicamentos();
                menuMedicamento();
                break;
            case 4:
                System.out.println("\n4 - Remover um medicamento.");
                deletarMedicamento();
                menuMedicamento();
                break;
            case 5:
                menuFuncionario();
                break;
            case 6:
                System.out.println("Obrigado, volte sempre!");
                login();
                break;
            default:
                System.out.println("Opção inválida.");
                login();
        }
    }

    static void menuFuncionario() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=========== SISTEMA FARMÁCIA ===========");
        System.out.println("1 - Menu Medicamento.");
        System.out.println("2 - Menu Caixa.");
        System.out.println("3 - Fechar o programa.");

        System.out.println("========================================");
        System.out.print("Digite a opcão desejada: ");
        int op = sc.nextInt();
        System.out.println("========================================");

        switch (op) {
            case 1:
                System.out.println("\n1 - Administrar medicamentos.");
                menuMedicamento();
                break;
            case 2:
                System.out.println("\n2 - Administrar vendas.");
                menuVenda();
                break;
            case 3:
                System.out.println("Obrigado, volte sempre!");
                login();
                break;
            default:
                System.out.println("Opção inválida.");
                login();
        }
    }

    static void menuVenda() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n============== MENU CAIXA ==============");
        System.out.println("Escolha uma das opcões abaixo:");
        System.out.println("1 - Abrir o carrinho.");
        System.out.println("2 - Listar todas as vendas.");
        System.out.println("3 - Remover uma venda.");
        System.out.println("4 - Voltar ao menu principal.");
        System.out.println("5 - Fechar o programa.");
        System.out.println("========================================");
        System.out.print("Digite a opcão desejada: ");
        int op = sc.nextInt();
        System.out.println("========================================");

        switch (op) {
            case 1:
                System.out.println("\n1 - 1 - Abrir o carrinho.");
                menuCarrinho();
                break;
            case 2:
                System.out.println("\n2 - Listar todas as vendas.");
                listarTodasVendas();
                menuVenda();
                break;
            case 3:
                System.out.println("\n3 - Remover uma venda.");
                listarTodasVendas();
                System.out.println("Deseja realmente remover uma venda?");
                System.out.println("1-Sim | 2-Não");
                System.out.print("Digite a opcão desejada:");
                int op2 = sc.nextInt();
                switch (op2) {
                    case 1:
                        System.out.println("1-Sim.");
                        removerVenda();
                    case 2:
                        System.out.println("2-Não.");
                        menuVenda();
                }
                removerVenda();
                break;
            case 4:
                System.out.println("\n4 - Voltar ao menu principal.");
                menuFuncionario();
                break;
            case 5:
                System.out.println("Obrigado, volte sempre!");
                login();
                break;
            default:
                System.out.println("Opção inválida.");
                login();
        }
    }

    public static void menuCarrinho() {
        Scanner sc = new Scanner(System.in);
        List<ItemVenda> carrinho = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n========== CARRINHO DE COMPRA ==========");
            System.out.println("1 - Adicionar item.");
            System.out.println("2 - Atualizar item.");
            System.out.println("3 - Listar itens.");
            System.out.println("4 - Remover item.");
            System.out.println("5 - Finalizar compra.");
            System.out.println("6 - Cancelar a compra.");
            System.out.println("7 - Voltar ao menu principal");
            System.out.println("\n========================================");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n1 - Adicionar item");
                    adicionarItemCarrinho(carrinho);
                    break;
                case 2:
                    System.out.println("\n2 - Atualizar item");
                    atualizarItemCarrinho(carrinho);
                    break;
                case 3:
                    System.out.println("\n3 - Listar itens");
                    listarCarrinho(carrinho);
                    break;
                case 4:
                    System.out.println("\n4 - Remover item");
                    removerItemCarrinho(carrinho);
                    break;
                case 5:
                    System.out.println("5 - Finalizar compra.");
                    menuPagamento(carrinho);
                    break;
                case 6:
                    System.out.println("6 - Cancelar a compra.");
                    System.out.println("Deseja realmente cancelar a compra?");
                    int op2 = sc.nextInt();
                    switch(op2){
                        case 1:
                            System.out.println("1 - sim!");
                            carrinho.clear();
                            break;
                        case 2:
                            System.out.println("2 - não!");
                            menuVenda();
                            break;
                    }
                    break;
                case 7:
                    System.out.println("7 - Voltar ao menu principal");
                    menuFuncionario();
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 8);
    }

    public static void menuPagamento(List<ItemVenda> carrinho) {
        Scanner sc = new Scanner(System.in);

        boolean pagamentoConfirmado = false;
        int opcao = 0;
        do {
            System.out.println("\n========== FORMA DE PAGAMENTO ==========");
            System.out.println("1 - Cartão de crédito.");
            System.out.println("2 - Cartão de débito.");
            System.out.println("3 - Pix.");
            System.out.println("4 - Dinheiro.");
            System.out.println("5 - Cancelar a compra.");
            System.out.println("\n========================================");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1: case 2: case 3: case 4:
                    System.out.println("Pagamento realizado? 1-Sim 2-Não");
                    int confirmado = sc.nextInt();
                    if (confirmado == 1) {
                        finalizarCompra(carrinho);
                        carrinho.clear();
                        pagamentoConfirmado =true;
                    }
                    break;
                case 5:
                    System.out.println("Compra cancelada.");
                    carrinho.clear();
                    return;
            }
        } while(!pagamentoConfirmado);
    }

    static void adicionarFuncionario() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome completo: ");
        String nomeCompleto = sc.nextLine();
        System.out.print("Digite o CPF: ");
        String cpfFuncionario = sc.nextLine();
        System.out.print("Digite o genero: ");
        String genero = sc.nextLine();
        System.out.print("Digite o email: ");
        String email = sc.nextLine();
        System.out.print("Digite o salario: ");
        double salario = sc.nextDouble();
        System.out.print("Digite os dias trabalhados: ");
        int diasTrabalhados = sc.nextInt();
        sc.nextLine();
        System.out.print("Digite o numero do CRF: ");
        String numeroCRF = sc.nextLine();
        System.out.print("É administrador: ");
        boolean isAdministrador = sc.nextBoolean();

        Funcionario f = new Funcionario(nomeCompleto, cpfFuncionario, genero,
                email, salario, diasTrabalhados, numeroCRF, isAdministrador);
        ControllerFuncionario cont = new ControllerFuncionario();
        cont.adicionarFuncionario(f);

        System.out.println("Funcionario adicionado com sucesso!");
    }

    static void atualizarFuncionario() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Passe o ID do Funcionario: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Atualize o nome completo: ");
        String nomeCompleto = sc.nextLine();
        System.out.print("Atualize o CPF: ");
        String cpfFuncionario = sc.nextLine();
        System.out.print("Atualize o genero: ");
        String genero = sc.nextLine();
        System.out.print("Atualize o email: ");
        String email = sc.nextLine();
        System.out.print("Atualize o salario: ");
        double salario = sc.nextDouble();
        sc.nextLine();
        System.out.print("Atualize o numero do CRF: ");
        String numerocrf = sc.nextLine();
        System.out.print("Atualize os dias trabalhados: ");
        int diasTrabalhados = sc.nextInt();
        sc.nextLine();
        System.out.print("Atualize status administrador: ");
        boolean isAdministrador = sc.nextBoolean();

        Funcionario f = new Funcionario();

        f.setIdFuncionario(id);
        f.setCpfFuncionario(cpfFuncionario);
        f.setNomeCompleto(nomeCompleto);
        f.setGenero(genero);
        f.setEmail(email);
        f.setSalario(salario);
        f.setDiasTrabalhados(diasTrabalhados);
        f.setNumerocrf(numerocrf);
        f.setIsAdministrador(isAdministrador);

        ControllerFuncionario cont = new ControllerFuncionario();
        cont.atualizarFuncionario(f);

        System.out.print("\n");
        System.out.println("\nFuncionario atualizado com sucesso!");
    }

    static void listarFuncionarios() {
        List<Funcionario> funcionarios = ControllerFuncionario.listarFuncionarios();

        System.out.println("\n======= Lista de Funcionários ==========\n");

        for (Funcionario f : funcionarios) {
            System.out.println("ID: " + f.getIdFuncionario());
            System.out.println("CPF: " + f.getCpfFuncionario());
            System.out.println("Nome: " + f.getNomeCompleto());
            System.out.println("Gênero: " + f.getGenero());
            System.out.println("Email: " + f.getEmail());
            System.out.println("Salário: " + f.getSalario());
            System.out.println("Dias Trabalhados: " + f.getDiasTrabalhados());
            System.out.println("CRF: " + f.getNumerocrf());
            System.out.println("Administrador: " + (f.getIsAdministrador() ? "Sim" : "Não") + "\n\n");
        }
    }

    static void deletarFuncionario() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n======== Lista de Funcionários =========");
        List<Funcionario> lista = ControllerFuncionario.listarFuncionarios();
        for (Funcionario func : lista) {
            System.out.println("\nID: " + func.getIdFuncionario() + "\nNome: " + func.getNomeCompleto());
        }
        System.out.print("\nDigite o ID do funcionário que deseja remover: ");
        int id = sc.nextInt();
            Funcionario f = new Funcionario();
            ControllerFuncionario controller = new ControllerFuncionario();
            f.setIdFuncionario(id);
            controller.removeFuncionario(f);

            System.out.println("\nFuncionário removido com sucesso!");
    }

    static void adicionarMedicamento() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome comercial: ");
        String nomeComercial = sc.nextLine();
        System.out.print("Digite o principio ativo: ");
        String principioAtivo = sc.nextLine();
        System.out.print("Digite o fabricante: ");
        String fabricante = sc.nextLine();
        System.out.print("Digite o formato: ");
        String formato = sc.nextLine();
        System.out.print("Digite a tarja: ");
        String tarja = sc.nextLine();
        System.out.print("Digite o numero do lote: ");
        String numeroLote = sc.nextLine();
        System.out.print("Digite o valor de custo: ");
        double valorCusto = sc.nextDouble();
        sc.nextLine();
        System.out.print("Digite o preco de venda: ");
        double precoVenda = sc.nextDouble();
        sc.nextLine();
        System.out.print("Digite a quantidade de estoque: ");
        int quantidadeEstoque = sc.nextInt();
        sc.nextLine();
        System.out.print("Digite o estoque minimo: ");
        int estoqueMinimo = sc.nextInt();
        sc.nextLine();
        System.out.print("Digite a data de validade(Formato yyyy-mm-dd):");
        String dataTexto = sc.nextLine();
        LocalDate dataValidade = LocalDate.parse(dataTexto);

        Medicamento m = new Medicamento(nomeComercial, principioAtivo, fabricante, formato, tarja, numeroLote,
                valorCusto, precoVenda, quantidadeEstoque, estoqueMinimo, dataValidade);
        ControllerMedicamento cont = new ControllerMedicamento();
        cont.adicionarMedicamento(m);

        System.out.println("\nMedicamento adicionado com sucesso!");
    }

    static void atualizarMedicamento() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Passe o ID do Medicamento: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite o nome comercial: ");
        String nomeComercial = sc.nextLine();
        System.out.print("Digite o principio ativo: ");
        String principioAtivo = sc.nextLine();
        System.out.print("Digite o fabricante: ");
        String fabricante = sc.nextLine();
        System.out.print("Digite o formato: ");
        String formato = sc.nextLine();
        System.out.print("Digite a tarja: ");
        String tarja = sc.nextLine();
        System.out.print("Digite o numero do lote: ");
        String numeroLote = sc.nextLine();
        System.out.print("Digite o valor de custo: ");
        double valorCusto = sc.nextDouble();
        sc.nextLine();
        System.out.print("Digite o preco de venda: ");
        double precoVenda = sc.nextDouble();
        sc.nextLine();
        System.out.print("Digite a quantidade de estoque: ");
        int quantidadeEstoque = sc.nextInt();
        sc.nextLine();
        System.out.print("Digite o estoque minimo: ");
        int estoqueMinimo = sc.nextInt();
        sc.nextLine();
        System.out.print("Digite a data de validade(Formato yyyy-mm-dd): ");
        String dataTexto = sc.nextLine();
        LocalDate dataValidade = LocalDate.parse(dataTexto);

        Medicamento m = new Medicamento();

        m.setIdMedicamento(id);
        m.setNomeComercial(nomeComercial);
        m.setPrincipioAtivo(principioAtivo);
        m.setFabricante(fabricante);
        m.setFormato(formato);
        m.setTarja(tarja);
        m.setNumeroLote(numeroLote);
        m.setValorCusto(valorCusto);
        m.setPrecoVenda(precoVenda);
        m.setQuantidadeEstoque(quantidadeEstoque);
        m.setEstoqueMinimo(estoqueMinimo);
        m.setDataValidade(dataValidade);

        ControllerMedicamento cont = new ControllerMedicamento();
        cont.atualizarMedicamento(m);

        System.out.println("\nMedicamento atualizado com sucesso!");
    }

    static void listarMedicamentos() {
        ControllerMedicamento cont = new ControllerMedicamento();
        List<Medicamento> medicamentos = cont.listarMedicamentos();

        System.out.println("========= Lista de Medicamentos ========");

        for (Medicamento m : medicamentos) {
            System.out.println("ID: " + m.getIdMedicamento());
            System.out.println("Nome comercial: " + m.getNomeComercial());
            System.out.println("Principio ativo: " + m.getPrincipioAtivo());
            System.out.println("Fabricante: " + m.getFabricante());
            System.out.println("Formato: " + m.getFormato());
            System.out.println("Tarja: " + m.getTarja());
            System.out.println("Lote: " + m.getNumeroLote());
            System.out.println("Valor de custo: " + m.getValorCusto());
            System.out.println("Preco de venda: " + m.getPrecoVenda());
            System.out.println(("Quantidade em estoque: "+ m.getQuantidadeEstoque()));
            System.out.println(("Estoque minimo: " + m.getEstoqueMinimo()));
            System.out.println(("Data de validade: " + m.getDataValidade() +  "\n"));
        }
    }

    static void deletarMedicamento() {

        Scanner sc = new Scanner(System.in);

        ControllerMedicamento cont = new ControllerMedicamento();

        System.out.println("\n========= Lista de Medicamentos ========");
        List<Medicamento> lista = cont.listarMedicamentos();
        for (Medicamento medic : lista) {
            System.out.println("\nID: " + medic.getIdMedicamento() + "\nNome: " + medic.getNomeComercial());
        }
        System.out.print("\nDigite o ID do medicamento que deseja remover: ");
        int id = sc.nextInt();
        Medicamento m = new Medicamento();
        ControllerMedicamento controller = new ControllerMedicamento();
        m.setIdMedicamento(id);
        controller.removerMedicamento(m);

        System.out.println("\nMedicamento removido com sucesso!");
    }

    public static void adicionarItemCarrinho(List<ItemVenda> carrinho) {

        Scanner sc = new Scanner(System.in);

        ControllerMedicamento controller = new ControllerMedicamento();
        List<Medicamento> estoque = controller.listarMedicamentos();

        if (estoque.isEmpty()) {
            System.out.println("Nenhum medicamento disponível no estoque.");
            return;
        }

        System.out.println("\n======= Medicamentos Disponíveis =======");
        for (int i = 0; i < estoque.size(); i++) {
            Medicamento med = estoque.get(i);
            System.out.println((i + 1) + " - " + med.getNomeComercial() +
                    " | Preço: R$ " + med.getPrecoVenda() +
                    " | Estoque: " + med.getQuantidadeEstoque());
        }

        System.out.print("\nEscolha o número do medicamento: ");
        int escolha = sc.nextInt();

        if (escolha < 1 || escolha > estoque.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Medicamento selecionado = estoque.get(escolha - 1);

        System.out.print("Digite a quantidade desejada: ");
        int qtd = sc.nextInt();

        if (qtd <= 0 || qtd > selecionado.getQuantidadeEstoque()) {
            System.out.println("Quantidade inválida ou maior que o estoque disponível.");
            return;
        }

        ItemVenda item = new ItemVenda(selecionado, qtd);
        carrinho.add(item);

        System.out.println("Item adicionado ao carrinho com sucesso!");
    }

    public static void listarCarrinho(List<ItemVenda> carrinho) {
        if (carrinho.isEmpty()) {
            System.out.println("\nCarrinho vazio!");
            return;
        }

        System.out.println("\n=========== Itens no Carrinho ===========");
        double total = 0.0;
        for (int i = 0; i < carrinho.size(); i++) {
            ItemVenda item = carrinho.get(i);

            System.out.printf("%d - %s | Quantidade: %d | Preço Unitário: R$ %.2f | Subtotal: R$ %.2f\n",
                    i + 1,
                    item.getMedicamento().getNomeComercial(),
                    item.getQuantidade(),
                    item.getPrecoUnitario(),
                    item.getSubtotal()
            );

            total += item.getSubtotal();
        }
        System.out.printf("========================================" +
                "\nTotal do carrinho: R$ %.2f\n", total);
    }

    public static void atualizarItemCarrinho(List<ItemVenda> carrinho) {
        Scanner sc = new Scanner(System.in);

        listarCarrinho(carrinho);

        if (carrinho.isEmpty()) return;

        System.out.print("\nDigite o número do item que deseja atualizar: ");
        int opcao = sc.nextInt();

        if (opcao > 0 && opcao <= carrinho.size()) {
            ItemVenda item = carrinho.get(opcao - 1);

            System.out.print("Digite a nova quantidade: ");
            int novaQtd = sc.nextInt();

            if (novaQtd > 0 && novaQtd <= item.getMedicamento().getQuantidadeEstoque()) {
                item.setQuantidade(novaQtd);
                System.out.println("Item atualizado com sucesso!");
            } else {
                System.out.println("Quantidade inválida.");
            }
        } else {
            System.out.println("Opção inválida.");
        }
    }

    public static void removerItemCarrinho(List<ItemVenda> carrinho) {
        Scanner sc = new Scanner(System.in);

        listarCarrinho(carrinho);

        if (carrinho.isEmpty()) return;

        System.out.print("\nDigite o número do item que deseja remover: ");
        int opcao = sc.nextInt();

        if (opcao > 0 && opcao <= carrinho.size()) {
            carrinho.remove(opcao - 1);
            System.out.println("Item removido do carrinho!");
        } else {
            System.out.println("Opção inválida.");
        }
    }

    public static void finalizarCompra(List<ItemVenda> carrinho) {
        if (carrinho.isEmpty()) {
            System.out.println("Carrinho está vazio. Não é possível finalizar a compra.");
            return;
        }

        double valorTotal = 0.0;
        StringBuilder itensResumo = new StringBuilder();

        for (ItemVenda item : carrinho) {
            double subtotal = item.getQuantidade() * item.getPrecoUnitario();
            valorTotal += subtotal;

            Medicamento med = item.getMedicamento();

            int estoqueAtual = med.getQuantidadeEstoque();
            int novaQtd = estoqueAtual - item.getQuantidade();

            med.setQuantidadeEstoque(novaQtd);
            ControllerMedicamento.atualizarMedicamento(med);

            itensResumo.append(item.getMedicamento().getNomeComercial())
                    .append(" x")
                    .append(item.getQuantidade())
                    .append(" - R$ ")
                    .append(subtotal)
                    .append("\n");
        }

        Venda venda = new Venda();
        venda.setDataVenda(LocalDate.now());
        venda.setItens(new ArrayList<>(carrinho));
        venda.setValorTotal(valorTotal);
        venda.setItensResumo(itensResumo.toString());

        ControllerVenda cont = new ControllerVenda();
        cont.adicionarVenda(venda);

        System.out.println("\n========================================");
        System.out.println("\nCompra finalizada com sucesso!");
        System.out.println("\n========================================");
        System.out.printf("\nValor total: R$ %.2f\n", valorTotal);
        System.out.println("Resumo dos itens:\n" + itensResumo);
        System.out.println("\n========================================");

        carrinho.clear();
    }

    public static void listarTodasVendas() {
        ControllerVenda cont = new ControllerVenda();
        List<Venda> vendas = cont.listarVendas();

        System.out.println("\n=========== LISTA DE VENDAS ============");
        for (Venda v : vendas) {
            System.out.println("ID: " + v.getIdVenda());
            System.out.println("Data: " + v.getDataVenda());
            System.out.println("Itens:\n" + v.getItensResumo());
            System.out.println("Total: " + String.format("%.2f", v.getTotal()));
            System.out.println("========================================");
        }
    }

    private static void removerVenda() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o ID da venda que deseja remover: ");
        int idVenda = sc.nextInt();
        sc.nextLine();
        ControllerVenda.removerVenda(idVenda);

        System.out.print("Venda removida com sucesso! ");
    }
}
