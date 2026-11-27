package learning.errorhandling

/** Definizione. Un match rende esplicita la gestione delle alternative di un
  * risultato. Finalità. Associare a ogni errore un comportamento specifico.
  * Sintassi. Copri Left e Right se usi Either.
  */
object ErrorHandlingWithPatternMatching:
  // Esempio fondamentale. Copri Left e Right se usi Either.
  def label(result: Either[String, Int]): String = result match
    case Right(n)    => s"ottenuto $n"
    case Left(error) => s"errore $error"

  // Esempi aggiuntivi.
  enum Error:
    case Missing, Invalid
  def status(result: Either[Error, Int]): Int = result match
    case Right(_)            => 200
    case Left(Error.Missing) => 404
    case Left(Error.Invalid) => 400

  // Semantica. Gli errori rappresentati come dati seguono il flusso normale e l'esaustività può essere verificata staticamente.
  // Confronto con Java. Con sealed interface e switch Java si può ottenere un modello simile.
  // Errori comuni. Un catch non intercetta Left perché Left è solo un valore.
  // Best practice. Elenca tutti gli errori del dominio quando l'aggiunta di un caso richiede attenzione.
  // Esercizi
  // 1. Aggiungi un terzo errore.
  // 2. Restituisci un messaggio insieme allo stato.
