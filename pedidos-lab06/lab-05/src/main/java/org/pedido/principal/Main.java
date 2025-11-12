package org.pedido.principal;

import org.pedido.dao.ClienteDAO;
import org.pedido.dao.PedidoDAO;
import org.pedido.model.Cliente;
import org.pedido.model.Pedido;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        var clienteDAO = new ClienteDAO();
        var pedidoDAO  = new PedidoDAO();

        // 1) Criar um cliente com 2 pedidos
        var cliente = new Cliente();
        cliente.setNome("Bernardo Botelho");
        cliente.setEmail("bernardo@exemplo.com");

        var p1 = new Pedido();
        p1.setDescricao("Teclado mecânico");
        p1.setData(LocalDate.now());
        p1.setCliente(cliente);

        var p2 = new Pedido();
        p2.setDescricao("Mouse gamer");
        p2.setData(LocalDate.now());
        p2.setCliente(cliente);

        cliente.getPedidos().add(p1);
        cliente.getPedidos().add(p2);

        cliente = clienteDAO.salvar(cliente); // cascade salva p1 e p2
        var id = cliente.getId();

        // 2) Listar todos os clientes com seus pedidos (usa JOIN FETCH)
        System.out.println("\n# LISTAR CLIENTES");
        clienteDAO.listarComPedidos().forEach(cli -> {
            System.out.println(cli);
            cli.getPedidos().forEach(System.out::println);
        });

        // 3) Buscar um cliente por ID e exibir pedidos (usa JOIN FETCH)
        System.out.println("\n# BUSCAR POR ID = " + id);
        clienteDAO.buscarPorIdComPedidos(id).ifPresent(cli -> {
            System.out.println(cli);
            cli.getPedidos().forEach(System.out::println);
        });

        // 4) Atualizar cliente e um pedido
        System.out.println("\n# ATUALIZAR");
        cliente.setNome("Kauã Silva");
        cliente.setEmail("kaua.silva@exemplo.com");
        var primeiroPedido = cliente.getPedidos().get(0);
        primeiroPedido.setDescricao("Teclado mecânico (ABNT2)");
        clienteDAO.atualizar(cliente);   // merge no cliente; cascade atualiza pedidos

        // 5) Listar novamente para ver atualização (com JOIN FETCH)
        System.out.println("\n# LISTAR APÓS ATUALIZAR");
        clienteDAO.listarComPedidos().forEach(cli -> {
            System.out.println(cli);
            cli.getPedidos().forEach(System.out::println);
        });

        // 6) Remover cliente
        //System.out.println("\n# REMOVER CLIENTE " + id);
        //clienteDAO.remover(id);

        // 7) Contagem final
        System.out.println("\n# CONTAGEM FINAL");
        System.out.println("Clientes: " + clienteDAO.listar().size());
        System.out.println("Pedidos : " + pedidoDAO.listar().size()); // deve ser 0 por orphanRemoval
    }
}
