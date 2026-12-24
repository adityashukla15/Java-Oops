//An Enum (Enumeration) is a special data type used to define a fixed set of constants.

enum Days {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}

public class Enums{
    public static void main(String[] args) {
        Days today=Days.MONDAY;
         System.out.println("Today is: " + today);
        if (today == Days.MONDAY) {
            System.out.println("It's the first working day");
        }
    }
}

//When you have a fixed set of values, such as days, months, traffic lights, payment status or order status. use enum