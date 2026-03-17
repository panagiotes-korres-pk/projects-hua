public class CyberPet {
    private String  name;
    private int energy ;


    public CyberPet(String name) {
        this.name = name;
        this.energy = 50;
    }

    public void play(){
        if (energy <30){
            System.out.println("i am so exhausted");
        }
        else {
            energy-=30;
            System.out.println(name + " play! energy " + energy);
        }
    }

    public void sleep(){
       energy+=20;
       if (energy >100){
           energy = 100;
       }
        System.out.println(name + " sleeping energy: " + energy);

    }

    public int getEnergy() {
        return energy;
    }
}
