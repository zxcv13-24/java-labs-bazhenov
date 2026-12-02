package edu.course.lab01;

/**
 * Небольшие методы для первой лабораторной работы.
 */
public final class CourseToolkit {

    private CourseToolkit() {
        // Утилитарный класс не должен иметь экземпляров.
    }

    /**
     * Возвращает true, если число четное.
     */
    public static boolean isEven(int number) {

        return number % 2 == 0;
    }


    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) return false;
        }
        return true;
    }


    public static boolean isPalindrome(String text){
        if (text == null){
            throw new IllegalArgumentException("Строка не может быть пустой");
        }
        if (text.isEmpty()){
            return false;
        }
        int left = 0;
        int right = text.length() -1;

        while (left < right){
            if (text.charAt(left) != text.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static double average(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Массив не может быть пустым");
        }

        int sum = 0;
        for (int value : values) {
            sum += value;
        }

        return (double) sum / values.length;
    }

    /*/доп задание min/max */
    public static int maxvalue(int[] number) {
        int max = number[0];

        for (int num : number){
            if (num > max){
                max = num;
            }
        }
        return max;
    }

    public static int minvalue(int[] number) {
        int min = number[0];

        for (int num : number){
            if (num < min){
                min = num;
            }
        }
        return min;
    }
}