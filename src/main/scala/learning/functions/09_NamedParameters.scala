package learning.functions

/** Definizione. Gli argomenti nominati esplicitano il parametro associato al
  * valore. Finalità. Chiarire l'uso di argomenti dello stesso tipo. Sintassi.
  * Invoca con parametro = valore e riordina gli argomenti nominati.
  */
object NamedParameters {
  // Esempio fondamentale. Invoca con parametro = valore e riordina gli argomenti nominati.
  def area(width: Int, height: Int): Int = width * height
  val first = area(width = 2, height = 3)

  // Esempi aggiuntivi. Chiarire l'uso di argomenti dello stesso tipo.
  val reordered = area(height = 5, width = 4)

  // Semantica. I nomi fanno parte dell'interfaccia sorgente.
  // Confronto con Java. Java passa argomenti per posizione.
  // Errori comuni. area(length = 2, height = 3) usa un nome sconosciuto.
  // Best practice. Nomina valori facilmente confondibili, soprattutto le opzioni booleane.
  // Esercizi
  // 1. Scrivi una chiamata posizionale.
  // 2. Nomina due opzioni booleane.
}
