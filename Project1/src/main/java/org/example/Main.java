package org.example;

import org.example.dao.ClienteMapDAO;
import org.example.dao.IClienteDAO;
import org.example.domain.Cliente;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static javax.swing.JOptionPane.*;

public class Main {

    private static IClienteDAO iClienteDAO;

    public static void main(String args[]) {
        iClienteDAO = new ClienteMapDAO();

        String opcao = showInputDialog(null,
                "Digite 1 para cadastro, 2 para consultar, 3 para exclusao, 4 para alteraçao ou 5 para sair",
                "Teste tela", INFORMATION_MESSAGE);

        while (!isOpcaoValida(opcao)) {
            if ("".equals(opcao)) {
                sair();
            }
            opcao = showInputDialog(null,
                    "Opçao invalida digite 1 para cadastro, 2 para consulta, 3 para exclusao, 4 para alteraçao ou 5 para sair",
                    "Teste tela de invalido", INFORMATION_MESSAGE);
        }

        while (isOpcaoValida(opcao)) {
            if (isOpcaoCadastro(opcao)) {
                String dados = showInputDialog(null,
                        "Digite os dados do cliente separados por virgula, conforme exemplo ( e ordem ): Nome, CPF, telefone, endereco, cidade, estado",
                        "Cadastro", INFORMATION_MESSAGE);
                cadastrar(dados);
            } else if (isOpcaoSair(opcao)) {
                sair();
            } else if (isOpcaoConsultar(opcao)) {
                String dados = showInputDialog(null,
                        "Digite o cpf",
                        "Consultar", INFORMATION_MESSAGE);
                consultar(dados);
            } else if (isOpcaoExcluir(opcao)) {
                String dados = showInputDialog(null,
                        "Digite o cpf",
                        "Excluir", INFORMATION_MESSAGE);
                excluir(dados);
            } else if (isOpcaoAlterar(opcao)) {
                String dados = showInputDialog(null,
                        "Digite os dados do cliente separados por virgula, conforme exemplo ( e ordem ): Nome, CPF, telefone, endereco, cidade, estado",
                        "Alterar", INFORMATION_MESSAGE);
                alterar(dados);
            }

            opcao = showInputDialog(null,
                    "Digite 1 para cadastro, 2 para consultar, 3 para exclusao, 4 para alteraçao ou 5 para sair",
                    "Teste tela", INFORMATION_MESSAGE);
        }
    }

    private static void alterar(String dados) {
        String[] dadosSeparados = dados.split(",");
        // validar campos
        Cliente cliente = new Cliente(dadosSeparados[0], dadosSeparados[1], dadosSeparados[2], dadosSeparados[3], dadosSeparados[4], dadosSeparados[5]);
        Boolean isAlterado = iClienteDAO.alterar(cliente);
        if(isAlterado) {
            JOptionPane.showMessageDialog(null, "Cliente alterado com sucesso");
        } else {
            JOptionPane.showMessageDialog(null, "Nao foi possivel alterar o cliente");
        }

    }

    private static void excluir(String cpf) {
        iClienteDAO.excluir(Long.parseLong(cpf));
        JOptionPane.showMessageDialog(null, "Cliente deletado com sucesso");
    }

    private static void cadastrar(String dados) {
        String[] dadosSeparados = dados.split(",");
        // validar campos
        Cliente cliente = new Cliente(dadosSeparados[0], dadosSeparados[1], dadosSeparados[2], dadosSeparados[3], dadosSeparados[4], dadosSeparados[5]);
        Boolean isCadastrado = iClienteDAO.cadastrar(cliente);
        if (isCadastrado) {
            JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso");
        } else {
            JOptionPane.showMessageDialog(null, "Cliente ja cadastrado");
        }
    }

    private static void consultar(String cpf) {
        Cliente cliente = iClienteDAO.consultar(Long.parseLong(cpf));
        if (cliente != null) {
            JOptionPane.showMessageDialog(null, "Cliente encontrado: " + cliente.toString());
        } else {
            JOptionPane.showMessageDialog(null, "Nenhum cliente encontrado");
        }
    }

    private static void sair() {
        showMessageDialog(null,
                "Ate logo");
        System.exit(0);
    }

    private static boolean isOpcaoValida(String opcao) {
        List<String> list = Arrays.asList("1", "2", "3", "4", "5");

        for (int i = 0; i < list.size(); i++) {
            if (opcao.equals(list.get(i))) {
                return true;
            }
        }
        return false;
    }


    private static boolean isOpcaoCadastro(String opcao) {
        if (opcao.equals("1")) {
            return true;
        }
        return false;
    }

    private static boolean isOpcaoConsultar(String opcao) {
        if (opcao.equals("2")) {
            return true;
        }
        return false;
    }

    private static boolean isOpcaoExcluir(String opcao) {
        if (opcao.equals("3")) {
            return true;
        }
        return false;
    }

    private static boolean isOpcaoAlterar(String opcao) {
        if (opcao.equals("4")) {
            return true;
        }
        return false;
    }

    private static boolean isOpcaoSair(String opcao) {
        if (opcao.equals("5")) {
            return true;
        }
        return false;
    }
}