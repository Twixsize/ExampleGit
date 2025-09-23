import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Human {
    private Set<String> list = new HashSet<>();

    public void addNumbers(String phoneNumbers) {
        list.add(phoneNumbers);
    }
    public void addNumbers(Set<String> phoneNumbers) {
        list.addAll(phoneNumbers);
    }
    public void addNumbers(Set<String> phoneNumber ,String... allowedCountryCode) {
        for (String phoneNumbers : phoneNumber) {
            for (String countryCode : allowedCountryCode) {
if(phoneNumbers.startsWith(countryCode)) {
    list.add(phoneNumbers);
}
            }
        }

    }

    @Override
    public String toString() {
        return "Human{" +
                "list=" + list +
                '}';
    }
}
