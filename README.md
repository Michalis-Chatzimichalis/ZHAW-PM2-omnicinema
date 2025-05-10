# OmniCinema

## Inhaltsverzeichnis

<!-- TOC -->

* [OmniCinema starten](#omnicinema-starten)
* [Klassendiagramm](#klassendiagramm)
* [Architekturbeschreibung](#architekturbeschreibung)
  * [Ablauf des Observer-Patterns](#ablauf-des-observer-patterns)
  * [Future Planned Features](#future-planned-features)
* [Testkonzept](#testkonzept)
* [Technische Details](#technische-details)
  *  [Branching Policy](#branching-policy)
  * [PR Policy](#pr-policy)
* [Kontakt](#kontakt)

<!-- TOC -->

## OmniCinema starten

Nach dem Erstellen einer neuen Arbeitskopie mit `git clone` kann die Anwendung mit `gradlew run` (auf Linux `gradle run`) gestartet und die Tests mit `gradlew test` ausgeführt werden.

Anschliessend öffnet sich ein JavaFX-Fenster, in dem der Benutzer mit der **LandingPage** begrüsst wird.
Darin findet er sämtliche Beispiel-Filme, die mithilfe der obenstehenden Filter gezielt gefiltert werden können.

![LandingPage](./images/OmniCinema_Landingpage.png)

<ol>
    <li>Nachdem der Benutzer die Filter ausgewählt hat (der Genrefilter erlaubt die gleichzeitige Auswahl mehrerer Genres), können die Filter mit dem Button <code>Set Filters</code> angewendet werden</li>
    <li>Die Filter lassen sich mit dem Button <code>Reset</code> zurücksetzen</li>
</ol>

![Set Filters](./images/OmniCinema_Landingpage_SetFilters.png)

<ol>
    <li>Nachdem ein Film ausgewählt wurde, erscheint die <b>FilmDetails-Seite</b>, die den Benutzer auf der linken Seite über den Film informiert</li>
    <li>Auf der rechten Seite werden alle Orte angezeigt, an denen der Film vorgeführt wird</li>
</ol>

![FilmDetails](./images/OmniCinema_FilmDetails.png)

Nachdem sich der Benutzer für einen Ort entschieden hat, werden alle Kinos aufgelistet, die eine Vorstellung des Films mit freien Plätzen anbieten.
![ChosenLocation](./images/OmniCinema_FilmDetails_ChosenLocation.png)

Nach der Auswahl eines Kinos kann die gewünschte Vorstellung ausgewählt werden. Dabei werden folgende Details angezeigt:
- Datum
- Beginnzeit
- Endzeit
- Saal
- Verfügbare Sitzplätze

Mit einem Klick auf `Book Now` wird der User zum **Saalplan** weitergeleitet, in dem die verfügbaren Plätze sichtbar sind.

![ChosenCinema](./images/OmniCinema_FilmDetails_ChosenLocationAndHall.png)

<ol>
    <li>Der Saalplan mit den Sitzplätzen</li>
    <li>Die Legende der Farbcodierung der Plätze</li>
    <li>Das <code>Book Seats</code> Button, der erscheint, sobald ein oder mehrere Sitzplätze ausgewählt wurden</li>
    <li>Die Buttons <code>Back</code> und <code>Home</code>, über die der Benutzer zur vorherigen Seite oder zur Startseite zurückkehren kann</li>
</ol>

![BookingView](./images/OmniCinema_BookingView.png)

Nachdem der Benutzer die gewünschten Sitzplätze ausgewählt hat, kann er mit dem Button `Book Seats` die Buchung abschliessen.<br>
Anschliessend wird eine Erfolgsmeldung angezeigt, in der die gebuchten Plätze aufgeführt sind.

![Success](./images/OmniCinema_BookingView_SuccessfulBooking.png)

Nach der Buchung wird der Saalplan aktualisiert, und die reservierten Sitzplätze erscheinen gemäss Farblegende in Grau.

Nun kann der Benutzer über den Button `Back` oder `Home` zur LandingPage zurückkehren und weitere Vorstellungen buchen.

![RefreshedSeatingplan](./images/OmniCinema_BookingView_RefreshedSeatingplan.png)

Hier ein Beispiel eines grösseren Saals:

![BookingViewWetzikon](./images/OmniCinema_BookingView_Wetzikon.png)

**OmniCinema beenden**

Das Programm kann mittels `X` in der rechten oberen Ecke geschlossen werden.

## Klassendiagramm

![Klassendiagramm](./docs/class_diagram.png)

## Architekturbeschreibung

Die Applikation basiert auf dem **MVC-Pattern** (Model-View-Controller) und verwendet zusätzlich das **Observer-Pattern**, um die GUI stets aktuell zu halten. Diese Architektur trennt die Applikation in drei Hauptkomponenten:

- **Model**: Dieser Layer enthält die zentralen Datenstrukturen wie `Film`, `CinemaHall`, `Seat` und `Screening`. Diese Klassen repräsentieren die Kerninformationen der Applikation. Beispielsweise wird `Film` als `Record` implementiert, um unveränderliche Daten zu speichern. Enums wie `Location`, `Genres` und `Sprachen` sorgen für konsistente und valide Werte.

- **View**: Die View stellt die grafische Benutzeroberfläche (GUI) bereit, um Daten anzuzeigen und Benutzerinteraktionen zu ermöglichen. Beispiele hierfür sind `LandingPageController` und `BookingViewController`.

- **Controller**: Dieser Layer verarbeitet die Logik der Applikation und steuert die Interaktion zwischen Model und View. Controller wie `LandingPageService` und `BookingService` nehmen Benutzereingaben entgegen und aktualisieren das Model oder die View entsprechend.

### Ablauf des Observer-Patterns

1. **Erstellung der Observable**:  
   `BookingService` und `LandingPageService` erweitern `BaseObservable`, wodurch sie die Methoden `addObserver` und `notifyObservers` nutzen können.

2. **Registrierung der Observer**:  
   GUI-Komponenten wie `BookingViewController` oder `LandingPageController` registrieren sich als Observer, um auf Änderungen zu reagieren.

3. **Änderung des Zustands**:  
   Bei Änderungen, z. B. einer Sitzplatzbuchung in `BookingService` oder einer neuen Vorstellung in `LandingPageService`, wird der Zustand aktualisiert.

4. **Benachrichtigung der Observer**:  
   Die Methode `notifyObservers` ruft die `update`-Methoden der registrierten Observer auf, z. B. `SeatObserver` oder `ScreeningObserver`.

5. **Aktualisierung der GUI**:  
   Die Observer aktualisieren die GUI, um den neuen Zustand anzuzeigen, z. B. durch Markierung eines gebuchten Sitzes oder das Hinzufügen einer neuen Filmvorführung (Screening).

Die gewählte Architektur bietet klare Verantwortlichkeiten, erleichtert die Fehlersuche und ermöglicht Änderungen in einer Komponente, ohne andere zu beeinflussen. 
Sie unterstützt die Erweiterbarkeit, indem neue Features wie eine `AdminView` hinzugefügt werden können, ohne bestehende Logik zu ändern. 
Die Wiederverwendbarkeit der Model-Klassen wie `Cinema` und `Film` in anderen Kontexten wird ebenfalls gewährleistet. 
Zudem verbessert die Trennung der Logik in Controller-Klassen die Testbarkeit, da Methoden wie `findScreeningsByDate` in der Klasse `Cinema` unabhängig von der GUI getestet werden können. 
Enums und zentrale Datenverwaltung sorgen für Konsistenz und Datenintegrität.

### Future Planned Features

Für eine finale Version von OmniCinema sind folgende Features geplant:

- Digitale Buchungsbestätigung mit QR-Code nach erfolgreicher Zahlung.
- Integration von Kino-APIs oder Partnerschaften mit Kinos zur Bereitstellung aktueller Daten.
- Entwicklung einer mobilen App zusätzlich zur Webanwendung.

## Testkonzept

Das Testkonzept findet man [hier](./docs/Testkonzept.md).

## Technische Details

### Branching Policy

Für jeden zu implementierenden Feature wird ein Feature-Branch erstellt. Beim Erledigen des Features wird ein Pull
Request (PR) erstellt, welcher von einem anderen Team-Member geprüft und genehmigt wird.
Nach der Genehmigung wird das Feature im main-Branch gemerged.

### PR Policy

PR's werden zu einem regulären Zeitpunkt von uns alle angeschaut und geprüft. Mittels Kommentar- und Reviewfunktion im
GitHub Issues wird Feedback abgegeben.

2 PR's bei denen Feedback gegeben wurde und die daraufhin bearbeitet wurden, sind die folgenden:
- [PR #25 - Working FilmDetails classes ](https://github.zhaw.ch/PM2-IT24tbWIN-mach-welj-bats/team02-umami-projekt2-omnicinema/pull/25)
- [PR #39 - bookingviewgui anzeigen lassen](https://github.zhaw.ch/PM2-IT24tbWIN-mach-welj-bats/team02-umami-projekt2-omnicinema/pull/39)

## Kontakt
Falls Sie Fragen, Anregungen oder Bedenken haben, zögern Sie bitte nicht, uns zu kontaktieren.

- Blerinë Berisha (berisbl1@students.zhaw.ch)
- Michalis Chatzimichalis (chamic01@students.zhaw.ch)
- Maathumitha Jeyananthan (jeyanmaa@students.zhaw.ch)
