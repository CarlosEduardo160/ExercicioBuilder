public class Main {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa.PessoaBuilder()
                .nome("Carlos")
                .sobrenome("Almeida")
                .email("carloseduardo@teste.com")
                .cpf("123456789-12")
                .telefone("(11) 123456789")
                .dataDeNascimento("12/11/2005")
                .cep("000000-000")
                .nomeDaMae("Ana")
                .build();

        System.out.println(pessoa);
    }
}
