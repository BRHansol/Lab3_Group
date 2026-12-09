public class FizzBuzzRule {

    // ===== เงื่อนไข Fizz: ผลคูณของ 3 =====
    public boolean isFizz(int number) {
        return number % 3 == 0;
    }

    // ===== เงื่อนไข Buzz: ผลคูณของ 5 =====
    public boolean isBuzz(int number) {
        return number % 5 == 0;
    }

    public String convert(int number) {
        if (isFizzBuzz(number))
            return "FizzBuzz";
        if (isFizz(number))
            return "Fizz";
        if (isBuzz(number))
            return "Buzz";
        return String.valueOf(number);
    }

        // ===== เงื่อนไข FizzBuzz: ผลคูณของทั้ง 3 และ 5 =====
    public boolean isFizzBuzz(int number) {
        return isFizz(number) && isBuzz(number);
    }

    public static void main(String[] args) {
        FizzBuzzRule fb = new FizzBuzzRule();
        for (int i = 1; i <= 100; i++) {
            System.out.println(fb.convert(i));
        }
    }
}