public class Main {
    public static void main(String[] args) {
        // Задача 1.
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);

        // Задача 2.
        String fullNameUpper = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullNameUpper);

        // Задача 3.
        String fullNameWithYo = "Иванов Семён Семёнович";
        String fullNameWithoutYo = fullNameWithYo.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника — " + fullNameWithoutYo);
    }
}