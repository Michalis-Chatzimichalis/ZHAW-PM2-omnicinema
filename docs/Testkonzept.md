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
        * [Äquivalenzklassen für die Klasse BookingService](#äquivalenzklassen-für-die-klasse-bookingservice)
        * [Äquivalenzklassen für die Klasse LandingpageService](#äquivalenzklassen-für-die-klasse-landingpageservice)
        * [Äquivalenzklassen für die Klasse FilmDetailsService](#äquivalenzklassen-für-die-klasse-filmdetailsservice)
        * [Äquivalenzklassen für die Klasse DataLoader](#äquivalenzklassen-für-die-klasse-dataloader)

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

Die Klasse `Seat` enthält grundlegende Validierungslogik für Sitzeigenschaften wie Sitzreihe, Sitznummer und Status. Die
Äquivalenzklassen prüfen korrekte und fehlerhafte Eingaben beim Erstellen von Sitzen sowie das Verhalten bei der
Statusabfrage (z.B. ob ein Sitz verfügbar ist).

| Methode                       | Testfall-ID | Testfall                      | Method parameter              | Initial object state       | Expected result                                            |
|-------------------------------|-------------|-------------------------------|-------------------------------|----------------------------|------------------------------------------------------------|
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_01  | Invalid parameter             | null                          | -                          | NullPointerException, state not changed                    |
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_02  | Invalid char parameter        | "BB",4,BOOKED                 | -                          | IllegalArgumentException, row must be single character     |
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_03  | Invalid int parameter         | "B",-1,FREE                   | -                          | IllegalArgumentException, Seat Number cannot be negative   |
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_04  | Valid parameter Status Free   | "A",2,FREE                    | -                          | Seat A2 created with status FREE                           |
| `Seat(char, int, SEATSTATUS)` | TF_SEAT_05  | Valid parameter Status Booked | "B",4,BOOKED                  | -                          | Seat B4 created with status BOOKED                         |
| `isAvailable(boolean)`        | TF_SEAT_06  | Valid return of boolean       | "FREE, true", "BOOKED, false" | row('A') and seatNumber(1) | For seat Free, return true; For seat Booked, return false. |

### Äquivalenzklassen für die Klasse Cinema

Die Klasse `Cinema` verwaltet Kinoinformationen und bietet Methoden zur Suche nach Screenings basierend auf Datum oder
Film. Die Äquivalenzklassen testen fehlerhafte und gültige Konstruktorparameter sowie die Screening-Suchfunktionen unter
verschiedenen Bedingungen.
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

Die Klasse `CinemaHall` modelliert einen Kinosaal mit Sitzplätzen und Screenings. Die Äquivalenzklassen überprüfen die
Validierung im Konstruktor sowie Methoden zur Verwaltung von Screenings und zum Zugriff auf `Seat`- und `Screening`
-Listen.
Diese Testfälle setzen konsequent Mocking für alle zu prüfenden Methoden ein, um `Seats, Screenings, Film-` und
`CinemaHall`-Objekte effizient zu simulieren und somit isolierte und kontrollierte Testbedingungen zu schaffen.

| Methode                            | Testfall-ID | Testfall                            | Method parameter                    | Initial object state          | Expected result                             |
|------------------------------------|-------------|-------------------------------------|-------------------------------------|-------------------------------|---------------------------------------------|
| `CinemaHall(int, int, List<Seat>)` | TF_HALL_01  | Invalid int parameter               | null                                | -                             | NullPointerException, state not changed     |
| `CinemaHall(int, int, List<Seat>)` | TF_HALL_02  | Invalid list parameters             | Collections.emptyList()             | -                             | Checked Exception                           |
| `CinemaHall(int, int, List<Seat>)` | TF_HALL_03  | Out of range int parameter          | "-10,-1,0"                          | -                             | IndexOutOfBounds, state not changed         |
| `CinemaHall(int, int, List<Seat>)` | TF_HALL_04  | Valid parameters                    | "5, 1, [Seat('A', 2, FREE)]"        | -                             | CinemaHall created                          |
| `addScreening(Screening)`          | TF_HALL_05  | Invalid parameter                   | null                                | hall with empty screenings    | NullPointerException, state not changed     |
| `addScreening(Screening)`          | TF_HALL_06  | Invalid parameter                   | screening (duplicate)               | hall with one screening       | CheckedExecption: Screening already defined |
| `addScreening(Screening)`          | TF_HALL_07  | Valid parameter                     | mockedScreening                     | hall with empty screenings    | Add screening to CinemaHall                 |
| `getSeats(List<Seats>)`            | TF_HALL_08  | Attempt to modify unmodifiable list | cinemaHall.getSeats().add(...)      | cinemaHall with one seat      | UnsupportedOperationException thrown        |
| `getScreening(Screening)`          | TF_HALL_09  | Attempt to modify unmodifiable list | cinemaHall.getScreenings().add(...) | cinemaHall with one screening | UnsupportedOperationException thrown        |

### Äquivalenzklassen für die Klasse Screening

Die Klasse `Screening` repräsentiert eine einzelne Filmvorführung und verwaltet Buchungen und Verfügbarkeit. Die
Äquivalenzklassen behandeln die Initialisierung, Sitzbuchung, Sitzverfügbarkeit und zeitliche Gültigkeit eines
Screenings.
Bei diesen Testfällen wird um das testen zu vereinfachen die Klasse `CinemaHall` simuliert, um die Komplexität zu
verringern.

| Methode                                           | Testfall-ID | Testfall                   | Method parameter                   | Initial object state       | Expected result                                 |
|---------------------------------------------------|-------------|----------------------------|------------------------------------|----------------------------|-------------------------------------------------|
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_01  | Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_02  | Invalid DateTime parameter | 24.10.2012                         | -                          | IllegalArgumentException, Screening not created |
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_03  | Valid parameter            | valid CinemaHall, Film, Start, End | any                        | Screening created                               |
| `selectSeats(List<Seat>)`                         | TF_SCRN_04  | Valid parameter            | List with one BOOKED seat          | One seat in list is BOOKED | false, Selection not allowed                    |
| `selectSeats(List<Seat>)`                         | TF_SCRN_05  | Valid parameter            | []                                 | -                          | false, no seats selected                        |
| `selectSeats(List<Seat>)`                         | TF_SCRN_06  | Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |
| `selectSeats(List<Seat>)`                         | TF_SCRN_07  | Valid parameter            | List of FREE seats                 | All FREE                   | true, seats selected successfully               |
| `bookSeats(List<Seat>)`                           | TF_SCRN_08  | Valid parameter            | List with one BOOKED seat          | Already booked seat        | Booking fails, return false                     |
| `bookSeats(List<Seat>)`                           | TF_SCRN_09  | Valid parameter            | List of FREE seats                 | All FREE                   | Status changed to BOOKED                        |
| `getAvailableSeats()`                             | TF_SCRN_10  | Standard getter            | -                                  | All seats have status FREE | Return full list of seats                       |
| `getAvailableSeats()`                             | TF_SCRN_11  | Standard getter            | -                                  | Mixed seat statuses        | Return list with only FREE seats                |
| `getAvailableSeats()`                             | TF_SCRN_12  | Standard getter            | -                                  | All seats are BOOKED       | Return empty list                               |
| `isSeatAvailable(Seat)`                           | TF_SCRN_13  | Valid parameter            | -                                  | A seat with status FREE    | true                                            |
| `isSeatAvailable(Seat)`                           | TF_SCRN_14  | Valid parameter            | -                                  | A seat with status BOOKED  | false                                           |
| `isSeatAvailable(Seat)`                           | TF_SCRN_15  | Invalid parameter          | -                                  | Invalid seat (null)        | NullPointerException, state not changed         |
| `isSeatAvailable(Seat)`                           | TF_SCRN_16  | Valid parameter            | "A,1,FREE", "Z,Z,FREE"             | Seats do not exists        | Seat1 returns true, Seat2 returns false         |
| `isScreeningInFuture()`                           | TF_SCRN_17  | Valid parameter            | -                                  | Start time > now           | true                                            |
| `isScreeningInFuture()`                           | TF_SCRN_18  | Valid parameter            | -                                  | Start time < now           | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_19  | Valid parameter            | List of FREE seats                 | All seats available        | true                                            |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_20  | Valid parameter            | List includes BOOKED seats         | Some seats unavailable     | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_21  | Valid parameter            | []                                 | -                          | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_22  | Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |

### Äquivalenzklassen für die Klasse BookingService

Die Klasse `BookingService` übernimmt die Verwaltung der Sitzplatzbuchung durch den Benutzer. Die Äquivalenzklassen
prüfen die Sitzselektion, das Buchen von Sitzplätzen, die Formatierung der Auswahl sowie die Fehlerbehandlung bei
ungültigen Zuständen.
Diese Testfälle setzen konsequent Mocking für alle zu prüfenden Methoden ein, um `Screening, Service` und `Seat`-Objekte
effizient zu simulieren und somit isolierte und kontrollierte Testbedingungen zu schaffen.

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

### Äquivalenzklassen für die Klasse LandingpageService

Die Klasse `LandingpageService` verwaltet das Filtern und Anzeige von Screenings auf der Startseite. Die
Äquivalenzklassen testen das Filtern nach verschiedenen Kriterien (Genre, Sprache etc.) und das Zurücksetzen der Filter.
Diese Testfälle setzen konsequent Mocking für alle zu prüfenden Methoden ein, um `Screening` und `Cinema`-Objekte
effizient zu simulieren und somit isolierte und kontrollierte Testbedingungen zu schaffen.

| Methode                          | Testfall-ID | Testfall                               | Method parameter                                | Initial object state                | Expected result                                       |
|----------------------------------|-------------|----------------------------------------|-------------------------------------------------|-------------------------------------|-------------------------------------------------------|
| `getCurrentFilteredScreenings()` | TF_LP_01    | Screenings upon object creation        | -                                               | List of screenings from all cinemas | All screenings from all cinemas are returned          |
| `handleResetFilters()`           | TF_LP_02    | Reset filters restores screenings list | -                                               | Screenings filtered internally      | Filtered list is reset to contain all screenings      |
| `handleApplyFilters()`           | TF_LP_03    | Apply filter by genre only             | genre = [Genre]                                 | Screenings from all cinemas         | Only screenings matching genre are returned           |
| `handleApplyFilters()`           | TF_LP_04    | Apply all filters                      | genre, language, location, ageRestriction, date | Screenings from all cinemas         | Only screenings matching **all** filters are returned |

### Äquivalenzklassen für die Klasse FilmDetailsService

Die Klasse `FilmDetailsService` gruppiert Kinos nach Standort und sortiert Vorführungen. Die Äquivalenzklassen prüfen
die
korrekte Gruppierung sowie die Sortierung von Screenings nach Datum und Uhrzeit, auch bei leeren oder fehlerhaften
Eingaben.
Diese Testfälle setzen konsequent Mocking für alle zu prüfenden Methoden ein, um `CinemaHall` und `Cinema`-Objekte
effizient zu simulieren und somit isolierte und kontrollierte Testbedingungen zu schaffen.

| Methode                          | Testfall-ID | Testfall                           | Method parameter | Initial object state            | Expected result                                                  |
|----------------------------------|-------------|------------------------------------|------------------|---------------------------------|------------------------------------------------------------------|
| `groupCinemasByLocation()`       | TF_FDS_01   | Correct grouping by location       | List of cinemas  | Cinemas from multiple locations | Cinemas are grouped by their location (e.g., BERN, ZURICH, etc.) |
| `groupCinemasByLocation()`       | TF_FDS_02   | Empty list input                   | Empty list       | -                               | Returned map is empty                                            |
| `groupCinemasByLocation()`       | TF_FDS_03   | Null input list                    | null             | -                               | Throws `NullPointerException`                                    |
| `getAvailableScreeningsSorted()` | TF_FDS_04   | Sorted screenings by date and time | Cinema, film     | Unsorted list of screenings     | Screenings are returned sorted by date, then by time             |
| `getAvailableScreeningsSorted()` | TF_FDS_05   | Empty screenings list              | Cinema, film     | Empty list of screenings        | Throws `NoSuchElementException`                                  |
| `getAvailableScreeningsSorted()` | TF_FDS_06   | Null screenings list               | Cinema, film     | null screenings list            | Throws `NullPointerException`                                    |

### Äquivalenzklassen für die Klasse DataLoader

Die Klasse `DataLoader` ist verantwortlich für das Laden von Kinodaten aus JSON-Dateien. Die Äquivalenzklassen validieren
das
Verhalten bei gültigen, leeren und ungültigen Dateien sowie beim Umgang mit unvollständigen Daten.
Hier wird kein Mocking verwendet, da es sich um eine einfache Methode handelt, die nur Daten lädt und keine komplexe
Logik.

| Methode                       | Testfall-ID | Testfall                           | Method parameter                 | Initial object state                | Expected result                                        |
|-------------------------------|-------------|------------------------------------|----------------------------------|-------------------------------------|--------------------------------------------------------|
| `loadCinemasWithScreenings()` | TF_DL_01    | Load from non-existent file        | Path to a non-existent file      | -                                   | Throws `IOException` with message "`<path>` not found" |
| `loadCinemasWithScreenings()` | TF_DL_02    | Load from valid file               | Path to valid JSON file          | File contains valid cinema data     | Returns non-null, non-empty list of cinemas            |
| `loadCinemasWithScreenings()` | TF_DL_03    | Load from empty file               | Path to empty JSON file          | Empty file                          | Throws `NullPointerException`                          |
| `loadCinemasWithScreenings()` | TF_DL_04    | Load from file with missing values | Path to JSON with missing fields | File with partially incomplete data | Returns non-null, non-empty list of cinemas            |

