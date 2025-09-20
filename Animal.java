public class Animal {
    //atributos
    public String classeAlimentar;
    public String classeVertebrada;
    public boolean domesticavel;
    public double peso;


    //metodos
    public void dormir(){
        System.out.print("Dormindo");
    }

    public void comer(String comida){
        System.out.printf("Comendo %s", comida);
    }
}
