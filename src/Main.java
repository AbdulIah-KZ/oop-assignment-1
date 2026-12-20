import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int s : sizes) {
            room.addLocker(s);
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equals("exit")) {
                break;
            }

            String[] words = line.split("\\s+");

            try {
                if (words[0].equals("put")) {
                    if (words.length != 3) {
                        System.out.println("Error: use 'put <name> <bagSize>'");
                        continue;
                    }
                    String name = words[1];
                    int bagSize = Integer.parseInt(words[2]);
                    Student student = new Student(name, bagSize);
                    Locker assigned = room.put(student);
                    System.out.println(name + " -> locker " + assigned.getNumber() + " (" + assigned.getSize() + " l)");

                } else if (words[0].equals("take")) {
                    if (words.length != 2) {
                        System.out.println("Error: use 'take <name>'");
                        continue;
                    }
                    Locker freed = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + freed.getNumber());

                } else if (words[0].equals("where")) {
                    if (words.length != 2) {
                        System.out.println("Error: use 'where <name>'");
                        continue;
                    }
                    Locker found = room.where(words[1]);
                    System.out.println(words[1] + ": locker " + found.getNumber());

                } else if (words[0].equals("status")) {
                    System.out.print(room.getStatus());

                } else if (words[0].equals("report")) {
                    System.out.print(room.getReport());

                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: bag size must be a number");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}