package br.com.fiap.dao;

import br.com.fiap.dto.Carro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CarroDAO {
    private Connection con;

    public CarroDAO(Connection con) {
        this.con = con;
    }

    public Connection getCon() {
        return con;
    }
    public String inserir(Carro carro){
        String sql = "insert into add_carro(placa,cor,descricao)values(?,?,?)";
        //try-with-resources
        try (PreparedStatement ps = getCon().prepareStatement(sql)){
            ps.setString(1,carro.getPlaca());
            ps.setString(2,carro.getCor());
            ps.setString(3,carro.getDescricao());
            if (ps.executeUpdate()> 0){
                return "Inserido com Sucesso!";

            }else {
                return "Erro de insersão";
            }
        } catch (SQLException e) {
            return  "Erro de SQL"+e.getMessage();
        }
    }
}
//o if crieado é em relação ao nome da tabela, valor reservado, e valores, ele aflinge especificadamente la no add