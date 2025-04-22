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

| Methode       | Testfall-ID | Testfall                  | Method parameter | Initial object state | Expected result                         |
|---------------|-------------|---------------------------|------------------|----------------------|-----------------------------------------|
| `Constructor` | TF_SEAT_01  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| `Constructor` | TF_SEAT_02  | 2: Valid parameter        |                  |                      |                                         |
| `setStatus`   | TF_SEAT_03  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| `setStatus`   | TF_SEAT_04  | 2: Valid parameter        |                  |                      |                                         |
| `setStatus`   | TF_SEAT_05  | 3: Out of range parameter |                  |                      |                                         |
| `isAvailable` | TF_SEAT_06  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| `isAvailable` | TF_SEAT_07  | 2: Valid parameter        |                  |                      |                                         |
| `isAvailable` | TF_SEAT_08  | 3: Out of range parameter |                  |                      |                                         |

### Äquivalenzklassen für die Klasse Cinema

| Methode        | Testfall-ID | Testfall                  | Method parameter | Initial object state | Expected result                         |
|----------------|-------------|---------------------------|------------------|----------------------|-----------------------------------------|
| `Constructor`  | TF_CINE_01  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| `Constructor`  | TF_CINE_02  | 2: Valid parameter        |                  |                      |                                         |
| ``             | TF_CINE_03  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``             | TF_CINE_04  | 2: Valid parameter        |                  |                      |                                         |
| ``             | TF_CINE_05  | 3: Out of range parameter |                  |                      |                                         |
| ``             | TF_CINE_06  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``             | TF_CINE_07  | 2: Valid parameter        |                  |                      |                                         |
| ``             | TF_CINE_08  | 3: Out of range parameter |                  |                      |                                         |

### Äquivalenzklassen für die Klasse CinemaHall

| Methode       | Testfall-ID | Testfall                  | Method parameter | Initial object state | Expected result                         |
|---------------|-------------|---------------------------|------------------|----------------------|-----------------------------------------|
| `Constructor` | TF_CIHA_01  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| `Constructor` | TF_CIHA_02  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_CIHA_03  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``            | TF_CIHA_04  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_CIHA_05  | 3: Out of range parameter |                  |                      |                                         |
| ``            | TF_CIHA_06  | 1: Invalid parameter      | invalid: null    | any                  | NullPointerException, state not changed |
| ``            | TF_CIHA_07  | 2: Valid parameter        |                  |                      |                                         |
| ``            | TF_CIHA_08  | 3: Out of range parameter |                  |                      |                                         |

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