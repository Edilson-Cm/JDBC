package br.com.fiap.main;

import br.com.fiap.dao.CarroDAO;
import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dto.Carro;

import java.sql.Connection;

public class TestaCreate {
    public static void main(String[] args) {
        Connection con = ConnectionFactory.abrirconexao();

        Carro carro = new Carro();
        carro.setPlaca("JKK1900");
        carro.setCor("Cinza");
        carro.setDescricao("Nissan kicks");

        CarroDAO carroDAO = new CarroDAO(con);
        System.out.println(carroDAO.inserir(carro));
        ConnectionFactory.fecharConexao(con);

    }
}
