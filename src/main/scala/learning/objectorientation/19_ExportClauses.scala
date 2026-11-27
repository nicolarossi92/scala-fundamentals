package learning.objectorientation

/** Definizione. export espone membri di un altro valore dalla propria
  * interfaccia. Finalità. Esporre parte di un componente mantenendo separati i
  * suoi dettagli interni. Sintassi. Scrivi export ricevitore.membro o usa
  * selettori.
  */
object ExportClauses:
  // Esempio fondamentale. Scrivi export ricevitore.membro o usa selettori.
  class Engine:
    def start(): String = "avviato"
  class Car(engine: Engine):
    export engine.start

  // Esempi aggiuntivi.
  val car = new Car(new Engine)
  val status = car.start()

  // Semantica. Il compilatore genera membri di inoltro, senza richiedere ereditarietà da Engine.
  // Confronto con Java. Java richiede ordinariamente metodi deleganti espliciti.
  // Errori comuni. Un export con nomi in conflitto può produrre membri duplicati.
  // Best practice. Esporta membri mirati per controllare la superficie dell'API.
  // Esercizi
  // 1. Esporta anche stop.
  // 2. Rinomina start tramite as.
