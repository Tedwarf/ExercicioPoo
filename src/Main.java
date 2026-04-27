public class Main {
    public static void main(String[] args){
        Diretor diretor = new Diretor("Raimundo Nonato","Fundamental");
        Professor professor1 = new Professor("Karol","Biologia");
        Secretaria secretaria1 = new Secretaria("Maria","Vespertino");
        Terceirizado terceirizado1 = new Terceirizado("Chaves");

        diretor.exibirDados();
        diretor.tomarDecisao();

        professor1.registrarPresenca();
        professor1.lecionar();
        professor1.exibirDados();

        secretaria1.registrarPresenca();
        secretaria1.organizarDocumentos();
        secretaria1.exibirDados();

        terceirizado1.registrarPresenca();
        terceirizado1.executarServico();
    }
}
