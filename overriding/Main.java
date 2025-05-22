package overriding;



class Animal{
    public void suara(){
        System.out.println("Cetak Suara");
    }

    public void makan(String lauk){
        System.out.println("Makan " + lauk);
    }
}

class Dog extends Animal{
  @Override
  public void suara(){
      System.out.println("Guk Guk");
  }

  public void makan(String lauk, String mimnuman){
        System.out.println("Makan " + lauk + " dan " + mimnuman);
    }
}

public class Main{
    public static void main(String[] args) {
        Animal a = new Animal();
        a.suara();

        Animal d = new Dog(); // Overiding
        d.suara();
        d.makan("AYAM BAWANG"); // method dari superclass
        
        Dog d2 = new Dog();
        d2.makan("AYAM BAWANG", "MIMNUMAN");
    }
}