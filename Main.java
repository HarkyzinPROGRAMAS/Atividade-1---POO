public class Main {
    public static void main(String[] args){

        //instancia pessoa

        Pessoa pessoa1 = new Pessoa();
        Pessoa pessoa2 = new Pessoa();
        Pessoa pessoa3 = new Pessoa();
        Pessoa pessoa4 = new Pessoa();


        //instancia veiculo

        Veiculo carro = new Veiculo();

        carro.modelo = "Fiat";
        carro.cor = "Prata";
        carro.peso = 2;
        carro.potenciaCavalos = 999999;

        Veiculo moto = new Veiculo();
        Veiculo aviao = new Veiculo();
        Veiculo barco = new Veiculo();
        Veiculo submarino = new Veiculo();

        //instancia animal

        Animal macaco = new Animal();
        
        macaco.classeAlimentar = "Onívoro";
        macaco.peso = 14;
        macaco.classeVertebrada = "Mamífero";
        macaco.domesticavel = false;

        Animal cachorro = new Animal();



        pessoa1.nome = "José";
        pessoa2.nome = "Paulo";

        pessoa1.falar(String.format("Olá, %s", pessoa2.nome));
        //receptor = pessoa1
        //falar
        //String.format("Olá, %s, pessoa2.nome)
        System.out.println();
        pessoa2.falar(String.format("Olá, %s", pessoa1.nome));
        //receptor = pessoa2
        //falar
        //String.format("Olá, %s, pessoa2.nome)

    }
}
