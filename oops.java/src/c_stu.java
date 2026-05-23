 class c_stu {
    public int roll_no;
    public String name;
    public String course;
    public int m1, m2, m3;

    public int total() {
        return m1 + m2 + m3;
    }

    public double average() {
        return (m1 + m2 + m3) / 3.0;

    }


    public String details() {
        return "Name: " + name + ", Roll no: " + roll_no + ", Course: " + course;


    }
}
        class student{

        public static void main(String arg[]) {
            c_stu T = new c_stu();

            

            T.m1 = 99;
            T.m2 = 98;
            T.m3 = 90;
            T.name = "ADITYA";
            T.roll_no = 20;
            T.course = "Btech";

            System.out.println("Total Marks: " + T.total());
            System.out.println("Average Marks: " + T.average());
            System.out.println(T.details());


        }


    }

