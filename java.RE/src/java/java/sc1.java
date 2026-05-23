import java.sql.SQLOutput;

public class sc1
{
    public static void main (String args[])
    {
        String str1="075647E346";
        System.out.println(str1.matches("[0-9A-F]+"));
    }
}


class sc2
{
    public static void main (String args[])
    {
        String str2="28/11/";
        System.out.print(str2.matches("[0-3][0-9]/[0-1][1-9]/[0-9]{4}"));
    }
}

class SCString {
    //Cheking if a string is Binary number
    public static void main(String[] args) {
        int b = 100110010;

        String str = String.valueOf(b);

        System.out.println(str.matches("[01]+"));


    }
//REMOVE ALL SPECIAL CHRACTERS FROM STRING

    public static void main(String[] args) {

        String str = "a!B@c#1$2%3";

        str = str.replaceAll("[^a-zA-Z0-9]", "");

        System.out.println(str);


    }

    //Counting words in a String
    class word {


        public static void main(String[] args) {


            String str = "      abc     def     gh   ijk    ";

            str = str.replaceAll("\\s+", " ").trim();

            String words[] = str.split("\\s");

            System.out.println(words.length);


        }
    }
}