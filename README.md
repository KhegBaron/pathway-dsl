# Pathway DSL

## Overview
Pathway is a **domain-specific language (DSL)** for auditing and analyzing clinical recovery pathways.  
It allows users to define rules about the sequence and requirements of medical procedures, then automatically audit patient records stored in CSV format.

The system is built in **Java** using **ANTLR 4** for grammar parsing and provides:
- A custom grammar (`Pathway.g4`)
- ANTLR-generated parser/visitor classes
- Java utilities for loading and querying CSV data
- An **Evaluator** that executes DSL programs against real datasets
- A **web-based runner** (`WebMain.java`) for experimentation in a browser

## Motivation
Clinical recovery pathways (e.g., surgery → rehab → medication) must follow strict steps.  
This DSL makes it possible to:
- Encode pathway rules in a **simple script language**
- Check compliance automatically across many patients
- Highlight missing steps, incorrect orderings, or timing issues
- Provide reproducible, auditable reports for healthcare analytics

## Features
- **Load CSVs**: import patient and procedure data
- **Define rules**: required steps, order constraints, conditional warnings
- **Audit statements**: check pathways against rules
- **Custom visitors**: extend evaluation logic
- **Web interface**: run DSL programs via a lightweight server

## Example DSL Program
File: `input/input.dsl`

```dsl
load patient_recovery.csv;
load procedures.csv;

use rule RequiredStages;
use rule CheckOrder;

audit AuditBody;
```
What this does:

Loads patient data (patient_recovery.csv) and procedure definitions (procedures.csv)

Activates pathway rules (RequiredStages, CheckOrder)

Runs an audit (AuditBody) to verify patient pathways

## Project Structure
```
src/
├── Pathway.g4                  # ANTLR grammar
├── Pathway*.java               # Parser, Lexer, Listener, Visitor
├── Evaluator.java              # Core evaluator
├── CsvLoader.java, CsvTable.java
├── DateUtil.java               # Date parsing utils
├── WebMain.java                # Simple HTTP server runner
├── Main.java                   # CLI evaluator entry point
data/
├── patient_recovery.csv        # Synthetic patient recovery dataset
├── procedures.csv              # Synthetic procedures dataset
input/
├── input.dsl                   # Valid sample DSL program
└── invalid_input2              # Example invalid script
lib/
└── antlr-4.13.2-complete.jar   # ANTLR runtime
```
## Build Instructions
#### Requirements
Java 17+

ANTLR 4.13.2 (included in lib/)

## Compile Sources
````
javac -cp .:lib/antlr-4.13.2-complete.jar src/*.java
````

## Run Evaluator (CLI)
````
Run a DSL script (input/input.dsl) with:

java -cp .:lib/antlr-4.13.2-complete.jar src.Main input/input.dsl
````
### Example Output (Simplified)
````
Loading patient_recovery.csv...
Applying rules: RequiredStages, CheckOrder
Audit complete: 3 warnings, 12 patients checked
````

## Run Web Demo

The project also includes a lightweight web runner (WebMain.java) using Java’s built-in HTTP server.

Start the server
````
java -cp .:lib/antlr-4.13.2-complete.jar src.WebMain
````


By default, it starts at:

http://localhost:8080

Usage

Open your browser and go to http://localhost:8080

Upload a .dsl script and CSV files

Results will display as an audit report

## Example Scripts

````
1

Basic Audit
load patient_recovery.csv;
use rule CheckOrder;
audit AuditBody;
 
2
Required Stages + Conditional Warnings 
load patient_recovery.csv; 
use rule RequiredStages;
use rule ConditionalWarn;
audit AuditBody;
````

#### Invalid Input Example
````
lod patient_recovery.csv;   // typo: should be "load"
audit MissingRule;
````

This produces a parser error with a helpful message.

## Next Steps

>Add time-gap rules (e.g., 7 days max between procedures)

>Extend semantic checks (deferred procedures, skipped steps)

>Package as a Maven/Gradle project

>Build richer web UI with report downloads

Author

Khé-G Baron

Dartmouth College · Quantitative Social Science
