package learning.typesystem

/** Definizione. Un tipo letterale contiene il valore costante indicato.
  * Finalità. Codificare a livello statico l'esatto valore di una costante.
  * Sintassi. Usa un letterale come tipo, per esempio : 200.
  */
object LiteralTypes:
  // Esempio fondamentale. Usa un letterale come tipo, per esempio : 200.
  val ok: 200 = 200

  // Esempi aggiuntivi.
  def accepted(code: 200): String = s"stato $code"
  val result = accepted(ok)

  // Semantica. Il compilatore distingue 200 da 201 e può impedire di passare un codice diverso.
  // Confronto con Java. Java ha costanti ma non generalizza il loro valore a tipi letterali nei parametri.
  // Errori comuni. Annotare ok come Int perde la prova di avere esattamente 200.
  // Best practice. Riserva i tipi letterali a protocolli o invarianti che beneficiano della precisione.
  // Esercizi
  // 1. Definisci un parametro di tipo "read".
  // 2. Combina due codici in un'unione.
