package edu.kit.kastel;

public class QuadraticFunction {
    private final double a;
    private final double b;
    private final double c;

    
    public QuadraticFunction(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() {
        return a;
    }
    
    public double getB() {
        return b;
    }
    
    public double getC() {
        return c;
    }

    public double eval(double x) {
        return a * Math.pow(x, 2) + b * x + c;
    }

    public double extremePoint() {
        return -b / (2 * a);
    }

    public QuadraticFunction shiftedAlongXBy(double deltax) {
        double newB = this.b - 2 * this.a * deltax;
        double newC = this.a * Math.pow(deltax, 2) - this.b * deltax + deltax;
        QuadraticFunction newF= new QuadraticFunction(this.a, newB, newC);
        return newF;
    }

    public QuadraticFunction shiftedAlongYBy(double deltay) {
        double newC = this.c + deltay;
        QuadraticFunction newF= new QuadraticFunction(this.a, this.b, newC);
        return newF;
    }

    @Override
    public String toString() {
        return this.a + "*x^2 + " + this.b + "x + " + this.c;
    }
}
