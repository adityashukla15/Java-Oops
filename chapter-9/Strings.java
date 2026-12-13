import java.util.*;
public class Strings{
    public static void main(String args[]){
        String name="Aditya";
        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.charAt(1));//which character at this index
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        String sentence="I love Java";
        System.out.println(sentence.contains("java"));
        String language="Java Programming";
        System.out.println(language.startsWith("java"));
        System.out.println(language.endsWith("Programming"));
        System.out.println(language.replace("Java","Python"));
        System.out.println(language.trim());
        StringBuilder sb=new StringBuilder("Java");
        sb.append("Programming");
        System.out.println(sb);

    }
}