import java.util.Arrays;

public class Polynomial {
    private String expression;
    private String[] terms;
    private String[] operators;
    private double[] coefficients;
    private double[] powers;
    private double degree;
    private double[] roots;
    private char[] variables;

    public Polynomial(String expression) {
        this.expression = expression;
        terms = expression.split("[()*/+-]");
        operators = expression.split("([^()*/+-])*");
        coefficients = new double[terms.length];
        for (int i = 0; i < terms.length; i++)
            coefficients[i] = Double.parseDouble(terms[i].split("(?![+-]?([0-9]*[.])?([0-9]+)).")[0]);
        powers = new double[coefficients.length];
        for (int i = 0; i < terms.length; i++)
            if (terms[i].split("(?![+-]?([0-9]*[.])?([0-9]+)).").length > 1)
                powers[i] = Double.parseDouble(terms[i].split("(?![+-]?([0-9]*[.])?([0-9]+)).")[2]);
            else powers[i] = 1;
        degree = powers[0];
    }

    public static String ArrayToString(double[] array) {
        StringBuilder result = new StringBuilder();
        result.append('[');
        for (int i = 0; i < array.length ; i++)
            if (i != array.length - 1)
                result.append(array[i]).append(", ");
            else
                result.append(array[i]);
        result.append(']');
        return result.toString();
    }

    public static String ArrayToString(String[] array) {
        StringBuilder result = new StringBuilder();
        result.append('[');
        for (int i = 0; i < array.length ; i++)
            if (i != array.length - 1)
                result.append(array[i]).append(", ");
            else
                result.append(array[i]);
        result.append(']');
        return result.toString();
    }

    public String getCoefficients() {
        return ArrayToString(coefficients);
    }
    public String getTerms() {
        return ArrayToString(terms);
    }

    public String getOperators() {
        return ArrayToString(operators);
    }

    public String getPowers() {
        return ArrayToString(powers);
    }

    public double getDegree() {
        return degree;
    }

    public String toString() {
        return expression;
    }

    public static void main(String[] args) {
        Polynomial myPoly = new Polynomial("-3x^3+4x^2+9");
        System.out.println(myPoly);
        System.out.println(myPoly.getTerms());
        System.out.println(myPoly.getOperators());
        System.out.println(myPoly.getCoefficients());
        System.out.println(myPoly.getPowers());
        System.out.println(myPoly.getDegree());
    }

}
