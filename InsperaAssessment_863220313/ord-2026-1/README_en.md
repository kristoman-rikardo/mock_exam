# TDT4100 Java Exam v2026 - Exam 1

* The exam consists of 5 parts.
* Each part makes up *approximately* 20% of the total exam grade.
* Read this document, the README for each part, and the JavaDoc in the accompanying code CAREFULLY.

## Context

Mars is waiting. Up there. The plan is to get some people up there. And houses. Or modules, as the jargon goes. And this needs to be planned. So that's what you will be building today.

But wait - there's more. Mars is a *dangerous* place. **Crisis**! You can lose oxygen, which isn't great. You might also feel a bit... lonely. Both of these can affect the modules and the people in them. Well, the latter only affects the people.

One last thing... it would be a bummer if people and modules just took damage but nothing could repair things. So, repair mechanics are included as a bonus at the very end!

## Parts

The exam consists of five parts. Parts 2–5 are connected as one project. Each of these can be expected to correspond to **approximately** 20% of the full exam. We reserve the right to make minor adjustments here.

* [Part 1](src/main/java/com/marscolony/part1/README.md) (~20%) - Ten tasks that test various parts of the curriculum. Remember, think, read, main, test... solve.
* [Part 2](src/main/java/com/marscolony/part2/README.md) (~20%) - Colonist. Module. HabitatManager. Names that need no introduction. Get your getters ready!
* [Part 3](src/main/java/com/marscolony/part3/README.md) (~20%) - This is about the tough stuff - registering different types of crises that can occur.
* [Part 4](src/main/java/com/marscolony/part4/README.md) (~20%) - Ok - get ready to read in and create all these things from parts 2 and 3.
* [Part 5](src/main/java/com/marscolony/part5/README.md) (~20%) - Some people are good listeners, while others like to delegate. It's the same with the classes here.

## Important Notes

1. The code for all parts is located in [`src/main/java/com/marscolony/`](src/main/java/com/marscolony/).

2. DO NOT MODIFY THE CODE in [`src/main/java/no/ntnu/tdt4100/`](src/main/java/no/ntnu/tdt4100/). Here you will find classes and other goodies that can, or must, be used along the way.

3. Parts 2–5 have a Main.java class that demonstrates basic usage of that part's classes. Nothing is isolated here - all classes tested are yours. Working or not.

4. Remember that you have access to the [Javadoc documentation](https://eksamensvedlegg.it.ntnu.no/Felles/jdk-21.0.2_doc-all/api/index.html).

5. You will find several tests in [`/src/test/java/no/ntnu/tdt4100/marscolony/`](./src/test/java/no/ntnu/tdt4100/marscolony/).

## Tests

* The goal is that they work independently of unfinished classes elsewhere. These are unit tests that pretend the outside world exists.
* Parts 1, 2, and 3 have few tests, while parts 4 and 5 have many.
* Never assume tests cover all requirements. Javadoc covers the requirements.
* We have tried to make the tests cover all ways you can implement things, but we cannot guarantee that all tests manage to cover *every* possible implementation approach. This primarily applies to part 4. This is not a test-driven exam.

## Running the Tests

* You can open a test class and run the test with the green play button on the left side of the test. The arrow (or red symbol indicating the test 'fails') next to the class definition line runs *all* tests in the class. You can also run a specific test method by clicking on it.
* You can also add a 'breakpoint' in the test class or other classes being used, and debug the test. This allows you to step through the code. You select debug by right-clicking the symbol to the left of the method start line. Remember this can also be done in the `Main` class!
* All tests are red at the start of the exam.

## Your Task

* All classes should be filled in by defining class fields and completing the empty methods that exist in the skeleton.
* For tasks where exceptions should be thrown, you do not need to spend time specifying a message.
* If you do not manage to implement a method in one class, you can of course continue using it as if it worked. Note that the method should still compile; all methods compile using *dummy* return values, which are values of the correct type but not correct. Methods with errors will not be visible as usable methods in VS Code, and will therefore show a red line. This may result in some point deduction.
* Errors in your code, such as NullPointerException, are not compilation problems (but will of course not give full points). You should test your own code so you know it runs. Use the Main classes and tests, expand on them if you wish.
* If there are any differences in documentation, follow this priority:
  * Javadoc > README description > tests
