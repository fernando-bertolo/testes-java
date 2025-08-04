package br.com.bertolo;

import br.com.bertolo.entities.Cliente;
import br.com.bertolo.entities.Endereco;

public class Main {
    public static void main(String[] args) {
        Cliente.criarCliente(
                null,
                "Fernando",
                "51986618803",
                "19999044410",
                "fernando@gmail.com",
                Endereco.criarEndereco(
                        null,
                        "Rua ulda guilhermina schinoor heldt",
                        "893",
                        "sem complemento",
                        "Jd Sta Adelia",
                        "Limeira",
                        "SP",
                        "13482756",
                        "Pais"
                )
        );
    }
}