


class HondaCity {
    static long price = 10;
    int a, b;


    static double OnRoadPrice(String city) {
        switch (city) {
            case "Delhi":
                System.out.println("Delhi");
                return price + price * 0.1;

            case "Mumbai":
                System.out.println("Mumbai");
                return price + price * 0.09;
            default: {
                System.out.println("invalid");
                return 0;

            }
        }

    }


    class test {
        public static void main(String args[]) {
            System.out.println(HondaCity.price);   // static metod can call by the class without creating object
        }

    }
}







