public class Pessoa {
    //atributos
    public String nome;
    public int idade;
    public String genero;
    public double altura;
    public String numeroDoc;

    //metodos
    public void andar(){
        System.out.println("Andando");
    }

    public void comer(String comida){
        System.out.printf("Comendo %s" , comida);
    }

    public void falar(String frase){
        System.out.printf("%s: %s" , this.nome , frase);
    }

}
