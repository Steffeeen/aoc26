# Advent of Code 2026

```sh
python3 generate_day.py 2                 # Scala
python3 generate_day.py 2 --lang kotlin   # Add Kotlin to the same day
python3 generate_day.py 3 --lang both     # Or scaffold both at once
python3 generate_day.py                   # Next day after the latest, in Scala
```

Edit `scala/src/main/scala/dayNN/DayNN.scala` or `kotlin/src/main/kotlin/dayNN/DayNN.kt`.
Both languages read `inputs/dayNN.txt` and `examples/dayNN.txt` through the Java code in `common`.
