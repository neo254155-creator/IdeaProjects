class product {

    private int item_no;
    private String name;
    private int price;
    private int quantity;

    public product() {
        quantity = 0;
        name = "xxx";

    }

    public product(int p, int q, String n, int i) {
        price = p;
        quantity = q;
        item_no = i;
        name = n;
    }

    public int getPrice() {
        return price;

    }

    public int getQuantity() {
        return quantity;

    }

    public String getName() {
        return name;

    }

    public int getItem() {
        return item_no;
    }

    public void setPrice(int p) {
        if (price >= 0)
            price = p;
        else
            price = p;

    }

    public void setQuantity(int q) {
        if (quantity >= 1)

            quantity = q;
        else
            quantity = 0;

    }



}

class pro {
    public static void main (String args[]){
        product pr=new product(599,8,"PRO",8888);
        System.out.println("price is " + pr.getPrice());
        System.out.println("quantity is " + pr.getQuantity());

        System.out.println("item no " + pr.getItem());

    }
}


