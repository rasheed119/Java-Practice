
interface DiscountStrategy{
    double applyDiscount(double price);
}

class NoDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double price){
        return price;
    }
}

class SeasonalDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double price){
        return price * 0.9;
    }
}

class MemberDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double price){
        return price * 0.8;
    }
}

class ShoppingCart {
    final private DiscountStrategy discountStrategy;
    final private double price;

    ShoppingCart(double price, DiscountStrategy discountStrategy){
        this.discountStrategy = discountStrategy;
        this.price = price;
    }

    double finalPrice(){
        return discountStrategy.applyDiscount(price);
    }
}

public class Main {
    public static void main(String[] args) {
        ShoppingCart sc = new ShoppingCart(2000,new MemberDiscount());

        System.out.print(sc.finalPrice());
    }
}