# Testkonzept

In diesem Testkonzept werden die untenstehenden Testfälle anhand der angegebenen Äquivalenzklassen getestet.

<!-- TOC -->
* [Testfälle](#testfälle)
  * [Bemerkung](#bemerkung)
  * [Äquivalenzklassen für die Klasse Seat](#äquivalenzklassen-für-die-klasse-seat)
  * [Äquivalenzklassen für die Klasse Cinema](#äquivalenzklassen-für-die-klasse-cinema)
  * [Äquivalenzklassen für die Klasse CinemaHall](#äquivalenzklassen-für-die-klasse-cinemahall)
  * [Äquivalenzklassen für die Klasse Screening](#äquivalenzklassen-für-die-klasse-screening)
  * [Äquivalenzklassen für die Klasse BookingController](#äquivalenzklassen-für-die-klasse-bookingcontroller)
  * [Äquivalenzklassen für die Klasse LandingpageController](#äquivalenzklassen-für-die-klasse-landingpagecontroller)
<!-- TOC -->


## Testfälle

### Bemerkung
* Da Film eine **Record-Klasse** ist, die keinerlei Logik erhält und nur die Filme abspeichert, sind keine Testfälle nötig.
* Die **GUI Klassen** werden nicht über automatisierte Tests getestet, da sie nur die Darstellung der Daten beinhalten und keine Logik.
* Die Tests werden mit Mockito und JUnit5 durchgeführt.
* Fürs Testing werden wir bei Bedarf parameterized Tests verwenden [siehe Beschreibung für mehr.](https://www.baeldung.com/parameterized-tests-junit-5)

### Äquivalenzklassen für die Klasse Seat

| Methode                            | Testfall-ID | Testfall                  | Method parameter | Initial object state | Expected result                         |
|------------------------------------|-------------|---------------------------|------------------|----------------------|-----------------------------------------|
| `Seat(String, String, SEATSTATUS)` | TF_SEAT_01  | 1: Invalid parameter      | null             | -                    | NullPointerException, state not changed |
| `Seat(String, String, SEATSTATUS)` | TF_SEAT_02  | 2: Valid parameter        | 1,"A",FREE       |                      | Seat created                            |
| `setStatus`                        | TF_SEAT_03  | 1: Invalid parameter      | null             | -                    | NullPointerException, state not changed |
| `setStatus`                        | TF_SEAT_04  | 2: Valid parameter        |                  |                      |                                         |
| `setStatus`                        | TF_SEAT_05  | 3: Out of range parameter |                  |                      |                                         |
| `isAvailable`                      | TF_SEAT_06  | 1: Invalid parameter      | null             | -                    | NullPointerException, state not changed |
| `isAvailable`                      | TF_SEAT_07  | 2: Valid parameter        |                  |                      |                                         |
| `isAvailable`                      | TF_SEAT_08  | 3: Out of range parameter |                  |                      |                                         |

### Äquivalenzklassen für die Klasse Cinema

| Methode                                      | Testfall-ID | Testfall                                   | Method parameter          | Initial object state | Expected result                                   |
|----------------------------------------------|-------------|--------------------------------------------|---------------------------|----------------------|---------------------------------------------------|
| `Cinema(String, List<CinemaHall>, LOCATION)` | TF_CINE_01  | 1: Invalid name parameter                  | null                      | -                    | NullPointerException, state not changed           |
| `Cinema(String, List<CinemaHall>, LOCATION)` | TF_CINE_02  | 2: Invalid list parameter                  | "Cinema1, [], BUELACH     | -                    | CheckedException, list is empty                   |
| `Cinema(String, List<CinemaHall>, LOCATION)` | TF_CINE_03  | 3: Valid parameters                        | "Cinema1", [1,2], BUELACH | any                  | Cinema creation                                   |
| `getCinemaName`                              | TF_CINE_04  | 1: Standard getter                         |                           | cinemaName set       | Return cinema name                                |
| `getCinemaHalls`                             | TF_CINE_05  | 1: Standard getter                         |                           | cinemaHall in List   | Return List of cinema halls                       |
| `listScreenings`                             | TF_CINE_06  | 1: Standard getter                         |                           | Screenings set       | Return all Screenings                             |
| `findScreeningsByDate(DateTime)`             | TF_CINE_07  | 1: Invalid parameter                       | null                      | -                    | NullPointerException, state not changed           |
| `findScreeningsByDate(DateTime)`             | TF_CINE_08  | 2: Valid parameter                         | 30.08.2025                |                      | Return films that have screenings on that date    |
| `findScreeningsByDate(DateTime)`             | TF_CINE_09  | 3: Valid parameter (no Screenings at date) | 25.11.2025                |                      | Return empty list                                 |
| `findScreeningsByFilm(Film)`                 | TF_CINE_10  | 1: Invalid parameter                       | null                      | -                    | NullPointerException, state not changed           |
| `findScreeningsByFilm(Film)`                 | TF_CINE_11  | 2: Valid film (Screening exists)           | "Film title"              |                      | Return list with single screening of that film    | 
| `findScreeningsByFilm(Film)`                 | TF_CINE_12  | 3: Valid film (multiple Screenings exist)  | "Film title"              |                      | Return list with multiple screenings of that film | 
| `findScreeningsByFilm(Film)`                 | TF_CINE_13  | 4: Valid film (Screening doesn't exist)    | "Film title"              |                      | Return empty list                                 | 

### Äquivalenzklassen für die Klasse CinemaHall

| Methode                                        | Testfall-ID | Testfall                                                          | Method parameter             | Initial object state                 | Expected result                             |
|------------------------------------------------|-------------|-------------------------------------------------------------------|------------------------------|--------------------------------------|---------------------------------------------|
| `CinemaHall(int, List<Seat>, List<Screening>)` | TF_HALL_01  | 1: Invalid int parameter                                          | null                         | -                                    | NullPointerException, state not changed     |
| `CinemaHall(int, List<Seat>, List<Screening>)` | TF_HALL_02  | 2: Invalid list parameters                                        | [],[]                        | -                                    | Checked Exception                           |
| `CinemaHall(int, List<Seat>, List<Screening>)` | TF_HALL_03  | 3: Out of range int parameter                                     | -1                           | -                                    | IndexOutOfBounds, state not changed         |
| `CinemaHall(int, List<Seat>, List<Screening>)` | TF_HALL_04  | 4: Valid parameters                                               | 5,[A2],[1]                   | -                                    | CinemaHall created                          |
| `addScreening(Screening)`                      | TF_HALL_05  | 1: Invalid parameter                                              | null                         | -                                    | NullPointerException, state not changed     |
| `addScreening(Screening)`                      | TF_HALL_06  | 2: Invalid parameter                                              | DuplicateScreening           | Screening exists                     | CheckedExecption: Screening already defined |
| `addScreening(Screening)`                      | TF_HALL_07  | 3: Valid parameter                                                | [1]                          | Screening exists                     | Add screening to CinemaHall                 |
| `getSeat(String, String)`                      | TF_HALL_08  | 1: Invalid parameter                                              | null                         | -                                    | NullPointerException, state not changed     |
| `getSeat(String, String)`                      | TF_HALL_09  | 2: Invalid parameter (Invalid seat in screening)                  | row = "Z", seatNumber = "99" | -                                    | CheckedException: Seat doesn't exist        |
| `getSeat(String, String)`                      | TF_HALL_10  | 3: Valid parameter (valid seats)                                  | row = "A", seatNumber = "1"  | Seat exists                          | Return seat                                 |
| `isValidSeat(Seat, Screening)`                 | TF_HALL_11  | 1: Invalid parameter                                              | null                         | -                                    | NullPointerException, state not changed     |
| `isValidSeat(Seat, Screening)`                 | TF_HALL_12  | 2: Valid parameter (Seat in Screening exists)                     | [A1],[5]                     | Seat exists, Screening in CinemaHall | true                                        |
| `areSeatsContiguous(List<Seat>)`               | TF_HALL_13  | 1: Invalid parameter                                              | null                         | -                                    | NullPointerException, state not changed     |
| `areSeatsContiguous(List<Seat>)`               | TF_HALL_14  | 2: Valid parameter (Seats are next to each other)                 | [A1],[A2] / [A1],[A2],[A3]   | Seat exists                          | true                                        |
| `areSeatsContiguous(List<Seat>)`               | TF_HALL_15  | 3: Valid parameter (Seat in different rows)                       | [A1],[B2]                    | Seat exists                          | false                                       |
| `areSeatsContiguous(List<Seat>)`               | TF_HALL_16  | 4: Valid parameter (Seat in same row, but not next to each other) | [A1],[A3]                    | Seat exists                          | false                                       |


### Äquivalenzklassen für die Klasse Screening

| Methode       | Testfall-ID | Testfall                  | Method parameter | Initial object state | Expected result                         |
|---------------|-------------|---------------------------|------------------|----------------------|-----------------------------------------|
| `Constructor` | TF_SCRN_01  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| `Constructor` | TF_SCRN_02  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_SCRN_03  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``            | TF_SCRN_04  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_SCRN_05  | 3: Out of range parameter |                  |                      |                                         |
| ``            | TF_SCRN_06  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``            | TF_SCRN_07  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_SCRN_08  | 3: Out of range parameter |                  |                      |                                         |

### Äquivalenzklassen für die Klasse BookingController

| Methode       | Testfall-ID | Testfall                  | Method parameter | Initial object state | Expected result                         |
|---------------|-------------|---------------------------|------------------|----------------------|-----------------------------------------|
| `Constructor` | TF_BKCR_01  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| `Constructor` | TF_BKCR_02  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_BKCR_03  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``            | TF_BKCR_04  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_BKCR_05  | 3: Out of range parameter |                  |                      |                                         |
| ``            | TF_BKCR_06  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``            | TF_BKCR_07  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_BKCR_08  | 3: Out of range parameter |                  |                      |                                         |

### Äquivalenzklassen für die Klasse LandingpageController

| Methode       | Testfall-ID | Testfall                  | Method parameter | Initial object state | Expected result                         |
|---------------|-------------|---------------------------|------------------|----------------------|-----------------------------------------|
| `Constructor` | TF_LPCR_01  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| `Constructor` | TF_LPCR_02  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_LPCR_03  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``            | TF_LPCR_04  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_LPCR_05  | 3: Out of range parameter |                  |                      |                                         |
| ``            | TF_LPCR_06  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``            | TF_LPCR_07  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_LPCR_08  | 3: Out of range parameter |                  |                      |                                         |