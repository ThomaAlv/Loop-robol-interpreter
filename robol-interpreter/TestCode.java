import java.util.List;
import java.util.ArrayList;

public class TestCode {

    // Create the AST based on testing code 1
    // This code is just to help you understand how to create an AST
    void runProgram1() throws IllegalStepOutOfBoundsException {
        //initialize position and grid
        Grid grid = new Grid(new Number(64), new Number(64));
        Position start = new Position(new Start(new Number(23), new Number(30)));

        //add statements-code
        List<Statement> statements = new ArrayList<Statement>();
        statements.add(new Turn(Orientation.CLOCKWISE));
        statements.add(new Turn(Orientation.CLOCKWISE));
        statements.add(new Step(new Number(15)));
        statements.add(new Turn(Orientation.COUNTERCLOCKWISE));
        statements.add(new Step(new Number(15)));
        statements.add(new Turn(Orientation.COUNTERCLOCKWISE));
        statements.add(new Step(new ArithmeticExpression(new BinaryOperator(Operator.PLUS), new Number(2), new Number(3))));
        statements.add(new Turn(Orientation.COUNTERCLOCKWISE));
        statements.add(new Step(new ArithmeticExpression(new BinaryOperator(Operator.PLUS), new Number(17), new Number(20))));
        statements.add(new Stop());

        Robot robot = new Robot(grid, start, statements, null, null);

        Program program = new Program(robot);

        // Run the interpreter
        program.interpret();
    }

    // same as runProgram1 but with the AST based on the other example programs
    void runProgram2() throws IllegalStepOutOfBoundsException {
        //handle grid and start-position
        Grid grid = new Grid(new Number(64),  new Number(64));
        Position start = new Position(new Start(new Number(23), new Number(6)));

        //handle variable bindings
        List<Binding> bindings = new ArrayList<>();
        bindings.add(new Binding(new Identifier("i"), new Number(5)));
        bindings.add(new Binding(new Identifier("j"), new Number(3)));

        //handle and add statements
        List<Statement> statements = new ArrayList<>();
        statements.add(new Turn(Orientation.COUNTERCLOCKWISE));
        statements.add(new Step(new ArithmeticExpression(new BinaryOperator(Operator.MULTIPLY), new Number(3), new Identifier("i"))));
        statements.add(new Turn(Orientation.CLOCKWISE));
        statements.add(new Step(new Number(15)));
        statements.add(new Turn(Orientation.CLOCKWISE));
        statements.add(new Step(
            new ArithmeticExpression(
                new BinaryOperator(Operator.MINUS),
                new ArithmeticExpression(new BinaryOperator(Operator.MINUS), new Number(12), new Identifier("i")),
                new Identifier("j")
            )
        ));
        statements.add(new Turn(Orientation.CLOCKWISE));
        statements.add(new Step(
            new ArithmeticExpression(
                new BinaryOperator(Operator.PLUS),
                new ArithmeticExpression(
                    new BinaryOperator(Operator.MULTIPLY),
                    new Number(2),
                    new Identifier("i")
                ),
                new ArithmeticExpression(
                    new BinaryOperator(Operator.PLUS),
                    new ArithmeticExpression(
                        new BinaryOperator(Operator.MULTIPLY), 
                        new Number(3), 
                        new Identifier("j")
                    ),
                    new Number(1)
                )
            )
        ));
        statements.add(new Stop());

        Robot robot = new Robot(grid, start, statements, bindings, null);
        Program program = new Program(robot);

        program.interpret();
    }

    void runProgram3() throws IllegalStepOutOfBoundsException {
        Grid grid = new Grid(new Number(64), new Number(64));
        Position start = new Position(new Start(new Number(23), new Number(6)));

        List<Binding> bindings = new ArrayList<>();
        bindings.add(new Binding(new Identifier("i"), new Number(5)));
        bindings.add(new Binding(new Identifier("j"), new Number(4)));

        List<Statement> statements = new ArrayList<>();
        statements.add(new Turn(Orientation.COUNTERCLOCKWISE));
        statements.add(new Step(
            new ArithmeticExpression(
                new BinaryOperator(Operator.MULTIPLY), 
                new Number(3), 
                new Identifier("i")
            )
        ));
        statements.add(new Turn(Orientation.COUNTERCLOCKWISE));
        statements.add(new Step(new Number(15)));
        statements.add(new Turn(Orientation.CLOCKWISE));
        statements.add(new Turn(Orientation.CLOCKWISE));
        statements.add(new Step(new Number(4)));
        statements.add(new Turn(Orientation.CLOCKWISE));

        List<Statement> loopStatements = new ArrayList<>();
        loopStatements.add(new Step(new Identifier("j")));
        loopStatements.add(new Assignment(new Identifier("j"), "--"));
        statements.add(new Loop(
            new ArithmeticExpression(
                new BinaryOperator(Operator.LARGER), new Identifier("j"), new Number(1)
            ),
            loopStatements
        ));
        statements.add(new Stop());

        Robot robot = new Robot(grid, start, statements, bindings, null);
        Program program = new Program(robot);

        program.interpret();
    }

    void runProgram4() throws IllegalStepOutOfBoundsException {
        Grid grid = new Grid(new Number(64), new Number(64));
        Position start = new Position(new Start(new Number(1), new Number(1)));

        List<Binding> bindings = new ArrayList<>();
        bindings.add(new Binding(new Identifier("i"), new Number(8)));

        List<Statement> statements = new ArrayList<>();
        List<Statement> loopStatement = new ArrayList<>();
        loopStatement.add(new Step(new Identifier("i")));
        statements.add(new Loop(
            new ArithmeticExpression(
                new BinaryOperator(Operator.SMALLER), new Identifier("i"), new Number(100)
            ), 
            loopStatement
        ));

        Robot robot = new Robot(grid, start, statements, bindings, null);
        Program program = new Program(robot);

        program.interpret();
    }

    void runProgram5() throws IllegalStepOutOfBoundsException {
        Grid grid = new Grid(new Number(64), new Number(64));
        Position start = new Position(new Start(new Number(23), new Number(30)));

        List<Binding> bindings = new ArrayList<>();
        bindings.add(new Binding(new Identifier("x"), new Number(1)));
        bindings.add(new Binding(new Identifier("y"), new Number(5)));

        List<ProcDeclaration> procs = new ArrayList<>();
        procs.add(
            new ProcDeclaration(
                new Identifier("p1"),
                new ProcParameter(
                    new ArrayList<Identifier>() {{
                        add(new Identifier("a"));
                        add(new Identifier("b"));
                    }}
                ),
                new ArrayList<Statement>() {{
                    add(new Step(new Identifier("a")));
                    add(new Turn(Orientation.CLOCKWISE));
                    add(new Step(new Identifier("b")));
                }}
            )    
        );

        List<Statement> statements = new ArrayList<>() {{
            add(new Call(
                new Identifier("p1"),
                new ActualParameter(
                    new ArrayList<Expression>() {{
                        add(new Identifier("x"));
                        add(new Identifier("y"));
                    }}
                )
            ));
            add(new Turn(Orientation.CLOCKWISE));
            add(new Call(
                new Identifier("p1"),
                new ActualParameter(
                    new ArrayList<Expression>() {{
                        add(new Identifier("y"));
                        add(new Identifier("x"));
                    }}
                )
            ));
            add(new Stop());
        }};

        Robot robot = new Robot(grid, start, statements, bindings, procs);
        Program program = new Program(robot);

        program.interpret();
    }

    void runProgram6() throws IllegalStepOutOfBoundsException {
        Grid grid = new Grid(new Number(64), new Number(64));
        Position start = new Position(new Start(new Number(23), new Number(30)));

        List<Binding> bindings = new ArrayList<>() {
            {
                add(new Binding(new Identifier("x"), new Number(3)));
                add(new Binding(new Identifier("y"), new Number(3)));
            }
        };

        List<ProcDeclaration> procs = new ArrayList<>() {
            {
                add(new ProcDeclaration(
                    new Identifier("p1"),
                    new ProcParameter(
                        new ArrayList<Identifier>() {
                            {
                                add(new Identifier("a"));
                                add(new Identifier("b"));
                            }
                        }
                    ), 
                    new ArrayList<Statement>() {
                        {
                            add(new Step(new Identifier("a")));
                            add(new Step(new Identifier("b")));
                            add(new Assignment(new Identifier("a"), "--"));
                        }
                    }
                ));
                add(new ProcDeclaration(
                    new Identifier("p2"),
                    new ProcParameter(
                        new ArrayList<Identifier>() {
                            {
                                add(new Identifier("a"));
                                add(new Identifier("b"));
                            }
                        }
                    ), 
                    new ArrayList<Statement>() {
                        {
                            add(new Step(new Identifier("a")));
                            add(new Step(new Identifier("b")));
                            add(new Assignment(new Identifier("b"), "--"));
                        }
                    }
                ));
            }
        };

        List<Statement> statements = new ArrayList<>() {
            {
                add(new Call(
                    new Identifier("p1"),
                    new ActualParameter(new ArrayList<Expression>() {
                        {
                            add(new Identifier("x"));
                            add(new Identifier("y"));
                        }
                    })
                ));
                add(new Call(
                    new Identifier("p2"),
                    new ActualParameter(new ArrayList<Expression>() {
                        {
                            add(new Identifier("x"));
                            add(new Identifier("y"));
                        }
                    })
                ));
                add(new Step(new Identifier("x")));
                add(new Step(new Identifier("y")));
                add(new Stop());
            }
        };

        Robot robot = new Robot(grid, start, statements, bindings, procs);
        Program program = new Program(robot);

        program.interpret();
    }

    void runProgram7() throws IllegalStepOutOfBoundsException {
        Grid grid = new Grid(new Number(64), new Number(64));
        Position start = new Position(new Start(new Number(23), new Number(30)));

        List<Binding> bindings = new ArrayList<>() {{
            add(new Binding(new Identifier("x"), new Number(3)));
            add(new Binding(new Identifier("y"), new Number(3)));
        }};

        List<ProcDeclaration> procs = new ArrayList<>() {{
            add(new ProcDeclaration(
                new Identifier("p1"), 
                new ProcParameter(new ArrayList<Identifier>() {{
                    add(new Identifier("a"));
                    add(new Identifier("b"));
                }}),  
                new ArrayList<Statement>() {{
                    add(new Loop(
                        new ArithmeticExpression(
                            new BinaryOperator(Operator.LARGER), 
                            new Identifier("a"), 
                            new Number(1)
                        ),
                        new ArrayList<Statement>() {{
                            add(new Step(new Identifier("a")));
                            add(new Turn(Orientation.CLOCKWISE));
                            add(new Step(new Identifier("b")));
                            add(new Assignment(new Identifier("a"), "--"));
                            add(new Assignment(new Identifier("b"), "--"));
                            add(new Call(
                                new Identifier("p1"), 
                                new ActualParameter(
                                    new ArrayList<Expression>() {{
                                        add(new Identifier("a"));
                                        add(new Identifier("b"));
                                    }}
                                )
                            ));
                            add(new Step(new Identifier("x")));
                        }}
                    ));
                }}
            ));
        }};

        List<Statement> statements = new ArrayList<>() {{
            add(new Call(
                new Identifier("p1"), 
                new ActualParameter(new ArrayList<>() {{
                    add(new Identifier("x"));
                    add(new Identifier("y"));
                }}
            )));
            add(new Stop());
        }};

        Robot robot = new Robot(grid, start, statements, bindings, procs);
        Program program = new Program(robot);

        program.interpret();
    }

    void runAll() throws IllegalStepOutOfBoundsException {
        System.out.println("\nProgram 1 -- RUNNING");
        runProgram1();
        System.out.println("\nProgram 2 -- RUNNING");
        runProgram2();
        System.out.println("\nProgram 3 -- RUNNING");
        runProgram3();
        System.out.println("\nProgram 4 -- RUNNING");
        //error handling as we expect an error here, but don't want the program to end
        try {
            runProgram4();
            System.out.println("Program did not crash when it should have! Your code has an error."); 
        } catch (Exception error) {
            System.out.println("Error caught as expected:");
            error.printStackTrace();
        }
        System.out.println("\nProgram 5 -- RUNNING");
        runProgram5();
        System.out.println("\nProgram 6 -- RUNNING");
        runProgram6();
        System.out.println("\nProgram 7 -- RUNNING");
        runProgram7();
    }
}