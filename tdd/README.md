SYSTEM REZERWACJI MIEJSC



Założenia ogólne:

System obsługuje jedną, stałą salę kinową. Sala ma określoną liczbę rzędów i miejsc w każdym rzędzie. Miejsca są identyfikowane przez numer rzędu i numer miejsca w rzędzie. Rezerwacje są obsługiwane na poziomie pojedynczego miejsca.



Założenia funkcjonalności:

-Rezerwacja miejsca (reserveSeat):

&nbsp;	Użytkownik podaje numer rzędu i numer miejsca.

&nbsp;	System sprawdza, czy miejsce istnieje i czy jest dostępne.

&nbsp;	Jeśli miejsce jest dostępne, zostaje zarezerwowane.



-Sprawdzenie dostępnych miejsc (getAvailableSeats):

&nbsp;	System zwraca listę wszystkich miejsc, które nie są aktualnie zarezerwowane.

&nbsp;	(Opcjonalnie) przyjmować filtr, np. numer rzędu, aby pokazać dostępne miejsca tylko w danym rzędzie.



-Sprawdzenie konkretnego miejsca (isSeatAvailable):

&nbsp;	Użytkownik podaje numer rzędu i numer miejsca.

&nbsp;	System informuje, czy dane miejsce jest wolne, czy zajęte.



-Anulowanie rezerwacji miejsca (cancelReservation):

&nbsp;	Użytkownik podaje numer rzędu i numer miejsca.

&nbsp;	System sprawdza, czy miejsce istnieje i czy jest aktualnie zarezerwowane.

&nbsp;	Jeśli miejsce jest zarezerwowane, rezerwacja zostaje anulowana.

&nbsp;	Jeśli miejsce jest wolne lub nie istnieje, system informuje o tym użytkownika.



Klasy:

Seat

&nbsp;	pola: row, number

&nbsp;	metody: equals/hash, toString



Sala Kinowa:

&nbsp;	pola:kolekcja zajętych miejsc, rows, seats per row

&nbsp;	metody: isSeatAvaiable, reserveSeat,cancelReservation, getAvailableSeats



ReservationService - rzucanie wyjątków, logika

metody zgodne z klasą Sala Kinowa



Enum - reserved, free

