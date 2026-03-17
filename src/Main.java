
public class Main {
    public static void main(String[] args) {
      CyberPet pet = new CyberPet("milou ");
      pet.play();
      pet.play();
      pet.sleep();
      pet.sleep();

        System.out.println("final energy: " + pet.getEnergy()) ;
    }
}