package ua.opnu;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EasyTasks {

    public static void main(String[] args) {
        EasyTasks tasks = new EasyTasks();
        System.out.println(tasks.doubling(List.of(1, 2, 3)));
        System.out.println(tasks.flatten(List.of("John Wick", "Peter Parker")));
    }

    public List<Integer> doubling(List<Integer> nums) {
        return nums.stream().map(n -> Math.multiplyExact(n, 2)).toList();
    }

    public List<Integer> square(List<Integer> nums) {
        return nums.stream().map(n -> Math.multiplyExact(n, n)).toList();
    }

    public List<String> moreY(List<String> strings) {
        return strings.stream().map(s -> "y" + s + "y").toList();
    }

    public List<Integer> noNeg(List<Integer> nums) {
        return nums.stream().filter(n -> n >= 0).toList();
    }

    public List<Integer> no9(List<Integer> nums) {
        return nums.stream().filter(n -> n % 10 != 9 && n % 10 != -9).toList();
    }

    public List<String> noZ(List<String> strings) {
        return strings.stream().filter(s -> !s.contains("z")).toList();
    }

    public List<String> refinedStrings(List<String> strings) {
        return strings.stream().distinct()
                .sorted(Comparator.comparingInt(String::length).reversed()).toList();
    }

    public List<String> flatten(List<String> strings) {
        return strings.stream().flatMap(s -> Arrays.stream(s.strip().split(" +")))
                .filter(s -> !s.isEmpty()).toList();
    }

}
