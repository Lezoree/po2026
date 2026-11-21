package agh.po.animals;

public class Snake extends Animal{

        public Snake() {
            name = "Wąż";
            legs = 0;
        }

        public String getDescription() {
            return "Wąż";
        }
        public void makeSound() {
        System.out.println("Ssss");
        }
}
