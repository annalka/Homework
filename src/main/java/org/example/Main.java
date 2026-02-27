package org.example;

public class Main {
    public static void main(String[] args) {
        Cat cat1 = new Cat("Мурзик");
        Cat cat2 = new Cat("Барсик");
        Dog dog1 = new Dog("Бобик");

        cat1.run(150);  // Мурзик пробежал 150 м.
        cat1.swim(5);     // Мурзик не умеет плавать!
        dog1.run(600);   // Бобик не может пробежать 600 м. (максимум 500 м)
        dog1.swim(8);    // Бобик проплыл 8 м.


        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Котов: " + Cat.getCatCount());
        System.out.println("Собак: " + Dog.getDogCount());


        Bowl bowl = new Bowl(15);
        Cat[] cats = {cat1, cat2, new Cat("Васька")};

        for (Cat cat : cats) {
            cat.eat(bowl, 10);
        }

        System.out.println("\nСостояние сытости котов:");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + " сыт: " + cat.isFull());
        }

        bowl.addFood(20);
    }
}

