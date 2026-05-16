import java.util.Scanner;

class Store {

    String storeName;
    Department[] departments;
    int count = 0;

    public Store(String storeName, int size) {

        this.storeName = storeName;
        departments = new Department[size];
    }

    class Department {

        String name;
        String products;
        String services;
        String location;

        public Department(String name,
                          String products,
                          String services,
                          String location) {

            this.name = name;
            this.products = products;
            this.services = services;
            this.location = location;
        }

        public void showInfo() {

            System.out.println("\nDepartment: " + name);
            System.out.println("Products: " + products);
            System.out.println("Services: " + services);
            System.out.println("Location: " + location);
        }
    }

    public void addDepartment(Department d) {

        departments[count] = d;
        count++;

        System.out.println("Department added.");
    }

    public void showAllDepartments() {

        System.out.println("\nSTORE: " + storeName);

        for (int i = 0; i < count; i++) {

            departments[i].showInfo();
        }
    }

    public void searchByName(String searchName) {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (departments[i].name.equalsIgnoreCase(searchName)) {

                departments[i].showInfo();
                found = true;
            }
        }

        if (!found) {

            System.out.println("Department not found.");
        }
    }

    public void searchByProduct(String product) {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (departments[i].products
                    .toLowerCase()
                    .contains(product.toLowerCase())) {

                departments[i].showInfo();
                found = true;
            }
        }

        if (!found) {

            System.out.println("Product not found.");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter store name: ");
        String storeName = scanner.nextLine();

        System.out.print("Enter number of departments: ");
        int size = scanner.nextInt();

        scanner.nextLine();

        Store store = new Store(storeName, size);

        for (int i = 0; i < size; i++) {

            System.out.println("\nDepartment #" + (i + 1));

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Products: ");
            String products = scanner.nextLine();

            System.out.print("Services: ");
            String services = scanner.nextLine();

            System.out.print("Location: ");
            String location = scanner.nextLine();

            Store.Department dep =
                    store.new Department(
                            name,
                            products,
                            services,
                            location
                    );

            store.addDepartment(dep);
        }

        store.showAllDepartments();

        System.out.print(
                "\nEnter department name to search: ");

        String depName = scanner.nextLine();

        store.searchByName(depName);

        System.out.print(
                "\nEnter product to search: ");

        String product = scanner.nextLine();

        store.searchByProduct(product);

        scanner.close();
    }
}