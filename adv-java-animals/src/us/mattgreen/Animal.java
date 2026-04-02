package us.mattgreen;
import java.util.ArrayList;
import java.util.Scanner;

public class Animal {
    private final ArrayList<Talkable> zoo;
    private final Scanner scanner = new Scanner(System.in);

    public Animal(ArrayList<Talkable> zoo) {
        this.zoo = zoo;
    }

    public void addAnimal(){
        System.out.println("What type of animal do you want to create?(dog or cat)");
        String type = scanner.nextLine().trim().toLowerCase();

        switch (type){
            case "dog": zoo.add(createDog());
                break;
            case "cat": zoo.add(createCat());
                break;
            default: throw new IllegalArgumentException("Unknown animal type: " + type);
        }
    }

    private Dog createDog() {
        System.out.print("Enter the dog's name: ");
        String name = scanner.nextLine();
        if (name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");

        System.out.print("Is the dog friendly? (yes/no): ");
        String input = scanner.nextLine().trim().toLowerCase();
        if (!input.equals("yes") && !input.equals("no"))
            throw new IllegalArgumentException("Must enter yes or no.");

        boolean friendly = input.equals("yes");
        return new Dog(friendly, name);
    }

    private Cat createCat() {
        System.out.print("Enter the cat's name: ");
        String name = scanner.nextLine();
        if (name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");

        System.out.print("How many mice has the cat killed? (whole number): ");
        try {
            int mice = Integer.parseInt(scanner.nextLine().trim());
            return new Cat(mice, name);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Mice count must be a whole number.");
        }
    }

}
