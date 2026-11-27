package learning.objectorientation

/** Definizione. Un companion condivide nome e file con una classe o un trait.
  * Finalità. Concentrare costruzione e operazioni sul tipo in un unico punto.
  * Sintassi. Dichiara class Nome e object Nome nella stessa unità.
  */
object CompanionObjects:
  // Esempio fondamentale. Dichiara class Nome e object Nome nella stessa unità.
  class Account private (val id: Int)
  object Account:
    def open(id: Int): Account = new Account(id)

  // Esempi aggiuntivi.
  val account = Account.open(7)
  def read(account: Account): Int = account.id

  // Semantica. Classe e companion accedono ai rispettivi membri privati.
  // Confronto con Java. Java può collocare la factory statica nella classe.
  // Errori comuni. Separare le dichiarazioni in file distinti non crea un companion valido.
  // Best practice. Usa una factory dal nome esplicito quando il modo di costruire ha significato.
  // Esercizi
  // 1. Aggiungi validazione alla factory.
  // 2. Rendi privato il campo e leggilo nel companion.
