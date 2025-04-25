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

| Methode                                           | Testfall-ID | Testfall                      | Method parameter                   | Initial object state       | Expected result                                 |
|---------------------------------------------------|-------------|-------------------------------|------------------------------------|----------------------------|-------------------------------------------------|
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_01  | 1: Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_02  | 1: Invalid DateTime parameter | 24.10.2012                         | -                          | IllegalArgumentException, Screening not created |
| `Screening(CinemaHall, Film, DateTime, DateTime)` | TF_SCRN_03  | 2: Valid parameter            | valid CinemaHall, Film, Start, End | any                        | Screening created                               |
| `selectSeats(List<Seat>)`                         | TF_SCRN_04  | 1: Invalid parameter          | List with one BOOKED seat          | One seat in list is BOOKED | false, Selection not allowed                    |
| `selectSeats(List<Seat>)`                         | TF_SCRN_05  | 1: Invalid parameter          | []                                 | -                          | false, no seats selected                        |
| `selectSeats(List<Seat>)`                         | TF_SCRN_06  | 1: Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |
| `selectSeats(List<Seat>)`                         | TF_SCRN_07  | 2: Valid parameter            | List of FREE seats                 | All FREE                   | true, seats selected successfully               |
| `bookSeats(List<Seat>)`                           | TF_SCRN_08  | 1: Invalid parameter          | List with one BOOKED seat          | Already booked seat        | Booking fails, return false                     |
| `bookSeats(List<Seat>)`                           | TF_SCRN_09  | 2: Valid parameter            | List of FREE seats                 | All FREE                   | Status changed to BOOKED                        |
| `getEndTime()`                                    | TF_SCRN_10  | 3: Standard getter            | -                                  | valid Film                 | Return endTime                                  |  
| `getAvailableSeats()`                             | TF_SCRN_11  | 3: Standard getter            | -                                  | All seats have status FREE | Return full list of seats                       |
| `getAvailableSeats()`                             | TF_SCRN_12  | 3: Standard getter            | -                                  | Mixed seat statuses        | Return list with only FREE seats                |
| `getAvailableSeats()`                             | TF_SCRN_13  | 3: Standard getter            | -                                  | All seats are BOOKED       | Return empty list                               |
| `isSeatAvailable(Seat)`                           | TF_SCRN_14  | 2: Valid parameter            | -                                  | A seat with status FREE    | true                                            |
| `isSeatAvailable(Seat)`                           | TF_SCRN_15  | 2: Valid parameter            | -                                  | A seat with status BOOKED  | false                                           |
| `isSeatAvailable(Seat)`                           | TF_SCRN_16  | 1: Invalid parameter          | -                                  | Invalid seat (null)        | NullPointerException, state not changed         |
| `isSeatAvailable(Seat)`                           | TF_SCRN_17  | 1: Invalid parameter          | [ZZ]                               | Seat does not exists       | false                                           |
| `isScreeningInFuture()`                           | TF_SCRN_18  | 2: Valid parameter            | -                                  | Start time > now           | true                                            |
| `isScreeningInFuture()`                           | TF_SCRN_19  | 1: Invalid parameter          | -                                  | Start time < now           | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_20  | 2: Valid parameter            | List of FREE seats                 | All seats available        | true                                            |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_21  | 1: Invalid parameter          | List includes a BOOKED seat        | Some seats unavailable     | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_22  | 1: Invalid parameter          | []                                 | -                          | false                                           |
| `isBookingAllowed(List<Seat>)`                    | TF_SCRN_23  | 1: Invalid parameter          | null                               | -                          | NullPointerException, state not changed         |

### Äquivalenzklassen für die Klasse BookingController

| Methode                                        | Testfall-ID | Testfall             | Method parameter                     | Initial object state     | Expected result                                         |
|------------------------------------------------|-------------|----------------------|--------------------------------------|--------------------------|---------------------------------------------------------|
| `BookingController(BookingViewGUI, Screening)` | TF_BKCR_01  | 1: Invalid parameter | invalid: null                        | null                     | NullPointerException, state not changed                 |
| `BookingController(BookingViewGUI, Screening)` | TF_BKCR_02  | 1: Invalid parameter | invalid BookingViewGUI and Screening | -                        | IllegalArgumentException, BookingController not created |
| `BookingController(BookingViewGUI, Screening)` | TF_BKCR_03  | 2: Valid parameter   | -                                    | -                        | BookingController created                               |
| `selectSeats(List<Seat>)`                      | TF_BKCR_04  | 1: Invalid parameter | invalid: null                        | -                        | NullPointerException, state not changed                 |
| `selectSeats(List<Seat>)`                      | TF_BKCR_05  | 1: Invalid parameter | List with BOOKED seats               | Already booked seat      | false                                                   |
| `selectSeats(List<Seat>)`                      | TF_BKCR_06  | 1: Invalid parameter | [ZZ], [AA]                           | Invalid seats            | IllegalArgumentException, BookingController not created |
| `selectSeats(List<Seat>)`                      | TF_BKCR_07  | 2: Valid parameter   | List of FREE seats                   | All FREE                 | true                                                    |
| `selectSeats(List<Seat>)`                      | TF_BKCR_08  | 1: Invalid parameter | invalid: null                        | any                      | NullPointerException, state not changed                 |
| `bookSeats(List<Seat>)`                        | TF_BKCR_09  | 2: Valid parameter   | List of FREE seats                   | All FREE                 | true, Status changed to BOOKED                          |
| `bookSeats(List<Seat>)`                        | TF_BKCR_10  | 1: Invalid parameter | List with BOOKED seat                | Already booked seat      | Booking fails, false                                    |
| `bookSeats(List<Seat>)`                        | TF_BKCR_11  | 1: Invalid parameter | null                                 | -                        | NullPointerException, state not changed                 |
| `update(Screening)`                            | TF_BKCR_12  | 2: Valid parameter   | Screening object                     | Screening status updated | GUI gets updated                                        |   
| `update(Screening)`                            | TF_BKCR_13  | 1: Invalid parameter | null                                 | -                        | NullPointerException, state not changed                 |
| `update(Seat)`                                 | TF_BKCR_14  | 2: Valid parameter   | Seat object                          | Seat status updated      | GUI gets updated                                        |   
| `update(Seat)`                                 | TF_BKCR_15  | 1: Invalid parameter | null                                 | -                        | NullPointerException, state not changed                 |

### Äquivalenzklassen für die Klasse LandingpageController

| Methode                                                                 | Testfall-ID | Testfall             | Method parameter                   | Initial object state    | Expected result                                             |
|-------------------------------------------------------------------------|-------------|----------------------|------------------------------------|-------------------------|-------------------------------------------------------------|
| `LandingpageController(Cinema, LandingpageGUI)`                         | TF_LPCR_01  | 1: Invalid parameter | invalid: null                      | any                     | NullPointerException, state not changed                     |
| `LandingpageController(Cinema, LandingpageGUI)`                         | TF_LPCR_02  | 1: Invalid parameter | Invalid Cinema and LandingpageGUI  | -                       | IllegalArgumentException, LandingpageController not created |
| `LandingpageController(Cinema, LandingpageGUI)`                         | TF_LPCR_03  | 2: Valid parameter   | valid Cinema and LandingpageGUI    | -                       | LandingpageController created                               |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_04  | 2: Valid parameter   | Location set, others null          | Screenings initialized  | Return filtered by location                                 |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_05  | 2: Valid parameter   | Genre set, others null             | Screenings initialized  | Return filtered by genre                                    |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_06  | 2: Valid parameter   | DateTime set, others null          | Screenings initialized  | Return filtered by DateTime                                 |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_07  | 2: Valid parameter   | Agerestriction set, others null    | Screenings initialized  | Return filtered by agerestriction                           |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_08  | 2: Valid parameter   | Language set, others null          | Screenings initialized  | Return filtered by language                                 |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_09  | 2: Valid parameter   | ZURICH, ACTION, 26.06.2025, 16, DE | Screenings initialized  | Return filtered screenings                                  |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_10  | 2: Valid parameter   | BERNE, DE, others null             | Screenings initialized  | Return filtered by location and language                    |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_11  | 2: Valid parameter   | null                               | Screenings initialized  | Return all screenings                                       |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_12  | 1: Invalid parameter | Location set, others null          | Screenings initialized  | IllegalArgumentException                                    |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_13  | 1: Invalid parameter | Genre set, others null             | Screenings initialized  | IllegalArgumentException                                    |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_14  | 1: Invalid parameter | DateTime set, others null          | Screenings initialized  | IllegalArgumentException                                    |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_15  | 1: Invalid parameter | Agerestriction set, others null    | Screenings initialized  | IllegalArgumentException                                    |
| `filterScreenings(LOCATION, GENRE, DateTime, AGERESTRICTION, LANGUAGE)` | TF_LPCR_16  | 1: Invalid parameter | 20.20.2020, others null            | Screenings initialized  | IllegalArgumentException                                    |
