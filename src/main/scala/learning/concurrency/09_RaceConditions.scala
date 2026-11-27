package learning.concurrency

/** Definizione. Una race condition si manifesta quando l'esito dipende da
  * un'interferenza temporale non controllata. Finalità. Mostrare dove si perde
  * un aggiornamento concorrente e come renderlo indivisibile. Sintassi.
  * Confronta un aggiornamento non atomico con incrementAndGet di AtomicInteger.
  */
object RaceConditions:
  // Esempio fondamentale. Confronta un aggiornamento non atomico con incrementAndGet di AtomicInteger.
  class UnsafeCounter:
    private var value = 0
    def increment(): Unit = value += 1

  // Esempi aggiuntivi.
  class SafeCounter:
    private val value = new java.util.concurrent.atomic.AtomicInteger(0)
    def increment(): Int = value.incrementAndGet()
    def current: Int = value.get()

  // Semantica. value += 1 comprende lettura, somma e scrittura; due chiamanti possono perdere un incremento.
  // Confronto con Java. AtomicInteger è la stessa classe standard della JVM usata da Java.
  // Errori comuni. volatile da solo non rende atomica la sequenza leggi-modifica-scrivi.
  // Best practice. Proteggi anche gli invarianti su più variabili, per i quali un singolo contatore atomico può non bastare.
  // Esercizi
  // 1. Riproduci il rischio con due worker.
  // 2. Progetta un aggiornamento atomico che aggiunga due.
