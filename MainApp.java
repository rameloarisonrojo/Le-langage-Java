// import java.io.BufferedReader;
// import java.io.InputStreamReader;
// import java.util.StringTokenizer;
// import java.util.Scanner;
// import java.util.*;

// import mypackage.*;

// import java.util.ListIterator;

// import java.util.ArrayDeque;
// import java.util.Iterator;
// import java.util.PriorityQueue;

// import java.util.HashMap;
// import java.util.Map;
// import java.util.HashSet;
// import java.util.TreeMap;

// import java.io.BufferedReader;
// import java.io.BufferedWriter;
// import java.io.File;
// import java.io.IOException;
// import java.nio.file.Files;
// import java.nio.file.NoSuchFileException;
// import java.nio.file.Path;
// import java.nio.file.Paths;

// import java.util.ArrayList;
// import java.util.List;

// import java.time.Duration;
// import java.time.LocalDate;
// import java.time.LocalTime;
// import java.time.ZoneId;
// import java.time.ZonedDateTime;
// import java.time.format.DateTimeFormatter;
// import java.lang.Thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainApp {

    // public static void printList(List<?> list)
    // {
    //     for(Object object : list){
    //         System.out.println(object);
    //     }
    // }

    
    // public void run()
    // {
    //     // System.out.println("Traitement en cours ... ");

    //     for(int i = 0; i <= 5; i++) {
    //         System.out.println(i);
    //         try {
    //             Thread.sleep(1000);
    //         } catch (InterruptedException e) {
    //             System.out.println(e.getMessage());
    //         }
    //     }
    // }

    // Point d'entrée du programme
    public static void main(String[] args) {

        // StringBuilder stringBuilder = new StringBuilder();
        // System.out.println(stringBuilder.capacity());
        // System.out.println(stringBuilder.length());

        // stringBuilder.append("everyone !");
        // System.out.println(stringBuilder);

        // stringBuilder.insert(0, "Hello ");
        // System.out.println(stringBuilder);

        // String string = "news/title-of-news/24";
        // StringTokenizer stringTokenizer = new StringTokenizer(string, "/");

        // while (stringTokenizer.hasMoreTokens()) {
        //     System.out.println(stringTokenizer.nextToken());
        // }

        // int userAge = 24;
        // System.out.println("Tu as " + userAge + " ans");

        // int valeur = 32;
        // if (valeur == 16 || valeur == 32) {
        //     System.out.println("La valeur est égale à 16 ou 32");
        // } else {
        //     System.out.println("La valeur n'est ni égale à 16 ni égale à 32");
        // }

        // int i = 0;
        // while (i != 10) {
        //     System.out.println(i);
        //     i++;

        //Création d'une interface ArrayList de type Cat

        // ArrayList<Cat> arrayList = new ArrayList<Cat>();

        // Cat cat1 = new Cat("Sylvestre", 20);
        // //Ajout d'un élément cat1 dans la liste
        // arrayList.add(cat1);
        // Cat cat2 = new Cat("Fefe", 18);
        // arrayList.add(cat2);
        // Cat cat3 = new Cat("Claude", 19);
        // arrayList.add(cat3);

        // ListIterator<Cat> listIterator = arrayList.listIterator();
        // //Renvoie true s'il trouve un élément de plus à chaque parcours de la liste
        // while (listIterator.hasNext()) {
        //     //Renvoie l'élément suivant dans la liste et avance la position du curseur
        //     listIterator.next().presentation();
        // }

        // System.out.println(sum(2, 5));
        // System.out.println(sum(2.5, 3.6));

        // Level level = new Level();
        // level.attack();
        // Level level2 = new Level("Keanu Reeves");
        // level2.attack();
        // level2.jump();
        // Level level3 = new Level("Casey Affleck", 3);
        // level3.attack();
        // level3.jump();
        // level3.crawl();

        // SoftwareRegistration softwareRegistration = new SoftwareRegistration(2020);
        // SoftwareRegistration softwareRegistration2 = new SoftwareRegistration(2022);
        // softwareRegistration.setExpirationYear(2050);;
        // System.out.println(softwareRegistration.getExpirationYear());
        // System.out.println(softwareRegistration2.getExpirationYear());

        // int[] tableaux = new int[] {5, 8, 12, 27};

        // int [][] tableaux = new int[][] {
        //     {10, 20, 30},
        //     {5, 15, 25}
        // };

        // for (int i = 0; i < tableaux.length; i++) {
        //     System.out.println(tableaux[i]);
        // }

        // for (int tableau : tableaux) {
        //     System.out.println(tableau);
        // }

        // for (int i = 0; i < tableaux.length; i++) {
        //     for (int j = 0; j < tableaux[i].length; j++) {
        //         System.out.println(tableaux[i][j]);
        //     }
        // }

        // printTab(tableaux);

        // String s1 = "Hello";
        // String s2 = "Everyone !";

        // System.out.println(s1.concat(" ").concat(s2));
        // System.out.println(s1.length());

        // Player player = new Player();
        // Item item = new Item();

        // InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        // BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        // System.out.println("What's your name ? ");
        // String name = bufferedReader.readLine();

        // System.out.println("Welcome to DisneyLand " + name + " ! ");

        // Scanner scanner = new Scanner(System.in);

        // try {
        //     System.out.println("Voulez-vous accéder à quel level ? ");
        //     int level = scanner.nextInt();
        //     System.out.println("Vous êtes maintenant au level " + level);
        // } catch (InputMismatchException e) {
        //     System.out.println(e.getMessage());
        // } finally {
        //     System.out.println("Fin du programme ! ");
        // }

        // Horse horse = new Horse("Rufus", 50, 50);
        // horse.move();

        // Pegasus pegasus = new Pegasus("Pegaze", 40, 20);
        // pegasus.move();
        // pegasus.fly(30);

        // Tiger tiger = new Tiger();
        // System.out.println("Cet être vivant est un " + tiger.whatIsThat());
        // tiger.eat();
        // tiger.sleep();
        // Crow crow = new Crow();
        // crow.eat();
        // crow.sleep();
        // HummingBird hummingBird = new HummingBird();
        // hummingBird.eat();
        // hummingBird.sleep();

        // Flyable[] flyables = {new Crow(), new HummingBird(), new HummingBird()};

        // for (Flyable flyable : flyables) {
        //     flyable.fly();
        // }

        // PriorityQueue<Integer> priorityQueue = new PriorityQueue<Integer>();
        // priorityQueue.add(155);
        // priorityQueue.add(8);
        // priorityQueue.add(0);
        // priorityQueue.add(8);
        // priorityQueue.add(-14);
        // priorityQueue.add(365);

        // Iterator iterator = priorityQueue.iterator();

        // while (iterator.hasNext()) {
        //     System.out.println(iterator.next());
        // }

        // ArrayDeque<Integer> arrayDeque = new ArrayDeque<Integer>();

        // arrayDeque.addFirst(8);
        // arrayDeque.addFirst(12);
        // arrayDeque.addFirst(6);
        // arrayDeque.addFirst(1);
        // arrayDeque.addFirst(11);
        // arrayDeque.addFirst(7);
        // arrayDeque.addFirst(9);
        // arrayDeque.addFirst(2);
        
        // arrayDeque.addLast(3);
        // arrayDeque.addLast(10);
        // arrayDeque.addLast(4);
        // arrayDeque.addLast(5);
        // arrayDeque.addLast(13);
        // arrayDeque.addLast(16);
        // arrayDeque.addLast(14);
        // arrayDeque.addLast(15);

        // Iterator iterator = arrayDeque.iterator();

        // while (iterator.hasNext()) {
        //     System.out.println(iterator.next());
        // }

        // HashSet<Integer> hashSet = new HashSet<Integer>();

        // hashSet.add(12);
        // hashSet.add(10);
        // hashSet.add(-23);

        // if (hashSet.contains(1000)) {
        //     System.out.println("Yes ! ");
        // } else {
        //     System.out.println("No ! ");
        // }

        // HashMap<String, String> hashMap = new HashMap<String, String>();

        // hashMap.put("1", "Marie");
        // hashMap.put("3", "Claude");
        // hashMap.put("2", "Jean");
        // hashMap.put("4", "Eric");

        // System.out.println(hashMap.get("3"));

        // for(String key : hashMap.keySet()) {
        //     System.out.println(key);
        // }

        // TreeMap<Integer, String> treeMap = new TreeMap<Integer, String>();

        // treeMap.put(3, "Keanu Reeves");
        // treeMap.put(1, "Benedict Cumberbatch");
        // treeMap.put(4, "Hayley Atwell");
        // treeMap.put(2, "Casey Affleck");

        // for(Map.Entry<Integer, String> entry : treeMap.entrySet()) {
        //     System.out.println("Une clé " + entry.getKey() + " de valeur " + entry.getValue());
        // }

        // System.out.println(Color.RED.ordinal());
        // System.out.println(Color.RED.name());
        // System.out.println("-------------------------------------");
        // for (Color color : Color.values()) {
        //     System.out.println(color);
        // }

        // Path file = Paths.get("infos.txt");
        // Path fileSource = Paths.get("fichier.txt");
        // Path directory = Paths.get("dossier");
        // Path fileDestination = directory.resolve("renomme");

        // try {
        //     Files.move(fileSource, fileDestination);
        // } catch (NoSuchFileException e) {
        //     System.out.println("Le fichier " + e.getMessage() + " n'existe plus ! ");
        // }


        // Files.createFile(fileSource);
        // Files.createDirectory(directory);
        // try {
        //     // BufferedReader bufferedReader = Files.newBufferedReader(file);
        //     BufferedWriter bufferedWriter = Files.newBufferedWriter(file);
        //     // System.out.println(bufferedReader.read());
        //     bufferedWriter.write("Hello Everyone ! ");
        //     bufferedWriter.newLine();
        //     bufferedWriter.write("Hi ! ");        
        //     // bufferedReader.close();
        //     bufferedWriter.close();
        // } catch (IOException e) {
        //     System.out.println("IOException : " + e.getMessage());
        // } catch (Exception e) {
        //     System.out.println("Exception : " + e.getMessage());
        // }

        // Fruit fruit = new Fruit("Banana", 15);
        // @SuppressWarnings({ "rawtypes", "unchecked" })
        // Basket<Fruit> basketFruit = new Basket(fruit);
        // System.out.println(basketFruit.getELement().getName() + " " + basketFruit.getELement().getQuantity());

        // Vegetable vegetable = new Vegetable("Pommes de terre");
        // @SuppressWarnings({ "rawtypes", "unchecked" })
        // Basket<Vegetable> basketVegetable = new Basket(vegetable);
        // System.out.println(basketVegetable.getELement().getName() + " " + basketVegetable.getELement().getColor());

    //    ArrayList<Fruit> fruits = new ArrayList<Fruit>();

    //    Fruit fruit1 = new Fruit("Pomme", 23);
    //    fruits.add(fruit1);

    //    Fruit fruit2 = new Fruit("Raisin", 12);
    //    fruits.add(fruit2);
       
    //    Fruit fruit3 = new Fruit("Banane", 44);
    //    fruits.add(fruit3);

    //    printList(fruits);

    //    ArrayList<Vegetable> vegetables = new ArrayList<Vegetable>();

    //    Vegetable vegetable1 = new Vegetable("Poireau");
    //    vegetables.add(vegetable1);

    //    Vegetable vegetable2 = new Vegetable("Oignon");
    //    vegetables.add(vegetable2);

    //    Vegetable vegetable3 = new Vegetable("Carrote");
    //    vegetables.add(vegetable3);

    //    printList(vegetables);

    // System.out.print("Afficher la date depuis 1er janvier 1970 : ");
    // LocalDate epoch = LocalDate.EPOCH;
    // System.out.println(epoch);

    // System.out.print("Afficher la date actuel : ");
    // LocalDate now = LocalDate.now();
    // System.out.println(now);

    // System.out.print("Afficher la date entrée par l'utilisateur : ");
    // LocalDate ofDate = LocalDate.of(1997, 12, 9);
    // System.out.println(ofDate);

    // System.out.print("Afficher la date en format plus lisible : ");
    // DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    // String date = ofDate.format(dateTimeFormatter);
    // System.out.println(date);

    // System.out.print("Afficher la date, l'heure et le décalage horaire : ");
    // LocalTime ofTime = LocalTime.of(14, 29, 59);
    // ZoneId ofZoneId = ZoneId.of("GMT+2");
    // ZonedDateTime ofZonedDateTime = ZonedDateTime.of(ofDate, ofTime, ofZoneId);

    // System.out.println(ofZonedDateTime);
    
    // System.out.print("Afficher l'année : ");
    // System.out.println(ofDate.getYear());

    // System.out.print("Afficher le mois : ");
    // System.out.println(ofDate.getMonthValue());

    // System.out.print("Afficher le jour : ");
    // System.out.println(ofDate.getDayOfMonth());

    // System.out.print("Afficher le mois additionné : ");
    // ofDate = ofDate.plusMonths(3);
    // System.out.println(ofDate);

    // System.out.print("Afficher la durée : ");
    // Duration duration = Duration.ofHours(3).plusMinutes(30);
    // System.out.println(duration);

    // MainApp task = new MainApp();
    // task.start();
    // MainApp task2 = new MainApp();
    // task2.start();
    // task.join();
    // task2.join();

    // System.out.println("Tous les traitements sont finis ... ");

    ExecutorService executor = Executors.newCachedThreadPool();

    Runnable task1 = () ->
    {
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    };

    executor.execute(task1);

    Runnable task2 = () ->
    {
        for (int i = 5; i <= 10; i++) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    };

    executor.execute(task2);

    executor.shutdown();

    }

        // public static void printTab (int [][] tableaux)
        // {
        //     for (int [] i : tableaux) {
        //         for (int j : i) {
        //             System.out.print(j + "\t");
        //         }
        //         System.out.println("\n");
        //     }
        // }

    // public static int sum(int a, int b)
    // {
    //     return a + b;
    // }

    // public static double sum(double a, double b)
    // {
    //     return a + b;
    // }
}