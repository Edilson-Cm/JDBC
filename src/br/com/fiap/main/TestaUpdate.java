package br.com.fiap.main;

import br.com.fiap.dao.CarroDAO;
import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dto.Carro;

import java.sql.Connection;

public class TestaUpdate {
    public static void main(String[] args) {
        Connection con = ConnectionFactory.abrirconexao();

        Carro carro = new Carro();
        carro.setPlaca("JKK1900");
        carro.setCor("Preto");
        carro.setDescricao("Fusca");

        CarroDAO carroDAO = new CarroDAO(con);
        System.out.println(carroDAO.alterar(carro));

        ConnectionFactory.fecharConexao(con);
    }
}
