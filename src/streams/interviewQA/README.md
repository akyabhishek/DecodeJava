# Java Stream Interview Questions

The examples below use `numbers`, `employees` (a `List<Employee>`), and `transactions` as input lists. `Employee` has `name`, `department`, and integer `salary` fields. The shared employee model and sample data are in `streams/helpers`; runnable examples for questions 10 and 11 are in `streams/questions`.

The snippets omit imports; assume `java.util.*`, `java.util.stream.*`, and `streams.helpers.Employee` are imported.

```java
List<Integer> numbers = List.of(4, 1, 3, 2, 2, 5, 4);
```

## 1. Remove duplicates and sort in descending order

```java
List<Integer> result = numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .toList();
```

`distinct()` removes repeated values; `sorted(Comparator.reverseOrder())` sorts from highest to lowest.

## 2. Filter odd numbers and square them

```java
List<Integer> result = numbers.stream()
        .filter(number -> number % 2 != 0)
        .map(number -> number * number)
        .toList();
```

`filter()` keeps matching values and `map()` transforms each value.

## 3. Find the 2nd and 3rd elements

```java
List<Integer> result = numbers.stream()
        .skip(1)
        .limit(2)
        .toList();
```

This uses encounter order and counts from one. `skip(1)` skips the first item; `limit(2)` takes the next two.

## 4. Find the second-highest number in a list

```java
Optional<Integer> result = numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst();
```

`distinct()` makes this the second-highest *distinct* value. The `Optional` is empty if fewer than two distinct values exist.

## 5. Partition a list into even and odd numbers

```java
Map<Boolean, List<Integer>> result = numbers.stream()
        .collect(Collectors.partitioningBy(number -> number % 2 == 0));
```

The map uses `true` for even values and `false` for odd values.

## 6. Find the longest string in a list

```java
Optional<String> result = words.stream()
        // Equivalent lambda: .max(Comparator.comparingInt(word -> word.length()));
        .max(Comparator.comparingInt(String::length));
```

`max()` returns an `Optional` because the list may be empty.

## 7. Find the first employee with salary above a threshold

```java
Optional<Employee> result = employees.stream()
        .filter(employee -> employee.salary() > threshold)
        .findFirst();
```

`findFirst()` returns the first matching employee in the list's encounter order.

## 8. Find the top two highest-paid employees

```java
List<Employee> result = employees.stream()
        // Equivalent lambda: .sorted(Comparator.comparingInt(employee -> employee.salary()).reversed())
        .sorted(Comparator.comparingInt(Employee::salary).reversed())
        .limit(2)
        .toList();
```

## 9. Find the total salary by department

```java
Map<String, Integer> result = employees.stream()
        .collect(Collectors.groupingBy(
                // Equivalent lambda: employee -> employee.department()
                Employee::department,
                // Equivalent lambda: employee -> employee.salary()
                Collectors.summingInt(Employee::salary)));
```

`groupingBy()` creates a group per department, and `summingInt()` totals salaries in each group.

## 10. Count word/element frequency in a list

```java
Map<String, Long> result = words.stream()
        .collect(Collectors.groupingBy(word -> word, Collectors.counting()));
```

For a list of integers, use `Map<Integer, Long>` instead. `counting()` produces a `Long` count for each key.

## 11. Count employees in each department

```java
Map<String, Long> result = employees.stream()
        // Equivalent lambda: .collect(Collectors.groupingBy(employee -> employee.department(), Collectors.counting()));
        .collect(Collectors.groupingBy(Employee::department, Collectors.counting()));
```

## 12. Find total transaction amount per category

```java
record Transaction(String category, double amount) {}

Map<String, Double> result = transactions.stream()
        .collect(Collectors.groupingBy(
                // Equivalent lambda: transaction -> transaction.category()
                Transaction::category,
                // Equivalent lambda: transaction -> transaction.amount()
                Collectors.summingDouble(Transaction::amount)));
```

This assumes each transaction has `category()` and numeric `amount()` accessors. `summingDouble()` accumulates decimal amounts.

## 13. Find the average salary in each department

```java
Map<String, Double> result = employees.stream()
        .collect(Collectors.groupingBy(
                // Equivalent lambda: employee -> employee.department()
                Employee::department,
                // Equivalent lambda: employee -> employee.salary()
                Collectors.averagingInt(Employee::salary)));
```

## 14. Find the highest-paid employee in each department

```java
Map<String, Optional<Employee>> result = employees.stream()
        .collect(Collectors.groupingBy(
                // Equivalent lambda: employee -> employee.department()
                Employee::department,
                // Equivalent lambda: employee -> employee.salary()
                Collectors.maxBy(Comparator.comparingInt(Employee::salary))));
```

`maxBy()` returns an `Optional` for each department, which safely represents a group with no employees.

## 15. Convert employee names to a comma-separated string

```java
String result = employees.stream()
        // Equivalent lambda: employee -> employee.name()
        .map(Employee::name)
        .collect(Collectors.joining(", "));
```

`joining()` combines the mapped names and inserts the delimiter between them.

## 16. Find common elements between two lists

```java
Set<Integer> secondSet = new HashSet<>(secondList);
List<Integer> result = firstList.stream()
        // Equivalent lambda: number -> secondSet.contains(number)
        .filter(secondSet::contains)
        .distinct()
        .toList();
```

The set makes membership checks efficient; `distinct()` returns each common value once while keeping the first list's order.

## 17. Flatten a list of lists and remove duplicates

```java
List<Integer> result = nestedNumbers.stream()
        // Equivalent lambda: list -> list.stream()
        .flatMap(List::stream)
        .distinct()
        .toList();
```

`flatMap()` turns the nested lists into one stream before `distinct()` removes repeats.

## 18. Print employee names using parallel streams

```java
employees.parallelStream()
        .forEach(employee -> System.out.println(employee.name()));
```

`forEach()` may print names in any order. Parallel streams do not guarantee faster console output because printing is I/O-bound; use them only when the work benefits from parallelism.

## 19. Spot the bug in parallel stream list collection

```java
List<String> names = new ArrayList<>();
employees.parallelStream().forEach(employee -> names.add(employee.name())); // unsafe
```

Multiple threads mutate the same `ArrayList`, causing a data race. Use a stream collector, which safely combines partial results:

```java
List<String> names = employees.parallelStream()
        // Equivalent lambda: employee -> employee.name()
        .map(Employee::name)
        .toList();
```

## 20. Compute the total salary of all employees

```java
int totalSalary = employees.stream()
        // Equivalent lambda: employee -> employee.salary()
        .mapToInt(Employee::salary)
        .sum();
```

`mapToInt()` avoids boxing each salary, and `sum()` performs the reduction. A parallel stream is not automatically faster; for a small list, its coordination overhead can cost more than it saves.
