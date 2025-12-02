# Loop-robol-interpreter
The ROBOL interpreter project was a mandatory exercise at UiO for the subject IN3040 - Programming languages. The goal of this mandatory exercise is to deepen my knowledge of programming language environments, how these environments are made and maintained throughout a program's lifetime and lastly; make a personal model of the ROBOL programming language as defined in the exercise.

## Robol Interpreter
The ROBOL language consists of instructions given to a robot to make it move in a two-dimensional grid-esque world. These instructions span from simple steps of a fixed length to looping steps of variable length or mathematical expressions. The full abstract syntax tree can be seen under the ROBOL Grammar-section. The robot can only move the direction it is looking, and its orientation is strictly tied to the four cardinal directions. 

![Example illustration of a typical ROBOL state](./robol-interpreter/images/grid.png)  
Here is an example of a ROBOL state, where the world is a 7x8 grid system and the ROBOL robot is located at square (3, 3).

## ROBOL Grammar
Below is the full AST (abstract syntax tree) for the ROBOL language. This syntax tree is to be represented and implemented in the programming language of choice.

Words in angle brackets (e.g. `<expression>`) denote non-terminals, while symbols in quotes (e.g. `"+"`) denote terminals in the grammar.

```ebnf
(* a program consists of a robot, and a grid on which it can move around *)
<program> ::= <grid> <robot> ;

(* size of the grid given as a bound for the x axis and the y axis.
   both axes start at 0, <number> is a positive integer. *)
<grid> ::= "size" "(" <number> "*" <number> ")" ;

(* the robot has a list of variable bindings, a list of procedures,
   a starting point and a list of statements that control its movement *)
<robot> ::= <binding>* <proc_decl>* <start> <stmt>* ; 

(* a variable binding consists of a name and an initial value *)
<binding> ::= "let" <identifier> = <number> ;

(* a procedure can have formal parameters parameters, but does not 
   return values; the parameters are not explicitly typed,
   but procedures (and the whole program) are assumed to be type 
   correct; procedure do not have variable bindings, but can use
   variables from the global scope as well as the parameters *)
<proc_decl> :: = "proc" <identifier> "(" <proc_params>? ")" <proc_body> ;
<proc_params> ::=  <identifier> ("," <identifier>)* ;
<proc_body> :: = "{" <stmt>* "}" ;

(* statements control the robot's movement *)
<stmt> ::= <stop> 
         | "turn" <direction> 
         | "step" <exp>
         | <assignment> 
         | <loop> 
         | <call> ;

(* start gives the initial position for the robot *)
<start> ::= "start" "(" <exp> "," <exp> ")" ;
<stop>  ::= "stop" ;

(* change of direction happens in 90 degree increments. 
After turning the robot is facing either north, east, south or west *)
<direction> ::= "clockwise" | "counterclockwise" ;

(* increment or decrement a variable in steps of 1 *)
<assignment> ::= <identifier> "++" | <identifier> "--" ;

(* a loop will keep executing statements as long as a condition is met *)
<loop>  ::= "while" <boolean_exp> "{" <stmt>* "}" ;

(* a procedure call names the procedure to be called, and supplies
   the right number of parameters in the form of 0 to many expressions;
   ROBOL does not support procedure overloads  *)
<call>  ::= "call" <identifier> "(" <actual-params>? ")" ;
<actual-params> ::= <exp> ( "," <exp> )* ;

(* expressions; number is an integer, identifier is a string of
   letters and numbers, starting with a letter *)
<exp> ::= <identifier> 
        | <number> 
        | "(" <exp> ")"
        | <arithmetic_exp> 
        | <boolean_exp> ;

(* boolean expressions should be calculated as integer values. 0 should be 
   interpreted as false, anything else as true *)
<boolean_exp>    ::= <arithmetic_exp> ;
<arithmetic_exp> ::= <binary_op> <exp> <exp> ;
<binary_op>  ::= "+" | "-" | "*" | "<" | ">" | "=" ;

<stmt> ::= ... | "reportSteps" ;

<stmt> ::= ... | "log" <message>
<message> ::= """ [a-zA-Z0-9\s]+ """
```

## Example ROBOL programs:

#### Testing Code 1: Simple Example

```c
size(64*64)
start(23,30)
turn clockwise
turn clockwise
step 15
turn counterclockwise
step 15
turn counterclockwise
step + 2 3
turn counterclockwise
step + 17 20
stop
```

The result is (13,52)

#### Testing Code 2: Example with variables

```c
size(64*64)
let i = 5
let j = 3
start(23,6)
turn counterclockwise
step * 3 i
turn clockwise
step 15       
turn clockwise
step - - 12 i j      
turn clockwise
step + (* 2 i) + (* 3 j) 1
stop
```
The result is (18,17)

#### Testing Code 3: Example with loop and assignment
```c
size(64*64)
let i = 5
let j = 4
start(23,6)
turn counterclockwise
step * 3 i
turn counterclockwise
step 15
turn clockwise
turn clockwise
step 4
turn clockwise
do while > j 1 {
    step j
    j--
} 
stop
```

The result is (12, 12)

#### Testing Code 4: Example with movement over the edge

```c
size(64*64)
let i = 8
start(1,1)
while < i 100 {
    step i
} 
stop
```

The program should stop with an exception saying that the robot fell off the world

#### Testing Code 5: Example with simple procedure call
```c
size(64*64)
let x = 1
let y = 5
proc p1 ( a, b) 
{
    step a
    turn clockwise
    step b
}
start(23,30)
call p1 (x, y)
turn clockwise
call p1 (y, x)
stop
```

The result is (19, 26)

#### Testing Code 6: Example with two procedures
```c
size(64*64)
let x = 3
let y = 3
proc p1 ( a, b) 
{
    step a
    step b
    a--
}
proc p2 ( a, b) 
{
    step a
    step b
    b--
}
start(23,30)
call p1 (x, y)
call p2 (x,y)
step x
step y
stop
```
The result is (41,30)


#### Testing Code 7: Example with recursive procedure call
```c
size(64*64)
let x = 3
let y = 3
proc p1 (a, b) 
{
    while > a 1 {
        step a
        turn clockwise
        step b  
        a --
        b --
        call p1 (a, b)
        step x
    } 
}
start(23,30)
call p1 (x, y)
stop
```
The result is (16,30)
