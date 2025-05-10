# Testkonzept

<!-- TOC -->
* [Testkonzept](#testkonzept)
  * [Was wird getestet?](#was-wird-getestet)
  * [Wie wird getestet?](#wie-wird-getestet)
  * [Wer wird die Tests entwickeln und ausführen?](#wer-wird-die-tests-entwickeln-und-ausführen)
  * [Wann werden die Tests entwickelt und ausgeführt?](#wann-werden-die-tests-entwickelt-und-ausgeführt)
  * [Testfälle](#testfälle)
    * [Bemerkung](#bemerkung)
    * [Äquivalenzklassen für die Klasse Seat](#äquivalenzklassen-für-die-klasse-seat)
    * [Äquivalenzklassen für die Klasse Cinema](#äquivalenzklassen-für-die-klasse-cinema)
    * [Äquivalenzklassen für die Klasse CinemaHall](#äquivalenzklassen-für-die-klasse-cinemahall)
    * [Äquivalenzklassen für die Klasse Screening](#äquivalenzklassen-für-die-klasse-screening)
    * [Äquivalenzklassen für die Klasse BookingController](#äquivalenzklassen-für-die-klasse-bookingcontroller)
    * [Äquivalenzklassen für die Klasse LandingpageController](#äquivalenzklassen-für-die-klasse-landingpagecontroller)
<!-- TOC -->

## Was wird getestet?

Getestet werden alle relevanten Code-Artefakte. Ausgenommen davon sind einfache sowie einfache Getter-/Setter-Methoden
und GUI-Klasse, da diese keine Logik beinhalten.g
Getter-/Setter welche mit einer Logik verbunden werden, sind im Testkonzept mit den entsprechenden Äquivalenzklassen
erwähnt.
Dadurch wissen wir, welche einzelnen Programmteile bereits funktionieren oder sich nicht wie erwartet verhalten.

## Wie wird getestet?

Die Unit Tests werden wir mit JUnit entwickeln. Diese Tests werden automatisiert
durchgeführt werden können. Sollten wir zu einem späteren Zeitpunkt unser Spiel erweitern,
werden die automatisierten Tests bestätigen, ob bis dahin noch alles funktioniert wie
erwartet.

## Wer wird die Tests entwickeln und ausführen?

Tests für eine spezifische Klasse oder Funktionalität sollen, wenn möglich, stets von jemand
anderem geschrieben werden. Dies soll zu einer Art Black-Box Testing führen, bei dem nur
die erwarteten Inputs, Outputs und Zustände überprüft werden, ohne die interne Struktur zu
kennen.
Durchgeführt werden die Tests dann von einem beliebigen Teammitglied.

## Wann werden die Tests entwickelt und ausgeführt?

Die Ausführung der Tests erfolgt am Ende des Entwicklungsprozesses, nachdem die Software vollständig implementiert und
integriert wurde.
Durch die Durchführung der Tests am Ende wird sichergestellt, dass die gesamte Software gründlich geprüft wird
und alle Funktionen wie erwartet arbeiten. Dies minimiert das Risiko von Fehlern und Problemen nach der Freigabe.

## Testfälle

### Bemerkung

* Da Film eine **Record-Klasse** ist, die keinerlei Logik erhält und nur die Filme abspeichert, sind keine Testfälle
  nötig.
* Die **GUI Klassen** werden nicht über automatisierte Tests getestet, da sie nur die Darstellung der Daten beinhalten
  und keine Logik.
* Die Tests werden mit Mockito und JUnit5 durchgeführt.
* Fürs Testing werden wir bei Bedarf parameterized Tests
  verwenden [siehe Beschreibung für mehr.](https://www.baeldung.com/parameterized-tests-junit-5)

### Äquivalenzklassen für die Klasse Seat

Bei diesen Testfällen wird kein Mocking verwendet, da die Klasse nur einfache Daten beinhaltet.

| Methode                       | Testfall-ID | Testfall                      | Method parameter              | Initial object state       | Expected result                                            |
|-------------------------------|-------------|-------------------------------|-------------------------------|----------------------------|------------------------------------------------------------|
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_01  | Invalid parameter             | null                          | -                          | NullPointerException, state not changed                    |
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_02  | Invalid char parameter        | "BB",4,BOOKED                 | -                          | IllegalArgumentException, row must be single character     |
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_03  | Invalid int parameter         | "B",-1,FREE                   | -                          | IllegalArgumentException, Seat Number cannot be negative   |
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_04  | Valid parameter Status Free   | "A",2,FREE                    | -                          | Seat A2 created with status FREE                           |
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_05  | Valid parameter Status Booked | "B",4,BOOKED                  | -                          | Seat B4 created with status BOOKED                         |
| `isAvailable(boolean)`        | TF_SEAT_06  | Valid return of boolean       | "FREE, true", "BOOKED, false" | row('A') and seatNumber(1) | For seat Free, return true; For seat Booked, return false. |

### Äquivalenzklassen für die Klasse Cinema

Bei diesen Testfällen wird bei fast allen Methoden, ausser beim Testfall mit der ID `TF_CINE_02` Mocking verwendet,
damit die komplette Logik
vor allem bei Erstellung von CinemaHalls, effizienter gemacht werden kann. Bei `TF_CINE_02` wird kein Mocking verwendet,
da die CinemaHalls Liste leer ist.

| Methode                                      | Testfall-ID | Testfall                                   | Method parameter                   | Initial object state | Expected result                                   |
|----------------------------------------------|-------------|--------------------------------------------|------------------------------------|----------------------|---------------------------------------------------|
| `Cinema(String, List<CinemaHall>, LOCATION)` | TF_CINE_01  | 1: Invalid name parameter                  | null                               | -                    | NullPointerException, state not changed           |
| `Cinema(String, List<CinemaHall>, LOCATION)` | TF_CINE_02  | 2: Invalid list parameter                  | "Cinema1, new ArrayList(), BUELACH | -                    | CheckedException, list is empty                   |
| `Cinema(String, List<CinemaHall>, LOCATION)` | TF_CINE_03  | 3: Valid parameters                        | "Cinema1", mocked list, BUELACH    | any                  | Cinema creation                                   |
| `findScreeningsByDate(DateTime)`             | TF_CINE_04  | 1: Invalid parameter                       | null                               | -                    | NullPointerException, state not changed           |
| `findScreeningsByDate(DateTime)`             | TF_CINE_05  | 2: Valid parameter                         | 30.08.2025                         |                      | Return films that have screenings on that date    |
| `findScreeningsByDate(DateTime)`             | TF_CINE_06  | 3: Valid parameter (no Screenings at date) | 25.11.2025                         |                      | Return empty list                                 |
| `findScreeningsByFilm(Film)`                 | TF_CINE_07  | 1: Invalid parameter                       | null                               | -                    | NullPointerException, state not changed           |
| `findScreeningsByFilm(Film)`                 | TF_CINE_08  | 2: Valid film (Screening exists)           | Valid film object                  |                      | Return list with single screening of that film    | 
| `findScreeningsByFilm(Film)`                 | TF_CINE_09  | 3: Valid film (multiple Screenings exist)  | Valid film object                  |                      | Return list with multiple screenings of that film | 
| `findScreeningsByFilm(Film)`                 | TF_CINE_10  | 4: Valid film (Screening doesn't exist)    | Valid film object                  |                      | Return empty list                                 | 

### Äquivalenzklassen für die Klasse CinemaHall

Diese Testfälle setzen konsequent Mocking für alle zu prüfenden Methoden ein, um `Seats, Screenings, Film-` und `CinemaHall`-Objekte effizient zu simulieren und somit isolierte und kontrollierte Testbedingungen zu schaffen.

| Methode                             | Testfall-ID | Testfall                             | Method parameter                    | Initial object state           | Expected result                             |
|-------------------------------------|-------------|--------------------------------------|-------------------------------------|--------------------------------|---------------------------------------------|
| `CinemaHall(int, int, List<Seat>)`  | TF_HALL_01  | Invalid int parameter                | null                                | -                              | NullPointerException, state not changed     |
| `CinemaHall(int, int, List<Seat>)`  | TF_HALL_02  | Invalid list parameters              | Collections.emptyList()             | -                              | Checked Exception                           |
| `CinemaHall(int, int, List<Seat>)`  | TF_HALL_03  | Out of range int parameter           | "-10,-1,0"                          | -                              | IndexOutOfBounds, state not changed         |
| `CinemaHall(int, int, List<Seat>)`  | TF_HALL_04  | Valid parameters                     | "5, 1, [Seat('A', 2, FREE)]"        | -                              | CinemaHall created                          |
| `addScreening(Screening)`           | TF_HALL_05  | Invalid parameter                    | null                                | hall with empty screenings     | NullPointerException, state not changed     |
| `addScreening(Screening)`           | TF_HALL_06  | Invalid parameter                    | screening (duplicate)               | hall with one screening        | CheckedExecption: Screening already defined |
| `addScreening(Screening)`           | TF_HALL_07  | Valid parameter                      | mockedScreening                     | hall with empty screenings     | Add screening to CinemaHall                 |
| `getSeats(List<Seats>)`             | TF_HALL_08  | Attempt to modify unmodifiable list  | cinemaHall.getSeats().add(...)      | cinemaHall with one seat       | UnsupportedOperationException thrown        |
| `getScreening(Screening)`           | TF_HALL_09  | Attempt to modify unmodifiable list  | cinemaHall.getScreenings().add(...) | cinemaHall with one screening  | UnsupportedOperationException thrown        |

### Äquivalenzklassen für die Klasse Screening

Bei diesen Testfällen wird um das testen zu vereinfachen die Klasse `CinemaHall` simuliert, um die Komplexität zu
verringern.

| Methode                                           | Testfall-ID | Testfall                      | Method parameter                   | Initial object state       | Expected result                                 |
|---------------------------------------------------|-------------|-------------------------------|------------------------------------|----------------------------|-------------------------------------------------|
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_01  | 1: Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_02  | 2: Invalid DateTime parameter | 24.10.2012                         | -                          | IllegalArgumentException, Screening not created |
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_03  | 3: Valid parameter            | valid CinemaHall, Film, Start, End | any                        | Screening created                               |
| `selectSeats(List<Seat>)`                         | TF_SCRN_04  | 1: Valid parameter            | List with one BOOKED seat          | One seat in list is BOOKED | false, Selection not allowed                    |
| `selectSeats(List<Seat>)`                         | TF_SCRN_05  | 2: Valid parameter            | []                                 | -                          | false, no seats selected                        |
| `selectSeats(List<Seat>)`                         | TF_SCRN_06  | 3: Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |
| `selectSeats(List<Seat>)`                         | TF_SCRN_07  | 4: Valid parameter            | List of FREE seats                 | All FREE                   | true, seats selected successfully               |
| `bookSeats(List<Seat>)`                           | TF_SCRN_08  | 1: Valid parameter            | List with one BOOKED seat          | Already booked seat        | Booking fails, return false                     |
| `bookSeats(List<Seat>)`                           | TF_SCRN_09  | 2: Valid parameter            | List of FREE seats                 | All FREE                   | Status changed to BOOKED                        |
| `getAvailableSeats()`                             | TF_SCRN_11  | 1: Standard getter            | -                                  | All seats have status FREE | Return full list of seats                       |
| `getAvailableSeats()`                             | TF_SCRN_12  | 2: Standard getter            | -                                  | Mixed seat statuses        | Return list with only FREE seats                |
| `getAvailableSeats()`                             | TF_SCRN_13  | 3: Standard getter            | -                                  | All seats are BOOKED       | Return empty list                               |
| `isSeatAvailable(Seat)`                           | TF_SCRN_14  | 1: Valid parameter            | -                                  | A seat with status FREE    | true                                            |
| `isSeatAvailable(Seat)`                           | TF_SCRN_15  | 2: Valid parameter            | -                                  | A seat with status BOOKED  | false                                           |
| `isSeatAvailable(Seat)`                           | TF_SCRN_16  | 3: Invalid parameter          | -                                  | Invalid seat (null)        | NullPointerException, state not changed         |
| `isSeatAvailable(Seat)`                           | TF_SCRN_17  | 4: Valid parameter            | [ZZ]                               | Seat does not exists       | false                                           |
| `isScreeningInFuture()`                           | TF_SCRN_18  | 5: Valid parameter            | -                                  | Start time > now           | true                                            |
| `isScreeningInFuture()`                           | TF_SCRN_19  | 6: Valid parameter            | -                                  | Start time < now           | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_20  | 1: Valid parameter            | List of FREE seats                 | All seats available        | true                                            |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_21  | 2: Valid parameter            | List includes a BOOKED seat        | Some seats unavailable     | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_22  | 3: Valid parameter            | []                                 | -                          | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_23  | 4: Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |


### Äquivalenzklassen für die Klasse BookingService

Diese Testfälle setzen konsequent Mocking für alle zu prüfenden Methoden ein, um `Screening, Service` und `Seat`-Objekte effizient zu simulieren und somit isolierte und kontrollierte Testbedingungen zu schaffen.

| Methode                       | Testfall-ID | Testfall                           | Method parameter    | Initial object state          | Expected result                             |
|-------------------------------|-------------|------------------------------------|---------------------|-------------------------------|---------------------------------------------|
| `toggleSeatSelection(Seat)`   | TF_BKS_01   | Null parameter                     | null                | -                             | NullPointerException, state not changed     |
| `toggleSeatSelection(Seat)`   | TF_BKS_02   | Valid seat                         | mockedSeat          | Seat is FREE                  | true, seat added to selectedSeats           |
| `toggleSeatSelection(Seat)`   | TF_BKS_03   | Invalid seat                       | mockedSeat          | Seat selection failed         | false, seat not added to selectedSeats      |
| `toggleSeatSelection(Seat)`   | TF_BKS_04   | Unavailable seat                   | mockedSeat          | Seat is BOOKED                | false, seat not added to selectedSeats      |
| `toggleSeatSelection(Seat)`   | TF_BKS_05   | Already selected seat              | mockedSeat          | Seat already in selectedSeats | false, seat removed from selectedSeats      |
| `bookSeats()`                 | TF_BKS_06   | Successful booking                 | selectedSeats       | All seats are FREE            | true, seats booked successfully             |
| `bookSeats()`                 | TF_BKS_07   | Booking failure                    | selectedSeats       | Some seats are booked         | false, booking failed                       |
| `bookSeats()`                 | TF_BKS_08   | Exception during booking           | empty selectedSeats | -                             | RuntimeException thrown                     |
| `clearSelectedSeats()`        | TF_BKS_09   | Clear selected seats               | selectedSeats       | Seats are selected            | selectedSeats list is empty                 |
| `getSelectedSeats() `         | TF_BKS_10   | Returns a copy of selected seats   | selectedSeats       | Seats are selected            | Copy of selectedSeats list returned         |
| `getFormattedSelectedSeats()` | TF_BKS_11   | No selected seats                  | empty selectedSeats | -                             | Empty string returned                       |
| `getFormattedSelectedSeats()` | TF_BKS_12   | Selected seats formatted correctly | selectedSeats       | Seats are selected            | Formatted string of selected seats returned |   


### Äquivalenzklassen für die Klasse BookingController

Bei den folgenden Tests wird bei der Klasse `Screening` Mocking verwendet.

| Methode                                        | Testfall-ID | Testfall             | Method parameter                     | Initial object state     | Expected result                                         |
|------------------------------------------------|-------------|----------------------|--------------------------------------|--------------------------|---------------------------------------------------------|
| `BookingController(BookingViewGUI, Screening)` | TF_BKCR_01  | 1: Invalid parameter | null                                 | -                        | NullPointerException, state not changed                 |
| `BookingController(BookingViewGUI, Screening)` | TF_BKCR_02  | 2: Invalid parameter | invalid BookingViewGUI and Screening | -                        | IllegalArgumentException, BookingController not created |
| `BookingController(BookingViewGUI, Screening)` | TF_BKCR_03  | 3: Valid parameter   | -                                    | -                        | BookingController created                               |
| `selectSeats(List<Seat>)`                      | TF_BKCR_04  | 1: Invalid parameter | null                                 | -                        | NullPointerException, state not changed                 |
| `selectSeats(List<Seat>)`                      | TF_BKCR_05  | 2: Valid parameter   | List with BOOKED seats               | Already booked seat      | false                                                   |
| `selectSeats(List<Seat>)`                      | TF_BKCR_06  | 3: Invalid parameter | [ZZ], [AA]                           | Invalid seats            | IllegalArgumentException, BookingController not created |
| `selectSeats(List<Seat>)`                      | TF_BKCR_07  | 4: Valid parameter   | List of FREE seats                   | All FREE                 | true                                                    |
| `selectSeats(List<Seat>)`                      | TF_BKCR_08  | 5: Invalid parameter | null                                 | any                      | NullPointerException, state not changed                 |
| `bookSeats(List<Seat>)`                        | TF_BKCR_09  | 1: Valid parameter   | List of FREE seats                   | All FREE                 | true, Status changed to BOOKED                          |
| `bookSeats(List<Seat>)`                        | TF_BKCR_10  | 2: Valid parameter   | List with BOOKED seat                | Already booked seat      | Booking fails, false                                    |
| `bookSeats(List<Seat>)`                        | TF_BKCR_11  | 3: Invalid parameter | null                                 | -                        | NullPointerException, state not changed                 |
| `update(Screening)`                            | TF_BKCR_12  | 1: Valid parameter   | Screening object                     | Screening status updated | GUI gets updated                                        |   
| `update(Screening)`                            | TF_BKCR_13  | 2: Invalid parameter | null                                 | -                        | NullPointerException, state not changed                 |
| `update(Seat)`                                 | TF_BKCR_14  | 1: Valid parameter   | Seat object                          | Seat status updated      | GUI gets updated                                        |   
| `update(Seat)`                                 | TF_BKCR_15  | 2: Invalid parameter | null                                 | -                        | NullPointerException, state not changed                 |

### Äquivalenzklassen für die Klasse LandingpageController

Bei folgenden Tests wird eine Liste von Screenings als Vereinfachung simuliert.

| Methode                                                                 | Testfall-ID | Testfall             | Method parameter                   | Initial object state   | Expected result                                             |
|-------------------------------------------------------------------------|-------------|----------------------|------------------------------------|------------------------|-------------------------------------------------------------|
| `LandingpageController(Cinema, LandingpageGUI)`                         | TF_LPCR_01  | 1: Invalid parameter | invalid: null                      | any                    | NullPointerException, state not changed                     |
| `LandingpageController(Cinema, LandingpageGUI)`                         | TF_LPCR_02  | 2: Invalid parameter | Invalid Cinema and LandingpageGUI  | -                      | IllegalArgumentException, LandingpageController not created |
| `LandingpageController(Cinema, LandingpageGUI)`                         | TF_LPCR_03  | 3: Valid parameter   | valid Cinema and LandingpageGUI    | -                      | LandingpageController created                               |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_04  | 1: Valid parameter   | Location set, others null          | Screenings initialized | Return filtered by location                                 |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_05  | 2: Valid parameter   | Genre set, others null             | Screenings initialized | Return filtered by genre                                    |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_06  | 3: Valid parameter   | DateTime set, others null          | Screenings initialized | Return filtered by DateTime                                 |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_07  | 4: Valid parameter   | Agerestriction set, others null    | Screenings initialized | Return filtered by agerestriction                           |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_08  | 5: Valid parameter   | Language set, others null          | Screenings initialized | Return filtered by language                                 |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_09  | 6: Valid parameter   | ZURICH, ACTION, 26.06.2025, 16, DE | Screenings initialized | Return filtered screenings                                  |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_10  | 7: Valid parameter   | BERNE, DE, others null             | Screenings initialized | Return filtered by location and language                    |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_11  | 8: Valid parameter   | null                               | Screenings initialized | Return all screenings                                       |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_12  | 9: Invalid parameter | 20.20.2020, others null            | Screenings initialized | IllegalArgumentException                                    |
