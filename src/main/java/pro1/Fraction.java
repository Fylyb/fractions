package pro1;

public class Fraction {
    private long n;
    private long d;

    public Fraction(long n, long d) {
        long gcd = Math.abs(NumericUtils.gcd(n, d));

        if (d < 0) {
            this.n = -n / gcd;
            this.d = -d / gcd;
        } else {
            this.n = n / gcd;
            this.d = d / gcd;
        }
    }

    public Fraction add(Fraction other) {
        long newN = (this.n * other.d) + (other.n * this.d);
        long newD = (this.d * other.d);
        return new Fraction(newN, newD);
    }

    public static Fraction parse(String s) {
        s = s.replace(" ", "");

        if (s.contains("+")) {
            String[] parts = s.split("\\+");
            Fraction result = new Fraction(0, 1);

            for (String part : parts) {
                result = result.add(Fraction.parse(part));
            }
            return result;
        }

        if(s.contains("/")) {
            String[] parts = s.split("/");
            long nu =  Long.parseLong(parts[0]);
            long du =  Long.parseLong(parts[1]);
            return new Fraction(nu, du);
        }

        if(s.contains("%")) {
            long per = Long.parseLong(s.replace("%", ""));
            return new Fraction(per, 100);
        }

        return new Fraction(Long.parseLong(s), 1);
    }

    @Override
    public String toString() {
        return n + " / " + d;
    }
}
