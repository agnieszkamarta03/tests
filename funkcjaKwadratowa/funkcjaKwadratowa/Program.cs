using System;
using funkcjaK;

public class Program
{
    public static void Main()
    {
        Console.WriteLine("Podaj kolejno a, b, c:");

        Console.Write("a = ");
        double a = double.Parse(Console.ReadLine());

        Console.Write("b = ");
        double b = double.Parse(Console.ReadLine());

        Console.Write("c = ");
        double c = double.Parse(Console.ReadLine());

        try
        {
            FunkcjaKwadratowa f = new FunkcjaKwadratowa(a, b, c);
            double delta = f.Delta();
            Console.WriteLine($"Delta = {delta}");

            double[] rozw = f.Rozwiazanie();

            if (rozw.Length == 2)
                Console.WriteLine($"Dwa rozwiązania: x1 = {rozw[0]}, x2 = {rozw[1]}");
            else if (rozw.Length == 1)
                Console.WriteLine($"Jedno rozwiązanie: x0 = {rozw[0]}");
            else
                Console.WriteLine("Brak rozwiązań");
        }
        catch (ArgumentException ex)
        {
            Console.WriteLine($"Błąd: {ex.Message}");
        }
    }
}
