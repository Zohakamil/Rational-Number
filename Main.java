public class Main {
    public static void main(String[] args) {

        RationalNumber r1 = new RationalNumber(1, 2);
        RationalNumber r2 = new RationalNumber(3, 4);

        RationalNumber sum=r1.add(r2);
        RationalNumber prod=r1.multiply(r2);
        RationalNumber diff=r1.subtract(r2);
        RationalNumber div=r1.divide(r2);
        System.out.println(sum.toString());
        System.out.println(diff.toString());
        System.out.println(div.toString());
        System.out.println(prod.toString());
        System.out.println(r1.toString());
    }
}
