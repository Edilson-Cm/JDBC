package br.com.fiap.main;

import br.com.fiap.dao.CarroDAO;
import br.com.fiap.dao.ConnectionFactory;
import br.com.fiap.dto.Carro;
import br.com.fiap.dto.Cliente;
import javax.swing.*;
import java.sql.Connection;

public class TesteManipacao {
    public static void main(String[] args) {
        Carro carro = new Carro();
        Cliente client = new Cliente();
        while (true){
            String pergunta = JOptionPane.showInputDialog(null,"O que desejas manipular?\n1: Carros" +
                    "\n2: Clientes");
            if (pergunta.equals("1")){
                maniplarCarros();

            }
        }
    }
    public static void maniplarCarros(){
        Connection con = ConnectionFactory.abrirconexao();
        Carro car = new Carro();
        CarroDAO dao = new CarroDAO(con);
        String escolha = JOptionPane.showInputDialog(null,"Que ação deseja efetuar?\n" +
                "1: Inserir\n" +
                "2: Alterar\n" +
                "3: Excluir\n");
        switch (escolha){
            case "1":
                escolha = JOptionPane.showInputDialog(null, "Qual a placa você deseja adicionar no carro?");
                car.setPlaca(escolha);
                escolha = JOptionPane.showInputDialog(null, "Qual é a cor do carro? ");
                car.setCor(escolha);
                escolha = JOptionPane.showInputDialog(null, "Qual a cor do carro?");
                car.setCor(escolha);
                escolha = JOptionPane.showInputDialog(null, "Qual é a marca do carro?");
                car.setDescricao(escolha);
                JOptionPane.showMessageDialog(null, dao.inserir(car));
                ConnectionFactory.fecharConexao(con);

            case "2":
                escolha = JOptionPane.showInputDialog(null, "Qual Veiculo deseja alterar? ");

        }

    }

}
