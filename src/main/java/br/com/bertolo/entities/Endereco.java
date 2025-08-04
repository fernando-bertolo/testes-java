package br.com.bertolo.entities;

import br.com.bertolo.exceptions.CepInvalidoException;

public class Endereco {
    private Long codigo;
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    private String pais;

    private Endereco(
            Long codigo, String logradouro, String numero, String complemento,
            String bairro, String cidade, String estado, String cep, String pais
    ) {
        this.codigo = codigo;
        this.logradouro = logradouro;
        this.numero = numero;
        this.complemento = complemento;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.pais = pais;
    }

    public static Endereco criarEndereco(
            Long codigo, String logradouro, String numero, String complemento,
            String bairro, String cidade, String estado, String cep, String pais
    ) {
        Endereco.verificarCep(cep);

        return new Endereco(
                codigo,
                logradouro,
                numero,
                complemento,
                bairro,
                cidade,
                estado,
                cep,
                pais
        );
    }

    private static void verificarCep(String cep) {
        if(cep == null || cep.isEmpty() || !cep.matches("^\\d{5}-?\\d{3}$")) {
            throw new CepInvalidoException("CEP inválido");
        }
    }

    public Long getCodigo() {
        return codigo;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public String getCep() {
        return cep;
    }

    public String getPais() {
        return pais;
    }
}
