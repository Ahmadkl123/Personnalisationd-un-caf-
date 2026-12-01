# Coffee Decorator Example

A small Java example of the Decorator design pattern. A coffee is represented by
the `Boisson` interface, and decorators add ingredients and their prices:

- `Lait`: +2 DH
- `Chocolat`: +3 DH
- `Sucre`: +1 DH

## Run

From this directory, compile the Java files and run `Main`:

```powershell
javac *.java
java Main
```

The examples in `Main` show plain coffee and coffee with different combinations
of ingredients. The base coffee costs 10 DH.
