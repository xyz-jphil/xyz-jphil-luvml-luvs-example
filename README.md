# examples

**Small runnable programs that use [luvml](https://github.com/luvml/luvml) and [luvs](https://github.com/luvml/luvs) together: each builds a stylesheet and a page in Java and prints the HTML.**

```java
var document = html(
    head(
        title("LuvS CSS DSL Demo"),
        style(myStyles)),
    body(
        div(
            class_(container),
            h1("Welcome to the LuvS CSS DSL!"),
            p("This is a link: ", a(href("#"), "Hover or focus me!")))));
```

| Program | Shows |
|---|---|
| [`SampleCssUsage`](src/test/java/luvs/SampleCssUsage.java) | Start here: a page and its styles in one file, tag and class selectors, inline style |
| [`SampleCssRules`](src/test/java/luvs/SampleCssRules.java) | Class names as an enum, with their rules beside them |
| [`SampleCssRulesAdvanced`](src/test/java/luvs/SampleCssRulesAdvanced.java) | CSS variables, `calc` and `clamp`, chained selectors, transforms, filters, gradients, colour functions |

## Run one

```bash
git clone https://github.com/luvml/examples.git
cd examples
mvn test-compile exec:java -Dexec.mainClass=luvs.SampleCssUsage -Dexec.classpathScope=test
```

**Requires:** JDK 21+. The programs are built with luvml 2.5 and luvs 2.5, and compile unchanged with luvml 2.7 and luvs 2.6, the current releases. This repository is source to read; it is not published to Maven Central.

## More to read

- The [luvml tutorial](https://github.com/luvml/luvml/blob/main/luvml_tutorial.md) and the [luvs tutorial](https://github.com/luvml/luvs/blob/main/luvs_tutorial.md), with a sample for every feature
- [A complete page](https://github.com/luvml/luvs/blob/main/luvs_example.md) written the way the current tutorials recommend
- [luvx-examples](https://github.com/luvml/luvx-examples), one level below: the fragment types luvml is built on

## License

Apache License 2.0 — see [LICENSE](LICENSE).
