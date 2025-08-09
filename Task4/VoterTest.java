// Custom Exception (Checked Exception)
class InvalidVoterAgeException extends Exception {
    public InvalidVoterAgeException(String message) {
        super(message);
    }
}

class Voter {
    int voterId;
    String name;
    int age;

    // Parameterized Constructor
    public Voter(int voterId, String name, int age) throws InvalidVoterAgeException {
        if (age < 18) {
            throw new InvalidVoterAgeException("invalid age for voter");
        }
        this.voterId = voterId;
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Voter ID: " + voterId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class VoterTest {
    public static void main(String[] args) {
        try {
            // Valid voter
            Voter v1 = new Voter(101, "Arun", 25);
            v1.display();

            // Invalid voter (age < 18)
            Voter v2 = new Voter(102, "Kumar", 16);
            v2.display();

        } catch (InvalidVoterAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
