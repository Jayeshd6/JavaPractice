package stage2_2;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Address class
class Address {
    private String city;
    private String state;
    private Boolean primary;

    public Address(String city, String state, Boolean primary) {
        this.city = city;
        this.state = state;
        this.primary = primary;
    }

    public String getCity() {
        return city;
    }

    public boolean isPrimary() {
        return primary;
    }
}

// 2. User class
class User {

    private int id;
    private String name;
    private List<Address> addresses;

    public User(int id, String name, List<Address> addresses) {
        this.id = id;
        this.name = name;
        this.addresses = addresses;
    }

    public int getId() {
        return id;
    }

    public Optional<List<Address>> getAddresses() {
        return Optional.ofNullable(addresses);
    }
}

class UserService {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    // Find user by id
    public Optional<User> find_UserID(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst();

    }

    public String getPrimaryShippingcity(int user_id) {
        return find_UserID(user_id)
                .flatMap(User::getAddresses)
                .flatMap(
                        addresses -> addresses.stream().filter(Address::isPrimary).findFirst()
                                .map(Address::getCity)

                )
                .filter(city -> !city.isBlank())
                .orElseThrow(() -> new RuntimeException("Primary shipping city not found"));
    }

}

public class Main {
    public static void main(String[] args) {
        UserService service = new UserService();

        // Create user 1
        User user1 = new User(
                101,
                "Jayesh",
                List.of(
                        new Address("Pune", "Maharashtra", true),
                        new Address("Mumbai", "Maharashtra", false)));

        // Create user 2
        User user2 = new User(
                102,
                "Rahul",
                List.of(
                        new Address("Delhi", "Delhi", true)));

        // Add users to UserService
        service.addUser(user1);
        service.addUser(user2);

        // retrive primary shipping address

        try {
            String city = service.getPrimaryShippingcity(101);
            System.out.println("Primary Shipping City: " + city);

        } catch (RuntimeException e) {
            System.out.println("Error" + e.getMessage());
            ;
        }
    }
}

/*
 * 
 * options are java container that may or may not contain a value
 * it helps to avoid NullPointerException
 * 
 * 
 * Without Optional:
 * String city = user.getAddress().getCity();
 * If user or address is null, the program can crash
 * 
 * With Optional:
 * Optional<String> city = Optional.ofNullable(user.getAddress())
 * .map(Address::getCity);
 * We can safely handle missing values.
 * 
 * 
 * Optional.of()
 * Non-null value
 * "Jayesh" → Optional[Jayesh]
 * Null value
 * null → NullPointerException
 * 
 * 
 * Optional.ofNullable()
 * Non-null value
 * "Jayesh" → Optional[Jayesh]
 * Null value
 * null → Optional.empty
 * 
 * 
 * In Java, Optional.map() is used to transform the value inside an Optional
 * into another value,
 * without manually checking whether the original value is null.
 * 
 * Without map():
 * String value = name.orElse("");
 * int length = value.length();
 * System.out.println(length);
 * 
 * 
 * With map():
 * Optional<Integer> length = name.map(String::length);
 * System.out.println(length);
 * 
 * 
 * Output:
 * Optional[6]
 * 
 * 
 * What happened?
 * 1. map() takes the value inside Optional.
 * 2. Calls String.length() on it.
 * 3. Stores the result inside a new Optional.
 * How map() works
 * Optional["Jayesh"]
 * 
 * map(String::length)
 * 
 * Optional[6]
 * 
 * 
 * 2. What if Optional is empty?
 * Consider:
 * Optional<String> name = Optional.empty();
 * 
 * Optional<Integer> length = name.map(String::length);
 * 
 * System.out.println(length);
 * 
 * 
 * Output:
 * Optional.empty
 * 
 * 
 * Notice that String.length() is never executed.
 * map() automatically handles the empty Optional.
 * This is why it helps prevent NullPointerException when working with Optional
 * values.
 * 
 * 
 * 
 * What is flatMap() in Java Optional?
 * flatMap() is used when the function you are applying already returns an
 * Optional.
 * 
 * 
 * orElseThrow()
 * Returns the value if present. Otherwise, throws an exception.
 * 
 * 
 * Concept Purpose
 * Optional<T> Handle missing values
 * ofNullable() Handle possible null
 * map() Transform a value
 * flatMap() Chain Optional-returning methods
 * filter() Apply conditions
 * orElseThrow() Throw exception if empty
 * findFirst() Retrieve first matching element
 * Method Reference Address::getCity
 */
