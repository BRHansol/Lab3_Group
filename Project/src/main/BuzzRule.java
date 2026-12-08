package main;
public class BuzzRule {
    public String apply(int number) {
        if (number % 5 == 0) {
            return "Buzz";
        }
        return "";
    }
}
