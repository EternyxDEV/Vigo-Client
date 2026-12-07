# Launcher Vigoria

Launcher Windows natif en C# / WinForms. Il mémorise le pseudo et la mémoire, récupère la dernière release GitHub, installe le client dans `%LOCALAPPDATA%\Vigoria\runtime`, puis démarre Minecraft 1.7.10 avec Java 8.

## Construire l’exécutable

Ouvrir `BuildLauncher.cmd`. Il génère `publish\VigoriaLauncher.exe` en un seul fichier autonome. Le launcher n’utilise pas PowerShell.

## Préparer l’archive du jeu

Depuis un poste de build qui contient les sorties compilées du client, `libs\libraries`, `libs\assets` et `1.7.10-natives`, lancer :

```cmd
python launcher\package_client.py
```

Le fichier `launcher\release\vigoria-client-win.zip` contient les classes compilées, les assets du client, les assets Minecraft requis, les bibliothèques et les DLL Windows. Le script ne copie aucun dossier `saves`, `skins`, `screenshots`, `crash-reports`, `options` ou `logs`.

## Publication pour les joueurs

Créer une release GitHub dans `EternyxDEV/Vigo-Client`, nommer son tag (par exemple `v1.0.0`) et joindre l’archive sous le nom exact `vigoria-client-win.zip`. Le dépôt doit être public pour que les joueurs puissent récupérer la release sans compte GitHub. Le launcher conserve ensuite les données personnelles du joueur dans son dossier de jeu local, séparé du paquet téléchargé.
