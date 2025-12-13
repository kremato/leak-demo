# LeakDemo

Small Java example program that intentionally simulates a memory leak by continuously allocating 1 MB byte arrays and storing them in a list.  
It’s useful for experimenting with `OutOfMemoryError` and generating heap dumps for analysis in tools like Eclipse Jifa.

## How it works

- `LeakDemo` starts a single thread named `LeakyThread-<company>`.
- `LeakTask` keeps allocating `byte[1 MB]` blocks and stores them in a `List<byte[]>`.
- The list grows indefinitely until the JVM heap is exhausted.
- On `OutOfMemoryError`, the JVM writes a heap dump to `./leaky.hprof` (because of the JVM options used below).

Console output shows the thread name, company name, and the current leak size in megabytes.

## Compile and Run

```bash
# Compile
javac -d . LeakDemo.java

# Run with restricted heap and heap dump generation on HeapDumpOnOutOfMemoryError
java -Xms32m -Xmx32m -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=./leaky.hprof thesis.memoryleak.LeakDemo
```

