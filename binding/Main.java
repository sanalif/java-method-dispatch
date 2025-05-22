package binding;

class Animal{
    static void suara(){
        System.out.println("Cetak Suara");
    }
    void makan(){
        System.out.println("HEWAN MAKAN");
    }
}

class Dog extends Animal{
    @Override
    void makan(){
        System.out.println("Anjing Makan");
    }
}


public class Main {
    public static void main(String[] args) {
        //Animal a = new Animal();
        //a.suara(); cara panggil static binding yang salah

        Animal.suara(); // static binding yang benar

        Animal b = new Dog();
        b.makan(); // dynamic binding
    }
}