# Math-Quiz-Application

This project is a console-based math quiz program that loads problems from a text file and quizzes the user one problem at a time. It demonstrates key object-oriented concepts like inheritance, aggregation, polymorphism, file I/O, and exception handling.

## Features
- Loads math problems (addition, subtraction, multiplication, division) from a text file  
- Uses a `Problem` superclass with subclasses for each operation  
- Stores all problems inside a `Quiz` object using aggregation  
- Uses polymorphism so each problem calls its own `getSolution()` and `toString()`  
- Validates input and handles errors (file not found, invalid operator, index out of bounds)  
- Tracks the user’s score and displays results at the end  

## Class Structure

### `Problem` (abstract)
- Fields: `leftOperand`, `rightOperand`  
- Abstract methods:  
  - `int getSolution()`  
  - `String toString()`  

### Subclasses
- `Addition`, `Subtraction`, `Multiplication`, `Division`  
- Each computes its own solution and prints its own formatted problem  
- Division uses integer division  

### `Quiz`
- Stores an array of `Problem` objects and a `count`  
- Methods include:  
  - `addProblem()` (throws `"Out of memory."` if full)  
  - `get()` (throws `"index out of bound."` if invalid)  
  - `createProblem()` factory method  
  - `loadQuiz()` to read problems from a file  

### `Main`
- Prompts user for a filename until valid  
- Loads the quiz  
- Shows each problem, checks user answers, and prints the final score  

## Quiz File Format
```
<number_of_problems>
<operator> <left> <right>
...
```

Example:
```
4
+ 5 3
- 4 2
* 4 2
/ 1 2
```

## Sample Output
```
Prob 1: 5 + 3 = 8
Correct!

Prob 2: 4 - 2 = 4
Incorrect. The correct answer was 2.

You got 3/4 correct.
```



