COBWEB FIREWORK — Fabric 1.21.4

Co robi:
- Pozwala przejść kontrolę isFallFlying dla gracza z Elytrą, gdy jego hitbox
  znajduje się w pajęczynie. Dzięki temu próba użycia rakiety nie powinna być
  blokowana przez ten warunek.
- Nie usuwa pajęczyn i nie zmienia ich bloku.

Ważne:
- Projekt jest przygotowany dla Minecraft 1.21.4, Java 21, Fabric.
- To projekt źródłowy do zbudowania pliku JAR przez GitHub Actions.
- W multiplayerze serwer również musi mieć ten mod. Sam mod po stronie klienta
  nie może wymusić akceptacji użycia rakiety przez serwer.
- Nie mogę zagwarantować działania na każdym kliencie/serwerze bez testu w grze.

Budowanie:
1. Wgraj cały folder projektu do repozytorium GitHub.
2. Otwórz zakładkę Actions.
3. Uruchom workflow "Build Minecraft mod" (Run workflow).
4. Po zakończeniu pobierz artifact "cobweb-firework".
