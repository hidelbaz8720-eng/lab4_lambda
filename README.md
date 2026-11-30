# TP 4 — Threads en Java
**Cours :** Java Avancée — Bases de Données, Réseau, Concurrence et Interfaces  
**Thème :** Threads, synchronisation et communication inter-thread

Ce dépôt regroupe les solutions, explications et commandes d'exécution des six exercices du TP4 sur les threads en Java.

---

## Objectifs du TP

- Comprendre la création et l'exécution des threads.
- Utiliser `Thread` et `Runnable`.
- Observer l'ordonnancement et l'entrelacement des threads.
- Protéger les données partagées avec `synchronized`.
- Utiliser `sleep()`, `join()`, `yield()`, `wait()`, `notify()` et `notifyAll()`.
- Modéliser des scénarios réalistes de concurrence.

---

## Exercice 1 — Introduction aux threads

### Objectifs
- Créer des threads en héritant de `Thread`.
- Nommer les threads.
- Utiliser `sleep()`, `yield()` et `join()`.
- Observer l'exécution concurrente.

### Concepts
- `start()` démarre un nouveau thread et provoque l'exécution de `run()`.
- `run()` contient les instructions exécutées par le thread.
- `Thread.sleep()` suspend temporairement le thread courant.
- `Thread.yield()` suggère à l'ordonnanceur de laisser la main à un autre thread.
- `join()` permet au thread courant d'attendre la fin d'un autre thread.

<img width="1920" height="1080" alt="ex1" src="https://github.com/user-attachments/assets/1455d14a-b63c-46c6-8f5f-fe40fd6b50dc" />


## Exercice 2 — Conversion de `Alphabet` en tâche `Runnable`

### Objectifs
- Implémenter `Runnable`.
- Séparer la tâche (`Runnable`) de son exécution (`Thread`).
- Lancer plusieurs tâches simultanément.

### Classes
- `Alphabet.java` : version séquentielle de l'affichage de l'alphabet.
- `AlphabetRunnable.java` : tâche affichant les lettres.
- `TestAlphabetRunnable.java` : lancement de deux tâches `AlphabetRunnable`.
- `TwoTask.java` : tâche affichant un message plusieurs fois.
- `TestTwoTask.java` : lancement de deux tâches `TwoTask`.

<img width="1920" height="1080" alt="ex2_1" src="https://github.com/user-attachments/assets/6a2f8d17-6c71-45ca-a4bb-5bd5131df9c1" />
<img width="1920" height="1080" alt="ex2_2" src="https://github.com/user-attachments/assets/15c534e7-0ea0-4c35-8f9e-25f21f33a61c" />

### À retenir
`Runnable` représente une tâche. Un objet `Thread` peut recevoir cette tâche via son constructeur. Cette approche permet de ne pas devoir hériter de `Thread` pour définir le travail.

---

## Exercice 3 — Accès concurrent à un compte bancaire

### Objectifs
- Comprendre les conditions de course (*race conditions*).
- Manipuler un objet partagé entre plusieurs threads.
- Utiliser `synchronized` pour protéger les opérations.

### Classes
- `Compte.java` : compte bancaire partagé et opérations sur le solde.
- `Operation.java` : threads qui effectuent des opérations sur le compte.

<img width="1920" height="1080" alt="ex3" src="https://github.com/user-attachments/assets/2f605970-2351-43e3-8e96-ea2cb5d58c30" />

### Concepts
- Une condition de course apparaît lorsque plusieurs threads accèdent simultanément à des données partagées et que le résultat dépend de l'ordre d'exécution.
- `synchronized` protège une méthode ou une section critique en utilisant un verrou.
- Synchroniser séparément deux méthodes ne rend pas nécessairement une suite de deux appels atomique. Si une opération composée doit être atomique, il faut synchroniser l'ensemble de cette opération.

---

## Exercice 4 — Communication inter-thread avec `wait()` et `notify()`

### Objectifs
- Faire attendre un thread lorsque la condition n'est pas satisfaite.
- Faire signaler un changement d'état par un autre thread.
- Comprendre le verrou du moniteur.

### Classes
- `Customer.java` : solde, retrait et dépôt.
- `Test.java` : lancement des threads de retrait et de dépôt.

<img width="1920" height="1080" alt="ex4" src="https://github.com/user-attachments/assets/1aa635f6-ee40-4cf8-96b3-aafae72a8c89" />

### Concepts
- `wait()` suspend le thread courant et libère le verrou du moniteur.
- `notify()` réveille un thread en attente sur le même moniteur.
- Le thread réveillé doit reprendre le verrou avant de continuer.
- Pour vérifier une condition d'attente, il est recommandé d'utiliser `while` plutôt que `if`.
- `notifyAll()` peut être préférable lorsque plusieurs threads attendent des conditions ou des ressources sur le même moniteur.

---

## Exercice 5 — Synchronisation : Gare, Train et Passagers

### Objectifs
- Modéliser une gare comme objet partagé.
- Faire attendre les passagers jusqu'à l'arrivée d'un train et la disponibilité de places.
- Limiter le nombre d'embarquement.
- Utiliser `synchronized`, `wait()` et `notifyAll()`.

### Classes
- `Gare.java` : état du train et places disponibles.
- `Passager.java` : tâche `Runnable` représentant un passager.
- `Train.java` : thread simulant l'arrivée et le départ du train.
- `TestGare.java` : scénario avec cinq passagers et un train de trois places.

<img width="1920" height="1080" alt="ex5" src="https://github.com/user-attachments/assets/dd4f0740-8a24-4686-a826-6151e4fbae60" />
`

### Scénario
1. Cinq passagers arrivent et attendent.
2. Le train arrive après trois secondes avec trois places.
3. Les passagers réveillés tentent d'embarquer.
4. Trois passagers au maximum embarquent.
5. Le train repart après deux secondes.

### Concepts
- `while (!trainPresent || capacite <= 0)` protège la condition d'embarquement.
- `wait()` suspend les passagers et libère le verrou de la gare.
- `notifyAll()` réveille les passagers en attente à l'arrivée du train.
- L'ordre d'embarquement n'est pas garanti.
- Les passagers qui n'ont pas embarqué peuvent rester en attente si aucun autre train n'arrive.

---

## Exercice 6 — Parking à capacité limitée

### Objectifs
- Modéliser une ressource limitée.
- Empêcher le dépassement de capacité.
- Faire attendre les voitures lorsque le parking est plein.
- Libérer une place et réveiller les threads en attente.

### Classes
- `CarPark.java` : parking partagé, capacité libre et méthodes `arrive()` / `depart()`.
- `Cars.java` : tâche `Runnable` représentant une voiture.

```
<img width="1920" height="1080" alt="ex6" src="https://github.com/user-attachments/assets/719fedf7-83b0-4934-ae9c-b03cb38cdd87" />

### Scénario
- Le parking possède quatre places libres au départ.
- Le programme crée jusqu'à 100 threads voiture.
- Une voiture attend lorsque `capacity == 0`.
- Lorsqu'une voiture entre, `capacity--`.
- Lorsqu'une voiture repart, `capacity++` puis `notifyAll()` réveille les voitures en attente.

### Concepts
- `capacity` représente le nombre de places libres.
- `while (capacity == 0)` permet de recontrôler la disponibilité après réveil.
- `wait()` libère le verrou pendant l'attente.
- `notifyAll()` réveille les voitures en attente.
- La synchronisation garantit que le nombre de places libres ne devient pas négatif dans ce scénario.

---

## Résumé des mécanismes

| Mécanisme | Rôle |
|---|---|
| `Thread` | Représente un thread d'exécution. |
| `Runnable` | Définit une tâche à exécuter. |
| `start()` | Démarre un thread. |
| `run()` | Contient la tâche du thread. |
| `sleep()` | Suspend temporairement le thread courant. |
| `yield()` | Suggestion de céder l'exécution à un autre thread. |
| `join()` | Attend la terminaison d'un thread. |
| `synchronized` | Protège l'accès concurrent au moniteur. |
| `wait()` | Suspend le thread et libère le verrou du moniteur. |
| `notify()` | Réveille un thread en attente sur le moniteur. |
| `notifyAll()` | Réveille tous les threads en attente sur le moniteur. |

---




## Conclusion

Ce TP permet de comprendre les bases de la programmation concurrente en Java : création de threads, exécution de tâches, accès concurrent à des ressources partagées, synchronisation et communication inter-thread. Les scénarios du compte bancaire, de la gare et du parking illustrent les problèmes et les solutions liés à la concurrence.

**Technologies :** Java · Threads · Runnable · Synchronisation · Moniteurs · `wait()` · `notify()` · `notifyAll()`
