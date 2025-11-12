# Modern Java is pretty cool and I can prove it

![java_is_cool](./images/logo.png)

![gif](https://media4.giphy.com/media/v1.Y2lkPTc5MGI3NjExMGVwdnN0dHMyM3JxNnFlcXR4Y3B4cG83ZnNjZ216dHd6c3ExeTF4diZlcD12MV9pbnRlcm5hbF9naWZfYnlfaWQmY3Q9cw/xTiTnidexbhmYfw6uQ/giphy.gif)

For a long while, Java had this bad reputation of being a bloated, verbose and sometimes a little bit confusing for someone who is starting with the language, but these days
this couldn't be further from the truth.

Modern Java is actually leaner, faster, and far more elegant than most developers give it credit for.

More importantly, however, there are few other languages that offer as many job opportunities or as much long-term stability as Java.

So let's see some misconceptions and review what the modern Java ecosystem has to offer.

---

### The BIGGEST changes

***1 - Boilerplates***
- First is that in recent years Java managed to remove a lot of the boilerplate it was famous for. This is why Java code such as this one can be greatly improved thanks to some modern new features.

- The first code is that we used to code with a verbose structure

**The old way**
```java
public class Main {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<Car>();
        cars.add(new Car(1L, "ferrari"));
        cars.add(new Car(1L, "bmw"));
        cars.add(new Car(1L, "nissan"));

        for (Car car : cars) {
            System.out.println(car.model());
        }
    }
}

```

**The modern way**
- *Font: [JEP 512: Compact Source Files and Instance Main Methods](https://openjdk.org/jeps/512)*
```java
public class Main {
    void main() {
        var cars = List.of(
                new Car(1L, "ferrari"),
                new Car(1L, "bmw"),
                new Car(1L, "nissan"));

        cars.stream()
                .map(car -> "The car model is: " + car.model())
                .forEach(System.out::println);
    }
}
```

- The second code now use records, which are essentially immutable data classes with built-in constructors, accessors and special methods. They let us define plain data objects in a single line instead of a full-blown class with boilerplate.

```java
public record Car(Long id, String model) { }
```
- Another big improvement is Java type inference and the var keyword. As you might know, Java is famous for being a really strict strongly typed object oriented language, and for a long while, it was mocked for forcing you to declare the same type over and over again even when it was obvious.

- The first thing they did was to introduce the diamond operator to reduce redundant type declarations when creating generic objects then, in java10, type inference took that even further with the introduction of the `var` keyword. Of course, the compiler still enforces strict typing, but the resulting code is finally starting to look like a language in this century.

```java
var cars = List.of(...);
```

***2 - Concurrency and Asynchronous Programming***
- Another area where Java made massive progress is in how it handles concurrency and asynchronous programming. For years, working with threads in Java felt like operating heavy machinery.

- This all changes in recent versions thanks to [Project Loom](https://wiki.openjdk.org/display/loom/Main). In short this project completely rethinks how concurrency works in Java. Instead of forcing developers to juggle complext thread pools, futures, and reactive abstractions, Loom introduces virtual threads, which are lightweight and managed by the JVM instead of the operating system.

- Traditional threads in Java were expensive, with each one consuming megabytes of stack space and being limited by how many the OS could handle.
  Virtual threads, on the other hand, are cheap to create, cheap to park, and designed to scale effortlessly.

- This alone changes how you architect systems. You can write code that reads like it's blocking while performing like it's asynchronous.

- [Quarkus](https://quarkus.io/get-started/) is a framework that is already integrating with Loom to take advantege of this new model, allowing servers to handle tens or even hundreds of thousands of concurrent connections without any of the XML nightmare configuration Java was famous for.

**BEFORE LOOM:**
```java
// 
var executor = Executors.newFixedThreadPool(10);
for (int i = 0; i < 1000; i++) {
    executor.submit(() ->
        System.out.println("Catching Pokémon " + Thread.currentThread())
    );
}
executor.shutdown();
```
**AFTER LOOM**
```java
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    for (int i = 0; i < 1000; i++) {
        executor.submit(() ->
            System.out.println("Catching Pokémon " + Thread.currentThread())
        );
    }
}
```

***3 - Memory and Performance***
- Java handles memory management and overall performance. For years Java's garbage collector was treated as both its biggest strength and its biggest weakness. The old stereotype of Java being a slow language that eats RAM came from those early JVM days when the garbage collector had to basically stop time to clean up memory. However, this is no longer the case. Over the past decade, the JVM team completely re-engineered the garbage collector subsystem, introducing new collectors with a total philosophical shift.
  ![garbage](/images/garbage-collector.png)

- Memory efficiency also improved drastically. Features like compact object headers, escape analysis, and string deduplication have reduced memory overhead to the point where modern Java applications can run in containers with far smaller footprints than ever before.
  ![memory](/images/memory-efficiency.png)

- Spring was for a very long time the default choice for serious Java development. It powered everything from banking systems to enterprise-grade backends, but it also carried a lot of baggage. Everyone involved in any type of enterprise development probably still has nightmares about XML configurations, complex dependency management, or heavyweight startup times. But the good news is that there is a new wave of frameworks that completely rethink how Java applications are built.
  ![spring](/images/before-with-spring.png)

- These frameworks are designed for speed, simplicity, and developer experience, without sacrificing the robustness that made Java popular in the first place.

- [Quarkus](https://quarkus.io/get-started/) is at the forefront of this new generation. It is built with cloud-native environments in mind, and it trims down the traditional enterprise overhead and embraces modern JVM features like GraalVM and ahead-of-time compilation.
  ![quarkus](/images/quarkus-logo.png)

- [Graal VM](https://www.graalvm.org/latest/getting-started/) is a high-performance runtime developed by Oracle Labs that extends the traditional Java Virtual Machine into a universal virtual machine capable of running multiple languages efficiently. It's built on two main ideas.
    - 1º - We get a new `Just-In-Time` compiler, which replaces the old HotSpot JIT and generates faster, more optimized machine code. It uses aggressive profiling and speculative optimization to squeeze out extra performance from Java and other JVM languages.
    - 2º - It enables ahead-of-time compilation by its native image technology. So instead of distributing bytecode that runs on a JVM, you can compile your entire application into a single native binary. That binary start almost instantly, uses less memory, and doesn't require a separete JVM installation.
      ![graal](/images/graalvm-logo.png)

- One of the thins you'll notice is how familiar the code feels. Quarkus doesn't try to reinvent the language or force a new paradigm so you'll still write plain Java, with annotations and dependency injection. This is similar to Spring, but there is no reflection overhead or runtime magic. Everything is processed at compile time, making it both faster and more predictable.
- Once we define a basic endpoint, we can plug in an ORM and add a data layer to the mix
- Quarkus supports both Hibernate ORM and [Panache](https://pt.quarkus.io/guides/hibernate-orm-panache), which is Quarku's take on simplifying JPA.
- Note that entity class doesn't have a primary key field. That's because the base entity is already providing an autoincremented id, and also basic CRUD opertations.
- The repository is annotated with `@ApplicationScoped`, so it's managed by Quarkus dependency injection system, and automatically wired wherever you need it.

**Controller**
```java
@Path("/api/car")
public class CarController {

    @Inject
    private GetCarUseCase getCarUseCase;

    @GET
    public List<CarRest> getCar() {
        return getCarUseCase.execute().stream()
                .map(car -> new CarRest(car.id(), car.model()))
                .toList();
    }
}
```

**Service**
```java
@ApplicationScoped
public class GetCarUseCase {

    @Inject
    private CarRepository carRepository;

    public List<Car> execute() {
        try {
            return carRepository.list(Page.ofSize(10), Sort.empty())
                    .stream().map(carEntity -> new Car(carEntity.id, carEntity.getModel()))
                    .toList();
        
        } catch (Exception ex) {
            throw new RuntimeException("Fail to get a list of cars: " + ex.getMessage());
        }
    }
}
```

**Repository**
```java
@ApplicationScoped
public interface CarRepository extends PanacheEntityResource<CarEntity, Long> {}
```

**Entity**
```java
@Entity(name = "CAR")
public class CarEntity extends PanacheEntity {
    private String model;

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
```

- *[To execute the project follow the steps 1 and 3](https://quarkus.io/get-started/)*
- *[Github: AngeloZero: hello-world-quarkus](https://github.com/angelozero/hello-world-quarkus)*
- *[Youtube: Modern Java is pretty cool and you can't avoid it anymore... - By Awesome](https://www.youtube.com/watch?v=lvHR2Xc9LMU)*