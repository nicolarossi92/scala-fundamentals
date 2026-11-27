package learning.functionalprogramming

/** Definizione. Un tipo di dati algebrico combina alternative e componenti
  * tipizzate. Finalità. Rappresentare le alternative e i relativi dati con una
  * singola firma. Sintassi. Usa un enum con casi, alcuni dei quali possono
  * avere più campi.
  */
object AlgebraicDataTypes:
  // Esempio fondamentale. Usa un enum con casi, alcuni dei quali possono avere più campi.
  enum Payment:
    case Cash(amount: Int)
    case Card(amount: Int, lastFour: String)

  // Esempi aggiuntivi.
  def amount(payment: Payment): Int = payment match
    case Payment.Cash(n)    => n
    case Payment.Card(n, _) => n

  // Semantica. I casi formano una somma e le componenti di ciascun caso un prodotto.
  // Confronto con Java. Java combina sealed interface e record per forme equivalenti.
  // Errori comuni. Usare un flag e campi indipendenti può ammettere combinazioni senza senso.
  // Best practice. Riserva una forma distinta a ogni caso che richiede informazioni o comportamento diversi.
  // Esercizi
  // 1. Aggiungi GiftCard.
  // 2. Scrivi una descrizione per ogni caso.
