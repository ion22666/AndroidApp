# Împrumuturi Bancare

Aplicație Android pentru evidența împrumuturilor bancare, realizată în Java.

## Tehnologii

- Java 17
- Android SDK 35
- Gradle 8.9
- SQLite pentru stocare locală
- Interfață XML, fără biblioteci externe

## Funcționalități

- Adăugarea, modificarea și ștergerea împrumuturilor
- Vizualizarea detaliilor unui împrumut
- Căutarea după numele împrumutatului
- Filtrarea după status: Activ, Achitat sau Restant
- Calcularea ratei lunare și a dobânzii totale estimate
- Salvarea datelor local, în SQLite

Moneda utilizată: MDL.

## Cerințe

Pentru a deschide și compila proiectul pe un calculator nou sunt necesare:

- Android Studio
- JDK 17
- Android SDK Platform 35
- Android SDK Build-Tools 35.0.0
- Gradle 8.9

În Android Studio, JDK-ul poate fi selectat din **Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK**. Poți utiliza JDK 17 sau JBR-ul inclus în Android Studio dacă este versiunea 17.

## Deschiderea proiectului în Android Studio

1. Instalează Android Studio de pe [developer.android.com/studio](https://developer.android.com/studio).
2. Instalează Git de pe [git-scm.com](https://git-scm.com/downloads), dacă nu este deja instalat.
3. Deschide Command Prompt sau PowerShell și clonează repository-ul:

   ```bash
   git clone https://github.com/ion22666/AndroidApp.git
   ```

4. În Android Studio, selectează **Open** și alege directorul `AndroidApp` descărcat.
5. Așteaptă sincronizarea proiectului Gradle. Dacă Android Studio solicită instalarea unor componente SDK, acceptă instalarea.
6. Verifică în **Tools → SDK Manager** că sunt instalate:
   - Android SDK Platform 35
   - Android SDK Build-Tools 35.0.0
7. Verifică în setările Gradle că este selectat JDK 17.
8. După finalizarea sincronizării, proiectul poate fi compilat și pornit.

## Rularea aplicației

Aplicația Android nu rulează direct ca un program Windows. Pentru a o testa pe calculator ai nevoie de un dispozitiv Android conectat prin USB sau de un emulator.

### Varianta A: Emulator Android

1. În Android Studio, deschide **Tools → Device Manager**.
2. Selectează **Create Virtual Device**.
3. Alege un model de telefon și o imagine de sistem Android compatibilă.
4. Pornește emulatorul.
5. Apasă butonul **Run** din Android Studio și selectează emulatorul.

### Varianta B: Telefon Android

1. Activează **Developer options** și **USB debugging** pe telefon.
2. Conectează telefonul la calculator prin USB.
3. Acceptă solicitarea de autorizare USB debugging de pe telefon.
4. Selectează telefonul în lista de dispozitive din Android Studio.
5. Apasă **Run**.

## Generarea fișierului APK

Pentru a genera manual versiunea de test:

1. Deschide terminalul în directorul principal al proiectului.
2. Rulează:

   ```bash
   gradle assembleDebug
   ```

   Este necesar Gradle 8.9 instalat și disponibil în PATH.

3. După compilare, APK-ul se găsește la:

   ```
   app/build/outputs/apk/debug/app-debug.apk
   ```

Fișierul `app-debug.apk` poate fi transferat pe un telefon Android și instalat. Este posibil să fie necesară activarea permisiunii de instalare a aplicațiilor din surse necunoscute pentru aplicația folosită la deschiderea APK-ului.

## Descărcarea APK-ului din GitHub Actions

Repository-ul include un workflow care compilează automat aplicația și publică APK-ul ca artifact.

1. Deschide fila **Actions** din repository: [GitHub Actions](https://github.com/ion22666/AndroidApp/actions).
2. Selectează workflow-ul **Build Android APK**.
3. Deschide ultima rulare finalizată cu succes.
4. În secțiunea **Artifacts**, descarcă arhiva `AndroidApp-APK`.
5. Dezarhivează fișierul descărcat. În interior se află `app-debug.apk`.
6. Transferă APK-ul pe telefon și instalează-l.

Workflow-ul pornește automat la fiecare push pe ramura `main`. Poate fi pornit și manual din fila Actions, folosind **Run workflow**.

## Note

- Aplicația utilizează SQLite, deci datele sunt stocate local pe dispozitivul pe care rulează aplicația.
- Dezinstalarea aplicației poate șterge datele locale ale acesteia.
- APK-ul generat de workflow este o versiune de debug, destinată testării, nu o versiune semnată pentru publicarea în Google Play.
