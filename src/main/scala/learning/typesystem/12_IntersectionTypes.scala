package learning.typesystem

/** Definizione. Un'intersezione richiede che un valore soddisfi tutti i tipi
  * elencati. Finalità. Richiedere più capacità da uno stesso valore. Sintassi.
  * Scrivi A & B e usa i membri garantiti da entrambi.
  */
object IntersectionTypes:
  // Esempio fondamentale. Scrivi A & B e usa i membri garantiti da entrambi.
  trait Named:
    def name: String
  trait Sized:
    def size: Int
  def label(value: Named & Sized): String = s"${value.name} ${value.size}"

  // Esempi aggiuntivi.
  class File(val name: String, val size: Int) extends Named with Sized
  val output = label(new File("a", 5))

  // Semantica. Il compilatore richiede entrambe le capacità e rifiuta un valore che ne implementa solo una.
  // Confronto con Java. Java ammette intersezioni soprattutto in bound generici e cast.
  // Errori comuni. Un parametro dichiarato solo Named non consente di usare size.
  // Best practice. Usa l'intersezione alla frontiera di composizione senza introdurre un sottotipo nominale inutile.
  // Esercizi
  // 1. Aggiungi una terza capacità.
  // 2. Crea una seconda implementazione compatibile.
