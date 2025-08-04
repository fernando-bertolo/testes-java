package br.com.bertolo.entities;

import br.com.bertolo.exceptions.CpfInvalidoException;
import br.com.bertolo.exceptions.EmailInvalidoException;

public class Cliente {
    private Long id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private Endereco endereco;

    private Cliente(Long id, String nome, String cpf, String telefone, String email, Endereco endereco) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    public static Cliente criarCliente(Long id, String nome, String cpf, String telefone, String email, Endereco endereco) {
        Cliente.validaCpf(cpf);
        Cliente.validaEmail(email);

        return new Cliente(id, nome, cpf, telefone, email, endereco);
    }

        private static void validaCpf(String cpf) {
            if(cpf == null || cpf.isEmpty() || !cpf.matches("^\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}$")) {
                throw new CpfInvalidoException("CPF inválido");
            }
        }

    private static void validaEmail(String email) {
            if(email == null || email.isEmpty() || !email.matches("^[\\w\\.-]+@[\\w\\.-]+\\.[a-zA-Z]{2,}$")) {
            throw new EmailInvalidoException("CPF inválido");
        }
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public Endereco getEndereco() {
        return endereco;
    }
}
