// https://www.codewars.com/kata/582cb0224e56e068d800003c/train/java

public class KeepHydrated {
    public static int liters(double time) {
        return (int) Math.floor(time * 0.5);
    }

    public static void main(String[] args) {
        System.out.println(liters(3));
        System.out.println(liters(6.7));
        System.out.println(liters(11.8)); 
    }
}
