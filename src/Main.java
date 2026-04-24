public class Main {
    public static void main(String[] args) {

        PessoaFisica pf = new PessoaFisica(
                "Maria Silva",
                "Rua A",
                "11999999999",
                "123.456.789-00",
                "01/01/1990"
        );

        PessoaJuridica pj = new PessoaJuridica(
                "Empresa XYZ",
                "Av. B",
                "1133333333",
                "12.345.678/0001-00",
                "XYZ LTDA"
        );

        pf.exibirDados();
        System.out.println("-------------------");
        pj.exibirDados();
    }
}
