// package com.usermanagemnt;

// public class Main {
    
// }
package com.usermanagement;

import com.usermanagement.dao.*;
import com.usermanagement.model.User;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserDao userDao = new UserDaoImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add User");
            System.out.println("2. View User");
            System.out.println("3. View All Users");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:

                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Email: ");
                    String email = sc.next();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    userDao.addUser(new User(name, email, age));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    while (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a numeric ID.");
                    sc.next(); // discard invalid input
                    System.out.print("Enter ID: ");
                    }
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    User user = userDao.getUserById(id);
                    if (user != null) {
                    System.out.println("User Found:");
                    System.out.println(
                    "ID: " + user.getId() +
                    ", Name: " + user.getName() +
                    ", Email: " + user.getEmail() +
                    ", Age: " + user.getAge()
                    );
                    } else {
                    System.out.println("User not found");
                    }
                    break;

                case 3:
                    userDao.getAllUsers().forEach(u ->
                            System.out.println(u.getId() + " " + u.getName()));
                    break;

                case 4:
                    System.out.print("ID: ");
                    int uid = sc.nextInt();
                    System.out.print("New Name: ");
                    String newName = sc.next();
                    System.out.print("New Email: ");
                    String newEmail = sc.next();
                    System.out.print("New Age: ");
                    int newAge = sc.nextInt();
                    userDao.updateUser(new User(uid, newName, newEmail, newAge));
                    break;

                case 5:
                    System.out.print("ID: ");
                    int delId = sc.nextInt();
                    userDao.deleteUser(delId);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}