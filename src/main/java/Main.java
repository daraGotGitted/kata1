import ulpgc.software.Person;

public class Main {
    public void main() {
        Person p = new Person(1, "Jose", 20);
        System.out.printf("Persona de nombre %s y de edad %d", p.name(), p.age());
    }
}
