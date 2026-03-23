This is a minimal example of broken bincompat between pureconfig `0.17.8` and `0.17.9`, to get the error run commands
below.

```bash
sbt publishLocal
sbt module2 / run
```

Runtime error:

```java
java.lang.NoClassDefFoundError: pureconfig/FactoryCompat$
        at problem.Bar$.<clinit>(Bar.scala:11)
        at problem.Main$.main(Main.scala:6)
        at problem.Main.main(Main.scala)
```