using System;
namespace funkcjaK;

public class FunkcjaKwadratowa
{
    public double a { get; }
    public double b { get; }
    public double c { get; }

    // Konstruktor
    public FunkcjaKwadratowa(double a, double b, double c)
    {
        if (a == 0)
            throw new ArgumentException("Blad funkcji kwadratowej");

        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Delta
    public double Delta()
    {
        return b * b - 4 * a * c;
    }

    // Rozwiazanie
    public double[] Rozwiazanie()
    {
        double delta = Delta();

        if (delta > 0)
        {
            double x1 = (-b - Math.Sqrt(delta)) / (2 * a);
            double x2 = (-b + Math.Sqrt(delta)) / (2 * a);
            return new double[] { x1, x2 };
        }
        else if (delta == 0)
        {
            double x0 = -b / (2 * a);
            return new double[] { x0 };
        }
        else
        {
            return new double[0];
        }
    }
}
