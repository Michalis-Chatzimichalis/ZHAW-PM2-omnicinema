# OmniCinema

## Inhaltsverzeichnis

<!-- TOC -->

* [Klassendiagramm](#klassendiagramm)
  * [Erläuterung des MVC-Patterns](#erläuterung-des-mvc-patterns)
* [Testkonzept](#testkonzept)
* [Technische Details](#technische-details)
  *  [Branching Policy](#branching-policy)
  * [PR Policy](#pr-policy)
* [Kontakt](#kontakt)

<!-- TOC -->

## Klassendiagramm

Provisorisches Klassendiagramm
![Klassendiagramm](./docs/class_diagram.png)

### Architekturbeschreibung

Die Klassen sind in Modelle, Controller und Views unterteilt. Models sind die Datenstrukturen, die Controller sind die
Logik und Views sind die Darstellung der Daten. Um die Übersichtlichkeit zu erhöhen, sind die Klassen in dementsprechende Pakete unterteilt.<br>

Wir haben uns entschieden, die Klassen so zu unterteilen, damit die Erstellung eines Prototyps leichter fällt, aber die Weiterentwicklung der Applikation
nicht erschwert. Wir haben **Datenstrukturklassen** ("Model"), welche die wichtigsten Daten der Applikation beinhalten. Ebenfalls haben wir **Controller-Klassen**, welche die Logik der Applikation beinhalten.
Zum Schluss haben wir **GUI-Klassen** ("Views"), welche die Darstellung der Daten beinhalten. Da diese Klassen in separate Pakete unterteilt sind, können wir die Funktionalität des
Buchungssystems so realitätsgetreu wie möglich simulieren.<br>

Ebenfalls benutzen wir das **Observer-Pattern**, um die GUI-Klassen über Änderungen in den Datenstrukturklassen zu informieren.So können wir sicherstellen, dass die GUI immer die aktuellsten Daten anzeigt. 
Beispielsweise soll in der Buchung aktualisiert werden, wenn Sitze während dem laufenden Buchungsprozess schon gebucht wurden (`SeatObserver`).
Ebenfalls soll die LandingPage aktualisiert werden, wenn ein Sitz gebucht wurde. Hierfür brauchen wir den `ScreeningObserver`, da dieser die Anzahl freier Sitze aktualisieren muss.

Die Klasse `Film` wird als Record erstellt, da die keine Logik beinhaltet. Sie ist nur eine Datenstruktur, die die wichtigsten Informationen über den Film enthält. 
Da die Objekte auch nie geändert werden, ist ein Record die beste Wahl.<br>
Für die `Location`, die `Genres` und `Sprachen` haben wir uns entschieden, diese als **Enum** zu erstellen, da diese nur eine begrenzte Anzahl an Werten haben und sich nicht ändern. 
Bei der Erweiterung der Applikation zur finalen Version, müsste dies angepasst werden, um das Skalieren zu ermöglichen/vereinfachen. 
Bei der `AgeRestriction` macht dies Sinn, da die Altersfreigabe nicht geändert werden kann.

## Testkonzept

Das Testkonzept ist in aufgeführt: [Testkonzept](./docs/Testkonzept.md)

## Technische Details

### Branching Policy

Für jeden zu implementierenden Feature wird ein Feature-Branch erstellt. Beim Erledigen des Features wird ein Pull
Request (PR) erstellt, welcher von einem anderen Team-Member geprüft und genehmigt wird.
Nach der Genehmigung wird das Feature im main-Branch gemerged.

### PR Policy

PR's werden zu einem regulären Zeitpunkt von uns alle angeschaut und geprüft. Mittels Kommentar- und Reviewfunktion im
GitHub Issues wird Feedback abgegeben.

## Kontakt

Falls Sie Fragen, Anregungen oder Bedenken haben, zögern Sie bitte nicht, uns zu kontaktieren.

- Blerinë Berisha (berisbl1@students.zhaw.ch)
- Michalis Chatzimichalis (chamic01@students.zhaw.ch)
- Maathumitha Jeyananthan (jeyanmaa@students.zhaw.ch)
