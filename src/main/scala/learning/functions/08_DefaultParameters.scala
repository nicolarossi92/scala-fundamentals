package learning.functions

/** Definizione. Un valore di default viene scelto se manca il relativo
  * argomento. Finalità. Gestire le chiamate comuni con una firma sola.
  * Sintassi. Dichiara parametro: Tipo = espressione.
  */
object DefaultParameters {
  // Esempio fondamentale. Dichiara parametro: Tipo = espressione.
  def label(text: String, prefix: String = "INFO"): String = s"$prefix $text"
  val regular = label("pronto")

  // Esempi aggiuntivi. Gestire le chiamate comuni con una firma sola.
  val warning = label("riprova", "WARN")

  // Semantica. Il compilatore inserisce una chiamata al getter del default.
  // Confronto con Java. Java usa spesso overload o builder.
  // Errori comuni. Overload con default possono generare getter incompatibili.
  // Best practice. Scegli default prevedibili e documenta quando vengono calcolati.
  // Esercizi
  // 1. Aggiungi un parametro facoltativo.
  // 2. Usa un'espressione come default.
}
