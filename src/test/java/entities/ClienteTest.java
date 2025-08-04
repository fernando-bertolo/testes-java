package entities;

import br.com.bertolo.entities.Cliente;
import br.com.bertolo.entities.Endereco;
import br.com.bertolo.exceptions.CepInvalidoException;
import br.com.bertolo.exceptions.CpfInvalidoException;
import br.com.bertolo.exceptions.EmailInvalidoException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClienteTest {

    @Test
    void deveCriarClienteCorretamente() {
        Endereco endereco = Endereco.criarEndereco(
                null,
                "Rua ulda guilhermina schinoor heldt",
                "893",
                "sem complemento",
                "Jd Sta Adelia",
                "Limeira",
                "SP",
                "13482-756",
                "Pais"
        );

        Cliente cliente = Cliente.criarCliente(
                null,
                "Fernando",
                "519.866.188-03", // CPF no formato válido
                "19999044410",
                "fernando@gmail.com",
                endereco
        );

        // Asserções para verificar se o cliente foi criado corretamente
        assertEquals    ("Fernando", cliente.getNome());
        assertEquals("519.866.188-03", cliente.getCpf());
        assertEquals("19999044410", cliente.getTelefone());
        assertEquals("fernando@gmail.com", cliente.getEmail());
        Assertions.assertNotNull(cliente.getEndereco());
        assertEquals("Limeira", cliente.getEndereco().getCidade());
    }

    @Test
    void deveLancarExcecaoParaCpfInvalido() {
        Endereco endereco = Endereco.criarEndereco(
                null, "Rua", "123", "comp", "bairro", "cidade", "SP", "13482-000", "Pais"
        );

        Assertions.assertThrows(CpfInvalidoException.class, () -> {
            Cliente.criarCliente(null, "Nome", "123", "99999999", "email@email.com", endereco);
        });
    }

    @Test
    void deveLancarExcecaoParaEmailInvalido() {
        Endereco endereco = Endereco.criarEndereco(
                null, "Rua", "123", "comp", "bairro", "cidade", "SP", "13482-000", "Pais"
        );

        Assertions.assertThrows(EmailInvalidoException.class, () -> {
            Cliente.criarCliente(null, "Nome", "519.866.188-03", "99999999", "email.com", endereco);
        });
    }

    @Test
    void deveLancarExcecaoParaCepInvalido() {
        Assertions.assertThrows(CepInvalidoException.class, () -> {
            Endereco.criarEndereco(null, "Rua", "123", "comp", "bairro", "cidade", "SP", "1444", "Pais");
        });
    }

    @Test
    void deveCriarEnderecoCorretamente() {
        Endereco endereco = Endereco.criarEndereco(
                null, "Rua", "123", "comp", "bairro", "cidade", "SP", "13482-000", "Pais"
        );

        assertEquals(null, endereco.getCodigo());
        assertEquals("Rua", endereco.getLogradouro());
        assertEquals("123", endereco.getNumero());
        assertEquals("comp", endereco.getComplemento());
        assertEquals("bairro", endereco.getBairro());
        assertEquals("cidade", endereco.getCidade());
        assertEquals("SP", endereco.getEstado());
        assertEquals("13482-000", endereco.getCep());
        assertEquals("Pais", endereco.getPais());
    }

}
