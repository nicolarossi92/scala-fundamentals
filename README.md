# Imparare Scala 3 dai sorgenti

Manuale in italiano per sviluppatori Java. Ogni lezione presenta un concetto, esempi Scala 3, il confronto con Java e due esercizi senza soluzione.

## Compilazione ed esecuzione

Dal terminale nella directory del progetto, con JDK e sbt disponibili, esegui `sbt compile`. Per avviare la lezione su `@main` usa `sbt "runMain learning.scalasyntax.greetLearner Ada"`. Per esplorare altre definizioni avvia `sbt console` e usa i nomi qualificati degli oggetti.

Per provare una macro da un sorgente distinto, in `sbt console` valuta `learning.metaprogramming.BasicMacros.increment(41)`. Gli argomenti di tipo nominati sono sperimentali e vengono presentati con un esempio commentato e un equivalente compilabile per Scala 3.3.9.

- [Guide Scala 3 sulle macro](https://docs.scala-lang.org/scala3/guides/macros/macros.html)
- [Riferimento sugli argomenti di tipo nominati](https://docs.scala-lang.org/scala3/reference/experimental/named-typeargs.html)

## Percorso consigliato

Inizia da fondamentali e funzioni, poi passa a oggetti, pattern matching e collezioni. Studia le comprehension prima della gestione degli errori, poi affronta tipi generici e bound prima della varianza e delle astrazioni contestuali. Affronta le astrazioni funzionali dopo tipi generici e type class. Studia metaprogrammazione dopo `inline`, tipi e type class, e concorrenza dopo funzioni di ordine superiore e gestione degli errori. Consulta la sintassi trasversalmente. I file sono ordinati per lo studio e ogni sezione indica il livello di partenza. Gli argomenti avanzati di una sezione iniziale sono marcati separatamente.

## Package

- [fundamentals](#fundamentals) · base
- [functions](#functions) · base
- [objectorientation](#objectorientation) · base
- [patternmatching](#patternmatching) · intermedia
- [collections](#collections) · intermedia
- [errorhandling](#errorhandling) · intermedia
- [typesystem](#typesystem) · avanzata
- [contextualabstractions](#contextualabstractions) · avanzata
- [functionalprogramming](#functionalprogramming) · avanzata
- [metaprogramming](#metaprogramming) · avanzata
- [concurrency](#concurrency) · avanzata
- [scalasyntax](#scalasyntax) · base

### fundamentals

- [Val And Var](src/main/scala/learning/fundamentals/01_ValAndVar.scala) · Un val fissa il riferimento, una var può ricevere un nuovo valore.
- [Type Inference](src/main/scala/learning/fundamentals/02_TypeInference.scala) · L'inferenza ricava tipi da inizializzatori e contesto.
- [Basic Types](src/main/scala/learning/fundamentals/03_BasicTypes.scala) · Scala espone tipi numerici, Boolean, Char e String.
- [Expressions Vs Statements](src/main/scala/learning/fundamentals/04_ExpressionsVsStatements.scala) · Costrutti come if producono un valore utilizzabile.
- [Code Blocks](src/main/scala/learning/fundamentals/05_CodeBlocks.scala) · Un blocco raggruppa definizioni ed espressioni con scope locale.
- [String Interpolation](src/main/scala/learning/fundamentals/06_StringInterpolation.scala) · L'interpolazione inserisce valori dentro un letterale di stringa.
- [Tuples](src/main/scala/learning/fundamentals/07_Tuples.scala) · Una tupla raggruppa valori anche eterogenei per posizione.
- [Lazy Val](src/main/scala/learning/fundamentals/08_LazyVal.scala) · Un lazy val differisce il calcolo fino al primo accesso riuscito.
- [Unit](src/main/scala/learning/fundamentals/09_Unit.scala) · Unit ha il solo valore () e rappresenta assenza di un risultato informativo.
- [Nothing](src/main/scala/learning/fundamentals/10_Nothing.scala) · **intermedia** · Nothing è il tipo inferiore della gerarchia Scala e non possiede valori.
- [Null](src/main/scala/learning/fundamentals/11_Null.scala) · Null è il tipo del letterale null, ammesso nei tipi riferimento con le opzioni del progetto.
- [Type Hierarchy](src/main/scala/learning/fundamentals/12_TypeHierarchy.scala) · **intermedia** · Any è la radice, AnyVal raggruppa i tipi valore, AnyRef i riferimenti e Matchable indica valori strutturalmente ispezionabili.

### functions

- [Method Definitions](src/main/scala/learning/functions/01_MethodDefinitions.scala) · Un metodo associa un nome a un calcolo invocabile.
- [Function Values](src/main/scala/learning/functions/02_FunctionValues.scala) · Un valore funzione rappresenta un comportamento memorizzabile.
- [Anonymous Functions](src/main/scala/learning/functions/03_AnonymousFunctions.scala) · Una lambda definisce una funzione senza dichiarare un metodo.
- [Higher Order Functions](src/main/scala/learning/functions/04_HigherOrderFunctions.scala) · Una funzione di ordine superiore riceve o restituisce funzioni.
- [First Class Functions](src/main/scala/learning/functions/05_FirstClassFunctions.scala) · Le funzioni sono valori passabili, restituibili e assegnabili.
- [Eta Expansion](src/main/scala/learning/functions/06_EtaExpansion.scala) · L'eta expansion trasforma un riferimento a metodo in un valore funzione.
- [Placeholder Syntax](src/main/scala/learning/functions/07_PlaceholderSyntax.scala) · Il segnaposto _ abbrevia i parametri di una lambda.
- [Default Parameters](src/main/scala/learning/functions/08_DefaultParameters.scala) · Un valore di default viene scelto se manca il relativo argomento.
- [Named Parameters](src/main/scala/learning/functions/09_NamedParameters.scala) · Gli argomenti nominati esplicitano il parametro associato al valore.
- [Repeated Parameters](src/main/scala/learning/functions/10_RepeatedParameters.scala) · Un parametro ripetuto accetta zero o più valori omogenei.
- [Multiple Parameter Lists](src/main/scala/learning/functions/11_MultipleParameterLists.scala) · Un metodo può raggruppare i parametri in più liste.
- [Currying](src/main/scala/learning/functions/12_Currying.scala) · Il currying trasforma una funzione multiargomento in funzioni unarie annidate.
- [Partial Application](src/main/scala/learning/functions/13_PartialApplication.scala) · L'applicazione parziale fissa alcuni argomenti di una funzione.
- [Partial Functions](src/main/scala/learning/functions/14_PartialFunctions.scala) · **intermedia** · Una PartialFunction descrive una trasformazione definita solo su alcuni input.
- [Call By Value](src/main/scala/learning/functions/15_CallByValue.scala) · Un argomento per valore è calcolato prima di entrare nel metodo.
- [Call By Name](src/main/scala/learning/functions/16_CallByName.scala) · **intermedia** · Un argomento per nome viene valutato a ogni accesso.
- [Closures](src/main/scala/learning/functions/17_Closures.scala) · Una closure cattura definizioni del proprio ambiente lessicale.
- [Recursion](src/main/scala/learning/functions/18_Recursion.scala) · Una definizione ricorsiva chiama se stessa su un problema ridotto.
- [Tail Recursion](src/main/scala/learning/functions/19_TailRecursion.scala) · **intermedia** · Una chiamata in coda restituisce direttamente il proprio risultato.
- [Function Composition](src/main/scala/learning/functions/20_FunctionComposition.scala) · La composizione concatena l'uscita di una funzione con l'ingresso di un'altra.
- [Infix Methods](src/main/scala/learning/functions/21_InfixMethods.scala) · Un metodo infix può comparire fra ricevitore e argomento.

### objectorientation

- [Classes](src/main/scala/learning/objectorientation/01_Classes.scala) · Una classe definisce un tipo e il comportamento delle istanze.
- [Primary Constructors](src/main/scala/learning/objectorientation/02_PrimaryConstructors.scala) · Il costruttore primario coincide con l'inizializzazione della classe.
- [Auxiliary Constructors](src/main/scala/learning/objectorientation/03_AuxiliaryConstructors.scala) · Un costruttore ausiliario fornisce un percorso di inizializzazione alternativo.
- [Constructor Parameters](src/main/scala/learning/objectorientation/04_ConstructorParameters.scala) · I parametri del costruttore possono restare interni o diventare proprietà.
- [Objects](src/main/scala/learning/objectorientation/05_Objects.scala) · Un object definisce un singleton con un nome stabile.
- [Companion Objects](src/main/scala/learning/objectorientation/06_CompanionObjects.scala) · Un companion condivide nome e file con una classe o un trait.
- [Apply Method](src/main/scala/learning/objectorientation/07_ApplyMethod.scala) · apply permette la chiamata di un valore come funzione.
- [Unapply Method](src/main/scala/learning/objectorientation/08_UnapplyMethod.scala) · unapply interpreta un valore in un pattern.
- [Case Classes](src/main/scala/learning/objectorientation/09_CaseClasses.scala) · Una case class è una classe orientata ai dati con operazioni generate.
- [Case Objects](src/main/scala/learning/objectorientation/10_CaseObjects.scala) · Un case object è un singleton adatto a un caso privo di parametri.
- [Copy Method](src/main/scala/learning/objectorientation/11_CopyMethod.scala) · copy costruisce una variante di una case class riusando i campi omessi.
- [Traits](src/main/scala/learning/objectorientation/12_Traits.scala) · Un trait descrive un comportamento componibile.
- [Trait Parameters](src/main/scala/learning/objectorientation/13_TraitParameters.scala) · Un trait può richiedere argomenti di inizializzazione.
- [Abstract Classes](src/main/scala/learning/objectorientation/14_AbstractClasses.scala) · Una classe astratta può fornire stato e lasciare membri da implementare.
- [Self Types](src/main/scala/learning/objectorientation/15_SelfTypes.scala) · **intermedia** · Un self type richiede che l'istanza mista soddisfi un altro tipo.
- [Sealed Classes](src/main/scala/learning/objectorientation/16_SealedClasses.scala) · Una classe sealed limita le sottoclassi dirette allo stesso file.
- [Sealed Traits](src/main/scala/learning/objectorientation/17_SealedTraits.scala) · Un sealed trait chiude la famiglia dei sottotipi diretti nel file.
- [Enums](src/main/scala/learning/objectorientation/18_Enums.scala) · Un enum raggruppa alternative anche con dati diversi.
- [Export Clauses](src/main/scala/learning/objectorientation/19_ExportClauses.scala) · **intermedia** · export espone membri di un altro valore dalla propria interfaccia.
- [Universal Apply](src/main/scala/learning/objectorientation/20_UniversalApply.scala) · Scala può sintetizzare una forma apply per costruire classi concrete senza new.
- [Access Modifiers](src/main/scala/learning/objectorientation/21_AccessModifiers.scala) · I modificatori di accesso limitano chi può usare un membro.

### patternmatching

- [Basic Pattern Matching](src/main/scala/learning/patternmatching/01_BasicPatternMatching.scala) · match seleziona il primo caso compatibile con un valore.
- [Literal Patterns](src/main/scala/learning/patternmatching/02_LiteralPatterns.scala) · Un pattern letterale riconosce un valore specifico.
- [Variable Patterns](src/main/scala/learning/patternmatching/03_VariablePatterns.scala) · Un pattern variabile cattura il valore corrente.
- [Type Patterns](src/main/scala/learning/patternmatching/04_TypePatterns.scala) · Un pattern di tipo controlla un tipo disponibile a runtime.
- [Constructor Patterns](src/main/scala/learning/patternmatching/05_ConstructorPatterns.scala) · I pattern di costruttore estraggono i componenti di un caso.
- [Tuple Patterns](src/main/scala/learning/patternmatching/06_TuplePatterns.scala) · Un pattern di tupla controlla e lega componenti per posizione.
- [Sequence Patterns](src/main/scala/learning/patternmatching/07_SequencePatterns.scala) · I pattern di sequenza descrivono forma e lunghezza dei dati.
- [Alternative Patterns](src/main/scala/learning/patternmatching/08_AlternativePatterns.scala) · Le alternative condividono un unico risultato tra più pattern.
- [Pattern Guards](src/main/scala/learning/patternmatching/09_PatternGuards.scala) · Una guardia aggiunge un predicato a un pattern già riuscito.
- [Variable Binding Patterns](src/main/scala/learning/patternmatching/10_VariableBindingPatterns.scala) · Un binding nomina il valore corrispondente a un sottopattern.
- [Extractors](src/main/scala/learning/patternmatching/11_Extractors.scala) · Un estrattore offre una vista del dato usabile nei pattern.
- [Custom Extractors](src/main/scala/learning/patternmatching/12_CustomExtractors.scala) · Un estrattore personalizzato può interpretare un valore senza cambiarne il tipo.
- [Nested Patterns](src/main/scala/learning/patternmatching/13_NestedPatterns.scala) · I pattern possono analizzare componenti interne ricorsivamente.
- [Exhaustive Pattern Matching](src/main/scala/learning/patternmatching/14_ExhaustivePatternMatching.scala) · Un match esaustivo copre ogni caso del tipo d'ingresso.
- [Algebraic Data Type Matching](src/main/scala/learning/patternmatching/15_AlgebraicDataTypeMatching.scala) · Il match decompone le alternative e i dati di un tipo algebrico.
- [Variable Declaration Patterns](src/main/scala/learning/patternmatching/16_VariableDeclarationPatterns.scala) · Una dichiarazione val può destrutturare un valore.

### collections

- [Immutable And Mutable Collections](src/main/scala/learning/collections/01_ImmutableAndMutableCollections.scala) · Le collezioni immutabili preservano i valori precedenti, le mutabili aggiornano un'istanza.
- [List](src/main/scala/learning/collections/02_List.scala) · List è una sequenza immutabile concatenata.
- [Vector](src/main/scala/learning/collections/03_Vector.scala) · Vector è una sequenza immutabile adatta anche agli accessi per indice.
- [Seq](src/main/scala/learning/collections/04_Seq.scala) · Seq rappresenta una sequenza ordinata con posizioni.
- [Set](src/main/scala/learning/collections/05_Set.scala) · Un Set contiene elementi unici secondo la sua regola di equivalenza.
- [Map](src/main/scala/learning/collections/06_Map.scala) · Map associa chiavi uniche a valori.
- [Array](src/main/scala/learning/collections/07_Array.scala) · Array è una struttura JVM mutabile a lunghezza fissa.
- [Iterator](src/main/scala/learning/collections/08_Iterator.scala) · Iterator espone un cursore consumabile sugli elementi.
- [Lazy List](src/main/scala/learning/collections/09_LazyList.scala) · LazyList calcola e memorizza gli elementi su richiesta.
- [Range](src/main/scala/learning/collections/10_Range.scala) · Range rappresenta una progressione di Int compatta.
- [Collection Views](src/main/scala/learning/collections/11_CollectionViews.scala) · Una view rinvia trasformazioni fino all'attraversamento.
- [Map Operation](src/main/scala/learning/collections/12_MapOperation.scala) · map trasforma ciascun elemento mediante una funzione.
- [Flat Map Operation](src/main/scala/learning/collections/13_FlatMapOperation.scala) · flatMap trasforma ciascun elemento in una raccolta e concatena i risultati.
- [Filter Operation](src/main/scala/learning/collections/14_FilterOperation.scala) · filter conserva gli elementi che soddisfano un predicato.
- [Collect Operation](src/main/scala/learning/collections/15_CollectOperation.scala) · collect filtra e trasforma secondo una funzione parziale.
- [Fold Left](src/main/scala/learning/collections/16_FoldLeft.scala) · foldLeft accumula da sinistra a partire da un valore iniziale.
- [Fold Right](src/main/scala/learning/collections/17_FoldRight.scala) · foldRight combina gli elementi a partire dal lato destro.
- [Reduce](src/main/scala/learning/collections/18_Reduce.scala) · reduce combina elementi senza un seme fornito dal chiamante.
- [Scan](src/main/scala/learning/collections/19_Scan.scala) · scanLeft restituisce gli stati intermedi di un accumulo.
- [Zip And Unzip](src/main/scala/learning/collections/20_ZipAndUnzip.scala) · zip accoppia posizioni corrispondenti e unzip separa le componenti.
- [Group By](src/main/scala/learning/collections/21_GroupBy.scala) · groupBy classifica ogni elemento sotto una chiave.
- [Partition](src/main/scala/learning/collections/22_Partition.scala) · partition divide gli elementi in due collezioni complementari.
- [Flatten](src/main/scala/learning/collections/23_Flatten.scala) · flatten rimuove un livello di raccolte annidate.
- [For Comprehension](src/main/scala/learning/collections/24_ForComprehension.scala) · Una for comprehension con yield costruisce un risultato dagli elementi visitati.
- [For Comprehension With Guards](src/main/scala/learning/collections/25_ForComprehensionWithGuards.scala) · Una guardia filtra gli elementi ammessi a una comprehension.
- [For Comprehension With Multiple Generators](src/main/scala/learning/collections/26_ForComprehensionWithMultipleGenerators.scala) · Più generatori visitano le combinazioni e possono usare i valori precedenti.
- [For Comprehension Desugaring](src/main/scala/learning/collections/27_ForComprehensionDesugaring.scala) · Il desugaring traduce for in combinazioni di metodi sul tipo del generatore.

### errorhandling

- [Exceptions](src/main/scala/learning/errorhandling/01_Exceptions.scala) · Un'eccezione interrompe il percorso normale e risale la pila.
- [Try Catch Finally](src/main/scala/learning/errorhandling/02_TryCatchFinally.scala) · try valuta un blocco e catch può gestire un'eccezione con pattern.
- [Option](src/main/scala/learning/errorhandling/03_Option.scala) · Option rappresenta presenza o assenza nel tipo.
- [Some And None](src/main/scala/learning/errorhandling/04_SomeAndNone.scala) · Some e None sono le due alternative di Option.
- [Either](src/main/scala/learning/errorhandling/05_Either.scala) · Either rappresenta due alternative tipizzate, convenzionalmente errore e successo.
- [Left And Right](src/main/scala/learning/errorhandling/06_LeftAndRight.scala) · Left e Right costruiscono e destrutturano i due casi di Either.
- [Try](src/main/scala/learning/errorhandling/07_Try.scala) · Try converte un calcolo che può lanciare in un dato contenente successo o eccezione.
- [Success And Failure](src/main/scala/learning/errorhandling/08_SuccessAndFailure.scala) · Success e Failure sono le alternative concrete di Try.
- [Using](src/main/scala/learning/errorhandling/09_Using.scala) · Using gestisce una risorsa e ne assicura il rilascio dopo il corpo.
- [Error Handling With Pattern Matching](src/main/scala/learning/errorhandling/10_ErrorHandlingWithPatternMatching.scala) · Un match rende esplicita la gestione delle alternative di un risultato.
- [Error Handling With For Comprehensions](src/main/scala/learning/errorhandling/11_ErrorHandlingWithForComprehensions.scala) · Una comprehension concatena operazioni che rappresentano il fallimento nei tipi.
- [Typed Error Modeling](src/main/scala/learning/errorhandling/12_TypedErrorModeling.scala) · Un errore tipizzato descrive nel contratto i fallimenti previsti dal dominio.

### typesystem

- [Type Aliases](src/main/scala/learning/typesystem/01_TypeAliases.scala) · Un alias assegna un altro nome allo stesso tipo.
- [Generic Types](src/main/scala/learning/typesystem/02_GenericTypes.scala) · Un tipo generico conserva una relazione tra i dati e il loro tipo.
- [Generic Methods](src/main/scala/learning/typesystem/03_GenericMethods.scala) · Un metodo generico accetta tipi scelti a ogni chiamata.
- [Type Parameters](src/main/scala/learning/typesystem/04_TypeParameters.scala) · I parametri di tipo dichiarano posizioni variabili nelle firme.
- [Upper Type Bounds](src/main/scala/learning/typesystem/05_UpperTypeBounds.scala) · Un limite superiore richiede che un tipo sia sottotipo di un altro.
- [Lower Type Bounds](src/main/scala/learning/typesystem/06_LowerTypeBounds.scala) · Un limite inferiore richiede che il nuovo tipo sia un supertipo di un altro.
- [Context Bounds](src/main/scala/learning/typesystem/07_ContextBounds.scala) · Un context bound richiede evidenza contestuale per un tipo.
- [Covariance](src/main/scala/learning/typesystem/08_Covariance.scala) · La covarianza conserva la direzione del sottotipo nei tipi parametrizzati.
- [Contravariance](src/main/scala/learning/typesystem/09_Contravariance.scala) · La contravarianza inverte la relazione di sottotipo nei tipi parametrizzati.
- [Invariance](src/main/scala/learning/typesystem/10_Invariance.scala) · L'invarianza non propaga relazioni di sottotipo attraverso il costruttore di tipo.
- [Union Types](src/main/scala/learning/typesystem/11_UnionTypes.scala) · Un'unione accetta valori appartenenti a uno dei tipi indicati.
- [Intersection Types](src/main/scala/learning/typesystem/12_IntersectionTypes.scala) · Un'intersezione richiede che un valore soddisfi tutti i tipi elencati.
- [Literal Types](src/main/scala/learning/typesystem/13_LiteralTypes.scala) · Un tipo letterale contiene il valore costante indicato.
- [Singleton Types](src/main/scala/learning/typesystem/14_SingletonTypes.scala) · Un singleton type identifica il valore di un percorso stabile o un letterale.
- [Opaque Types](src/main/scala/learning/typesystem/15_OpaqueTypes.scala) · Un tipo opaco nasconde la rappresentazione fuori dallo scope in cui viene definito.
- [Structural Types](src/main/scala/learning/typesystem/16_StructuralTypes.scala) · Un tipo strutturale richiede una forma di membri anziché un nome nominale.
- [Match Types](src/main/scala/learning/typesystem/17_MatchTypes.scala) · Un match type seleziona un tipo risultante secondo la forma del tipo in ingresso.
- [Dependent Types](src/main/scala/learning/typesystem/18_DependentTypes.scala) · Un tipo dipendente usa il nome di un valore nella firma di un altro elemento.
- [Path Dependent Types](src/main/scala/learning/typesystem/19_PathDependentTypes.scala) · Un membro di tipo selezionato su un'istanza può essere distinto da quello di un'altra.
- [Type Lambdas](src/main/scala/learning/typesystem/20_TypeLambdas.scala) · Una type lambda definisce un costruttore di tipo anonimo.
- [Higher Kinded Types](src/main/scala/learning/typesystem/21_HigherKindedTypes.scala) · Un parametro higher-kinded varia un costruttore di tipo.
- [Abstract Type Members](src/main/scala/learning/typesystem/22_AbstractTypeMembers.scala) · Un membro di tipo astratto lascia alla sottoclasse la scelta del tipo concreto.
- [Type Ascription](src/main/scala/learning/typesystem/23_TypeAscription.scala) · Un'ascrizione verifica un tipo atteso per un'espressione.
- [Type Evidence](src/main/scala/learning/typesystem/24_TypeEvidence.scala) · L'evidenza è un valore che prova una relazione statica tra tipi.

### contextualabstractions

- [Given Instances](src/main/scala/learning/contextualabstractions/01_GivenInstances.scala) · Una given fornisce un valore che il compilatore può risolvere dal tipo richiesto.
- [Using Clauses](src/main/scala/learning/contextualabstractions/02_UsingClauses.scala) · Una clausola using dichiara argomenti da risolvere dal contesto.
- [Anonymous Given Instances](src/main/scala/learning/contextualabstractions/03_AnonymousGivenInstances.scala) · Una given anonima omette il nome sorgente dell'istanza.
- [Parameterized Given Instances](src/main/scala/learning/contextualabstractions/04_ParameterizedGivenInstances.scala) · Una given parametrica costruisce istanze per una famiglia di tipi.
- [Summon](src/main/scala/learning/contextualabstractions/05_Summon.scala) · summon recupera un valore contestuale per tipo.
- [Extension Methods](src/main/scala/learning/contextualabstractions/06_ExtensionMethods.scala) · Un'extension aggiunge sintassi di metodo a un tipo esistente.
- [Context Functions](src/main/scala/learning/contextualabstractions/07_ContextFunctions.scala) · Una funzione contestuale rappresenta un calcolo che richiede un contesto quando è applicato.
- [Contextual Parameters](src/main/scala/learning/contextualabstractions/08_ContextualParameters.scala) · Un parametro contestuale rende una dipendenza disponibile nel corpo e ai suoi chiamati.
- [Implicit Conversions](src/main/scala/learning/contextualabstractions/09_ImplicitConversions.scala) · Una Conversion contestuale adatta un valore quando il tipo richiesto è diverso.
- [Type Classes](src/main/scala/learning/contextualabstractions/10_TypeClasses.scala) · Una type class definisce operazioni per un tipo senza modificarne la gerarchia.
- [Type Class Instances](src/main/scala/learning/contextualabstractions/11_TypeClassInstances.scala) · Un'istanza di type class definisce il comportamento per un tipo concreto.
- [Type Class Derivation](src/main/scala/learning/contextualabstractions/12_TypeClassDerivation.scala) · derives genera la given pubblica di una type class per un tipo compatibile.
- [Given Imports](src/main/scala/learning/contextualabstractions/13_GivenImports.scala) · Gli import given selezionano valori destinati alla risoluzione contestuale.
- [Contextual Resolution](src/main/scala/learning/contextualabstractions/14_ContextualResolution.scala) · La risoluzione contestuale cerca un valore compatibile con il tipo richiesto.

### functionalprogramming

- [Immutability](src/main/scala/learning/functionalprogramming/01_Immutability.scala) · Un valore immutabile mantiene il contenuto dopo la costruzione.
- [Pure Functions](src/main/scala/learning/functionalprogramming/02_PureFunctions.scala) · Una funzione pura restituisce lo stesso risultato per gli stessi input e non produce effetti osservabili.
- [Referential Transparency](src/main/scala/learning/functionalprogramming/03_ReferentialTransparency.scala) · La trasparenza referenziale permette di sostituire un'espressione con il suo valore a parità di comportamento osservabile.
- [Side Effects](src/main/scala/learning/functionalprogramming/04_SideEffects.scala) · Un effetto collaterale cambia o osserva il mondo oltre al risultato dichiarato.
- [Function Composition](src/main/scala/learning/functionalprogramming/05_FunctionComposition.scala) · Comporre funzioni pure permette di combinare trasformazioni senza condividere stato.
- [Algebraic Data Types](src/main/scala/learning/functionalprogramming/06_AlgebraicDataTypes.scala) · Un tipo di dati algebrico combina alternative e componenti tipizzate.
- [Product Types](src/main/scala/learning/functionalprogramming/07_ProductTypes.scala) · Un tipo prodotto contiene simultaneamente tutte le componenti dichiarate.
- [Sum Types](src/main/scala/learning/functionalprogramming/08_SumTypes.scala) · Un tipo somma rappresenta una scelta fra alternative distinguibili.
- [Smart Constructors](src/main/scala/learning/functionalprogramming/09_SmartConstructors.scala) · Un costruttore validante espone solo valori che soddisfano un vincolo.
- [Modeling Domain Invariants](src/main/scala/learning/functionalprogramming/10_ModelingDomainInvariants.scala) · Un invariante di dominio è una condizione preservata dalla costruzione e dalle operazioni pubbliche.
- [Making Illegal States Unrepresentable](src/main/scala/learning/functionalprogramming/11_MakingIllegalStatesUnrepresentable.scala) · Un modello rende impossibili stati illegali eliminando le loro forme dal tipo.
- [Functor](src/main/scala/learning/functionalprogramming/12_Functor.scala) · Un Functor trasforma il contenuto di F mantenendone la struttura attraverso map.
- [Applicative](src/main/scala/learning/functionalprogramming/13_Applicative.scala) · Un Applicative permette di applicare funzioni contenute in un contesto a valori dello stesso contesto.
- [Monad](src/main/scala/learning/functionalprogramming/14_Monad.scala) · Una Monad permette di scegliere il passo successivo in base al valore già prodotto nel contesto.
- [Semigroup](src/main/scala/learning/functionalprogramming/15_Semigroup.scala) · Un semigruppo combina due elementi dello stesso tipo con un'operazione associativa.
- [Monoid](src/main/scala/learning/functionalprogramming/16_Monoid.scala) · Un monoide è un semigruppo con elemento neutro sinistro e destro.
- [Traverse](src/main/scala/learning/functionalprogramming/17_Traverse.scala) · traverse applica una funzione contestuale a ogni elemento e riporta il contesto all'esterno.
- [Sequence](src/main/scala/learning/functionalprogramming/18_Sequence.scala) · sequence raccoglie una struttura di valori contestuali in un contesto attorno alla struttura.

### metaprogramming

- [Inline](src/main/scala/learning/metaprogramming/01_Inline.scala) · Un metodo inline viene espanso dal compilatore nel punto di chiamata.
- [Inline Parameters](src/main/scala/learning/metaprogramming/02_InlineParameters.scala) · Un parametro inline consente la sostituzione dell'espressione dell'argomento nel codice espanso.
- [Inline Match](src/main/scala/learning/metaprogramming/03_InlineMatch.scala) · Un inline match deve essere risolto al momento dell'espansione.
- [Transparent Inline](src/main/scala/learning/metaprogramming/04_TransparentInline.scala) · Una definizione transparent inline può esporre il tipo preciso dell'espansione.
- [Compile Time Constants](src/main/scala/learning/metaprogramming/05_CompileTimeConstants.scala) · constValue ricava a compilazione il valore di un tipo costante.
- [Compile Time Errors](src/main/scala/learning/metaprogramming/06_CompileTimeErrors.scala) · compiletime.error segnala durante l'espansione un uso non ammesso.
- [Quotes](src/main/scala/learning/metaprogramming/07_Quotes.scala) · Una quote rappresenta codice tipizzato come valore della macro.
- [Splices](src/main/scala/learning/metaprogramming/08_Splices.scala) · Uno splice inserisce un frammento di codice tipizzato in una quote.
- [Basic Macros](src/main/scala/learning/metaprogramming/09_BasicMacros.scala) · Una macro esegue codice durante la compilazione per generare un'espressione tipizzata.
- [Mirror](src/main/scala/learning/metaprogramming/10_Mirror.scala) · Mirror espone al compilatore la struttura di tipi prodotto e somma.
- [Compile Time Type Class Derivation](src/main/scala/learning/metaprogramming/11_CompileTimeTypeClassDerivation.scala) · La derivazione può espandere un algoritmo statico sui tipi dei campi per costruire un'istanza.

### concurrency

- [Future](src/main/scala/learning/concurrency/01_Future.scala) · Future[A] rappresenta un risultato asincrono che può riuscire o fallire.
- [Promise](src/main/scala/learning/concurrency/02_Promise.scala) · Una Promise è il lato scrivibile associato a un Future.
- [Execution Context](src/main/scala/learning/concurrency/03_ExecutionContext.scala) · ExecutionContext esegue task e fornisce un canale per segnalare errori.
- [Future Composition](src/main/scala/learning/concurrency/04_FutureComposition.scala) · I combinatori di Future collegano risultati asincroni senza attesa esplicita del chiamante.
- [Future Error Handling](src/main/scala/learning/concurrency/05_FutureErrorHandling.scala) · Un Future fallito contiene un Throwable che può essere recuperato selettivamente.
- [Future With For Comprehensions](src/main/scala/learning/concurrency/06_FutureWithForComprehensions.scala) · Una comprehension coordina passi asincroni con dipendenze fra risultati.
- [Blocking Vs Non Blocking](src/main/scala/learning/concurrency/07_BlockingVsNonBlocking.scala) · Un'operazione bloccante trattiene il thread, mentre una continuazione può attendere senza occupare quel thread.
- [Asynchronous Computation](src/main/scala/learning/concurrency/08_AsynchronousComputation.scala) · Un calcolo asincrono consegna il risultato indipendentemente dal ritorno immediato del chiamante.
- [Race Conditions](src/main/scala/learning/concurrency/09_RaceConditions.scala) · Una race condition si manifesta quando l'esito dipende da un'interferenza temporale non controllata.
- [Thread Safety And Immutability](src/main/scala/learning/concurrency/10_ThreadSafetyAndImmutability.scala) · I valori immutabili possono essere letti senza coordinare modifiche interne.

### scalasyntax

- [Significant Indentation](src/main/scala/learning/scalasyntax/01_SignificantIndentation.scala) · L'indentazione significativa delimita alcuni blocchi Scala 3.
- [Optional Braces](src/main/scala/learning/scalasyntax/02_OptionalBraces.scala) · Scala 3 consente forme con e senza graffe per molti blocchi.
- [End Markers](src/main/scala/learning/scalasyntax/03_EndMarkers.scala) · Un end marker chiarisce dove termina una regione indentata.
- [Top Level Definitions](src/main/scala/learning/scalasyntax/04_TopLevelDefinitions.scala) · Scala permette def, val e tipi direttamente nel package.
- [Main Annotation](src/main/scala/learning/scalasyntax/05_MainAnnotation.scala) · @main genera un punto di ingresso JVM a partire da un metodo Scala.
- [Import Selectors](src/main/scala/learning/scalasyntax/06_ImportSelectors.scala) · I selettori importano, rinominano o escludono membri di un contenitore.
- [Import Renaming](src/main/scala/learning/scalasyntax/07_ImportRenaming.scala) · Un alias di import permette di usare un nome locale diverso da quello originale.
- [Wildcard Imports](src/main/scala/learning/scalasyntax/08_WildcardImports.scala) · L'import wildcard rende disponibili molti membri ordinari di uno scope.
- [Wildcard Types](src/main/scala/learning/scalasyntax/09_WildcardTypes.scala) · Un tipo wildcard accetta un argomento di tipo sconosciuto alla firma.
- [Vararg Splicing](src/main/scala/learning/scalasyntax/10_VarargSplicing.scala) · Lo splicing espande una sequenza nella posizione di un parametro ripetuto.
- [Universal Apply Syntax](src/main/scala/learning/scalasyntax/11_UniversalApplySyntax.scala) · La costruzione Scala 3 può omettere new in presenza della forma apply generata.
- [Named Type Arguments](src/main/scala/learning/scalasyntax/12_NamedTypeArguments.scala) · **avanzata** · Gli argomenti di tipo nominati associano un tipo concreto al nome di un parametro di metodo.
- [Operator Syntax](src/main/scala/learning/scalasyntax/13_OperatorSyntax.scala) · Gli operatori simbolici binari possono essere chiamate a metodi.
- [Right Associative Operators](src/main/scala/learning/scalasyntax/14_RightAssociativeOperators.scala) · **intermedia** · Un operatore infisso che termina con due punti associa a destra.
- [Symbolic Method Names](src/main/scala/learning/scalasyntax/15_SymbolicMethodNames.scala) · Un metodo Scala può avere un nome composto da simboli.
- [Annotations](src/main/scala/learning/scalasyntax/16_Annotations.scala) · Un'annotazione associa metadati o controlli a una definizione.
- [Package Declarations](src/main/scala/learning/scalasyntax/17_PackageDeclarations.scala) · La dichiarazione package colloca definizioni in uno spazio dei nomi.
