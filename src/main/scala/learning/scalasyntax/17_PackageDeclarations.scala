package learning.scalasyntax

/** Definizione. La dichiarazione package colloca definizioni in uno spazio dei
  * nomi. Finalità. Organizzare definizioni con nomi qualificati e scope
  * riconoscibili. Sintassi. Usa package a.b in testata o package nome: per una
  * regione annidata.
  */
// Esempio fondamentale. Usa package a.b in testata o package nome: per una regione annidata.
val qualifiedName = "learning.scalasyntax.PackageDeclarations"

// Esempi aggiuntivi.
package examples:
  object PackageMarker:
    val path = "learning.scalasyntax.examples"
object NestedPackageExample:
  val path = examples.PackageMarker.path

// Semantica. Il compilatore risolve i nomi qualificati usando le dichiarazioni, indipendentemente dalla convenzione del percorso su disco.
// Confronto con Java. Un sorgente Java dichiara normalmente un solo package per unità.
// Errori comuni. Cambiare cartella senza aggiornare package non cambia il nome qualificato Scala.
// Best practice. Mantieni coerenti i percorsi dei sorgenti e i package per facilitare la navigazione.
// Esercizi
// 1. Aggiungi un secondo package annidato.
// 2. Accedi a PackageMarker con il percorso completo.
