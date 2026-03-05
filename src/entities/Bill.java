package entities;

public class Bill {
    public char gender;
    public int beer;
    public int barbecue;
    public int softDrink;

    public double feeding(){
        return (beer * 5) + (barbecue * 7) + (softDrink * 3);
    }

    public double ticket(){
        int value = 0;
        if (gender == 'F') {
            value = 8;
        }
        if (gender == 'M') {
            value = 10;
        }
        return value;
    }

    public double cover() {
        int value;
        if (feeding() > 30) {
            value = 0;
        } else {
            value = 4;
        }
        return value;
    }

    public double total() {
        return feeding() + cover() + ticket();
    }

    @Override
    public String toString(){
        String resultCovert;
        if (cover() == 0 ) {
            resultCovert = "\nIsento de Couvert";
        } else {
            resultCovert = "\nCovert = R$ " + cover();
        }

        return
                "\nRELATÓRIO:"
                + "\nConsumo = R$ " + feeding()
                + resultCovert
                + "\nIngresso = R$ " + ticket()
                + "\n"
                + "Valor a pagar = R$ " + total();
    }

}
