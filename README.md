# Compiler for a Custom Programming Language

Compiler implementation for a custom programming language developed using **JFlex** and **Java CUP**.

The project covers the main stages involved in compiler construction, including lexical analysis, syntactic analysis, Abstract Syntax Tree (AST) construction, semantic analysis, type checking and error detection.

> Academic project — Degree in Computer Engineering, Universidad Complutense de Madrid.

## Features

### Data types

The language supports:

* `ENT` — integer values
* `REAL` — floating-point values
* `BOOL` — boolean values (`TRUE` / `FALSE`)

### Declarations and assignments

```text
ent x;
bool condition;
real value;

porfavor ent x = 5;
porfavor value = 3.14;
porfavor condition = TRUE;
```

Assignments and declarations with initialization require the `PORFAVOR` keyword according to the language specification.

### Control flow

The language supports:

* `IF ... ELSE`
* `WHILE`
* `FOR`
* `WHIF`

`WHIF` is a custom control structure combining a `WHILE` loop with an `IF`-style conditional:

```text
WHIF(condWhile; condIf)[
    instructions1
    >>
    instructions2
]
```

The first condition controls loop repetition, while the second condition determines which instruction block is executed.

### Operators

#### Arithmetic

```text
+
-
*
```

#### Comparison

```text
==
!=
<
<=
>
>=
```

#### Logical

```text
AND
OR
NOT
```

Expressions can be nested using parentheses.

## Compiler Architecture

The compiler is organized around the following processing stages:

```text
                    Source Code
                         │
                         ▼
                  ┌─────────────┐
                  │    JFlex    │
                  │    Lexer    │
                  └──────┬──────┘
                         │
                       Tokens
                         │
                         ▼
                  ┌─────────────┐
                  │  Java CUP   │
                  │    Parser   │
                  └──────┬──────┘
                         │
                         ▼
                  ┌─────────────┐
                  │     AST     │
                  └──────┬──────┘
                         │
                         ▼
              ┌─────────────────────┐
              │ Semantic Analysis   │
              │                     │
              │ - Binding           │
              │ - Type checking     │
              │ - Error detection   │
              └──────────┬──────────┘
                         │
                         ▼
                  Valid Program
```

## Technologies

* **Java**
* **JFlex** — lexical analysis
* **Java CUP** — parser generation
* **Shell scripting** — build and generation automation
* **Git / GitHub**

## Project Structure

```text
Compilador/
│
├── Proyecto_final_lppl/
│   │
│   ├── constructorAST/
│   │   ├── alex/
│   │   ├── ast/
│   │   ├── constructorast/
│   │   └── errors/
│   │
│   ├── Tiny.cup
│   ├── mini_lexico.l
│   │
│   ├── generate_all.sh
│   ├── generate_lexer.sh
│   ├── generate_parser.sh
│   │
│   ├── input.txt
│   ├── ejemplocarta1mal.txt
│   └── ejemplowhifmal.txt
│
└── README.md
```

## AST

The project defines AST nodes for instructions including:

* Assignment
* Declaration
* Declaration with assignment
* `WHILE`
* `FOR`
* `WHIF`
* Conditional statements

Expression nodes include:

* Binary expressions
* Unary expressions
* Integer values
* Real values
* Boolean values
* Identifiers

This structure separates parsing from the representation of the program and provides a basis for subsequent semantic analysis.

## Semantic Analysis

The compiler performs additional semantic processing including:

### Binding

Identifiers are associated with their corresponding declarations.

### Type checking

The compiler validates the compatibility of types across declarations, assignments and expressions.

### Favourite variables

The compiler can identify variables that receive a value exactly once and are not subsequently modified.

The compiler reports these variables using the `Favorita` mechanism implemented as part of the project specification.

## Error Examples

The repository contains example programs designed to demonstrate invalid programs and compiler error detection.

Examples include:

* `ejemplocarta1mal.txt`
* `ejemplowhifmal.txt`

A complete example combining the supported language features is provided in:

```text
input.txt
```

## Building the Project

The repository contains shell scripts that automate the generation of the lexer and parser.

The main script is:

```bash
./generate_all.sh
```

Individual generation steps can also be executed using:

```bash
./generate_lexer.sh
./generate_parser.sh
```

> The exact commands may depend on the Java, JFlex and Java CUP versions available in the environment.

## Language Extensions

Several features were added as extensions to the base language specification:

* `PORFAVOR` before assignments and initialized declarations.
* `REAL` and `BOOL` data types.
* `WHIF` custom control structure.
* `FOR` loops.
* Additional semantic analysis for favourite variables.
* Extended AST support for the new instructions and data types.

## What This Project Demonstrates

This project demonstrates practical knowledge of:

* Compiler construction
* Lexical analysis
* Parsing
* Context-free grammars
* AST design
* Semantic analysis
* Type systems
* Error handling
* Java
* JFlex
* Java CUP
* Shell scripting
* Software structure and modularity



