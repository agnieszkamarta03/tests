using NUnit.Framework;
using funkcjaK;

namespace TestProject1
{
    public class Tests
    {
        [SetUp]
        public void Setup() { }

        [Test]
        public void Delta_Prawidlowo_Obliczona()
        {
            var f = new FunkcjaKwadratowa(1, -3, 2);
            double wynik = f.Delta();
            Assert.AreEqual(1, wynik);
        }
        [Test]
        public void Funkcja_Dwa_Rozwiazania()
        {
            var f = new FunkcjaKwadratowa(1, 6, 8);
            double[] wynik = f.Rozwiazanie();

        
            Assert.AreEqual(2, wynik.Length);
        }

        [Test]
        public void Delta_Prawidlowo_Obliczona_2()
        {
            var a = 1;
            var b = 6;
            var c = 8;
            var f = new FunkcjaKwadratowa(a, b, c);

            double wynik = f.Delta();

            double oczekiwana = b * b - 4 * a * c;
            Assert.AreEqual(oczekiwana, wynik);
        }

        [Test]
        public void Funkcja_Jedno_Rozwiazanie()
        {
            var f = new FunkcjaKwadratowa(1, 2, 1);
            double[] wynik = f.Rozwiazanie();


            Assert.AreEqual(1, wynik.Length);
        }
        [Test]
        public void Funkcja_Brak_Rozwiazan()
        {
            var f = new FunkcjaKwadratowa(1, 2, 3);
            double[] wynik = f.Rozwiazanie();


            Assert.AreEqual(0, wynik.Length);
        }
        [Test]
        public void Konstruktor_Exception()
        {
            Assert.Throws<ArgumentException>(() => new FunkcjaKwadratowa(0, 1, 1));
        }

        [Test]
        public void Konstruktor_Exception_2()
        {
            Assert.Throws<ArgumentException>(() => new FunkcjaKwadratowa(0, -1, -1));
        }


    }
}
