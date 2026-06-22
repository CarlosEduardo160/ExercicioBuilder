public class Pessoa {
    private String nome;
    private String sobrenome;
    private String email;
    private String cpf;
    private String telefone;
    private String dataDeNascimento;
    private String cep;
    private String nomeDaMae;

    private Pessoa(String nome, String sobrenome, String email, String cpf, String telefone, String dataDeNascimento, String cep, String nomeDaMae) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.email = email;
        this.cpf = cpf;
        this.telefone = telefone;
        this.dataDeNascimento = dataDeNascimento;
        this.cep = cep;
        this.nomeDaMae = nomeDaMae;
    }

    public static class PessoaBuilder{

        private String nome;
        private String sobrenome;
        private String email;
        private String cpf;
        private String telefone;
        private String dataDeNascimento;
        private String cep;
        private String nomeDaMae;
        public PessoaBuilder nome(String nome){
            this.nome = nome;
            return this;
        }

        public PessoaBuilder sobrenome(String sobrenome){
            this.sobrenome = sobrenome;
            return this;
        }

        public PessoaBuilder email(String email){
            this.email = email;
            return this;
        }

        public PessoaBuilder cpf(String cpf){
            this.cpf = cpf;
            return this;
        }

        public PessoaBuilder telefone(String telefone){
            this.telefone = telefone;
            return this;
        }

        public PessoaBuilder dataDeNascimento(String dataDeNascimento){
            this.dataDeNascimento = dataDeNascimento;
            return this;
        }

        public PessoaBuilder cep(String cep){
            this.cep = cep;
            return this;
        }

        public PessoaBuilder nomeDaMae(String nomeDaMae){
            this.nomeDaMae = nomeDaMae;
            return this;
        }

        public Pessoa build(){
            return new Pessoa(nome, sobrenome, email, cpf, telefone, dataDeNascimento, cep, nomeDaMae);
        }

    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", sobrenome='" + sobrenome + '\'' +
                ", email='" + email + '\'' +
                ", cpf='" + cpf + '\'' +
                ", telefone='" + telefone + '\'' +
                ", dataDeNascimento='" + dataDeNascimento + '\'' +
                ", cep='" + cep + '\'' +
                ", nomeDaMae='" + nomeDaMae + '\'' +
                '}';
    }
}
