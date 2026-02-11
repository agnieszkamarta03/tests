## Scenariusze testowe dla Rossmann

## Przypadek: Bezpłatna dostawa

| Numer kroku | Akcja użytkownika | Wartość oczekiwana |
| :---: | :--- | :--- |
| 1 | Otwórz stronę `https://www.rossmann.pl` | Strona `https://www.rossmann.pl` zostaje załadowana |
| 2 | Kliknij kategorię „perfumy” | Wyświetla się podstrona zawierająca perfumy |
| 3 | Kliknij na listę ze sposobami sortowania ofert | Lista ze sposobami sortowania się rozwija |
| 4 | Wybierz sortowanie malejące | Na samej górze pokazują się najdroższe oferty perfum |
| 5 | Kliknij na pierwszą ofertę | Wyświetla się oferta najdroższych perfum |
| 6 | Dodaj przedmiot do koszyka używając czerwonego przycisku ,,Dodaj do koszyka" | Przedmiot zostaje dodany do koszyka |
| 7 | Przejdź do koszyka klikając przycisk w prawym górnym rogu | Wyświetla się koszyk z wybranym przedmiotem |

---

**Asercje**
* W koszyku jest informacja o darmowej dostawie


## Przypadek: Poprawne dodawanie produktów do koszyka

| Numer kroku | Akcja użytkownika | Wartość oczekiwana |
| :---: | :--- | :--- |
| 1 | Otwórz stronę `https://www.rossmann.pl` | Strona `https://www.rossmann.pl` zostaje załadowana |
| 2 | Kliknij kategorię ,,Makijaż i paznokcie" | Wyświetla się podstrona zawierająca makijaż i produkty do paznokci |
| 3 | Kliknij na pierwszą ofertę | Wyświetla się strona z pierwszą ofertą |
| 4 | Kliknij na znak plusa w liczniku ilości produktu | Licznik pokazuje cyfrę 2 |
| 5 | Kliknij na znak plusa w liczniku ilości produktu | Licznik pokazuje cyfrę 3
| 6 | Kliknij w czerwony przycisk "Dodaj do koszyka" | Produkty dodane do koszyka, w koszyku znajdują się trzy produkty |
| 7 | Wybierz pierwszy produkt z kategorii ,,Więcej z kategorii..." | Wyświetla się strona z nowym produktem |
| 8 | Kliknij w czerwony przycisk "Dodaj do koszyka" | Produkt dodany do koszyka, w koszyku znajdują się cztery przedmioty |
| 9 | Wybierz pierwszy produkt z kategorii ,,Więcej z kategorii..." | Wyświetla się strona z nowym produktem |
| 10 | Kliknij w czerwony przycisk "Dodaj do koszyka" | Produkt dodany do koszyka, w koszyku znajduje się pięć przedmiotów |

---

**Asercje**
* Licznik dodanych rzeczy do koszyka z górnej prawej strony pokazuje 5

## Przypadek: Zmiany podstron, kategorii

| Numer kroku | Akcja użytkownika | Wartość oczekiwana |
| :---: | :--- | :--- |
| 1 | Otwórz stronę `https://www.rossmann.pl` | Strona `https://www.rossmann.pl` zostaje załadowana |
| 2 | Kliknij kategorię ,,Makijaż i paznokcie" | Wyświetla się podstrona zawierająca makijaż i produkty do panzokci |
| 3 | Kliknij podkategorię ,,Twarz" | Wyświetla się podstrona z produktami do twarzy |
| 4 | Kliknij podkategorię ,,Podkłady do twarzy" | Wyświetla się podstrona z podkładami do twarzy |
| 5 | Kliknij kategorię ,,Perfumy" | Wyświetla się podstrona z ofertami perfum |
| 6 | Kliknij kategorię ,,Zwierzęta" | Wyświetla się podstrona z produktami dla zwierząt |
| 7 | Kliknij podkategorię ,,Koty" | Wyświetla się podstrona z produktami dla kotów |

---

**Asercje**
* Wyświetlają się produkty z kategorii Makijaż i Panzokcie > Twarz > Podkłady do twarzy
* Wyświetlają się produkty z kategorii Perfumy
* Wyświetlają się produkty z kategorii Zwierzęta > Koty
