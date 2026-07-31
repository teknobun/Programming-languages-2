public class RationalNumber implements Comparable<RationalNumber> {
    private int numerator;
    private int denominator;

    public RationalNumber(int numer, int denom) {
        if (denom == 0) denom = 1;
        this.numerator = numer;
        this.denominator = denom;
    }


    @Override
    public int compareTo(RationalNumber other) {
        double TOLERANCE = 0.0001;


        double thisValue = (double) numerator / denominator;
        double otherValue = (double) other.numerator / other.denominator;

        // Compare using the tolerance
        if (Math.abs(thisValue - otherValue) < TOLERANCE) {
            return 0; // Effectively equal
        } else if (thisValue < otherValue) {
            return -1; // This object is smaller
        } else {
            return 1; // This object is larger
        }
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}