# Code analysis
## ExpositoTOp 
#### Branch main
#### Version 1.0-SNAPSHOT 

**By: Administrator**

*Date: 2025-10-30*

*Analyzed the: 2025-10-30*

## Introduction
This document contains results of the code analysis of ExpositoTOp



## Configuration

- Quality Profiles
    - Names: Sonar way [Java]; Sonar way [XML]; 
    - Files: e6e71237-9c9c-4fcb-a654-a31af97a0f17.json; ba0e6d20-c49e-47fe-98dc-57c67179f482.json; 


 - Quality Gate
    - Name: Sonar way
    - File: Sonar way.xml

## Synthesis

### Analysis Status

Reliability | Security | Security Review | Maintainability |
:---:|:---:|:---:|:---:
E | A | E | A |

### Quality gate status

| Quality Gate Status | ERROR |
|-|-|

Metric|Value
---|---
Coverage on New Code|ERROR (0.0% is less than 80%)
Duplicated Lines (%) on New Code|OK
Security Hotspots Reviewed on New Code|ERROR (0.0% is less than 100%)
New Issues|ERROR (112 is greater than 0)


### Metrics

Coverage | Duplications | Comment density | Median number of lines of code per file | Adherence to coding standard |
:---:|:---:|:---:|:---:|:---:
0.0 % | 0.0 % | 6.7 % | 140.0 | 98.7 %

### Tests

Total | Success Rate | Skipped | Errors | Failures |
:---:|:---:|:---:|:---:|:---:
0 | 0 % | 0 | 0 | 0

### Detailed technical debt

Reliability|Security|Maintainability|Total
---|---|---|---
0d 0h 45min|-|1d 5h 19min|1d 6h 4min


### Metrics Range

\ | Cyclomatic Complexity | Cognitive Complexity | Lines of code per file | Coverage | Comment density (%) | Duplication (%)
:---|:---:|:---:|:---:|:---:|:---:|:---:
Min | 1.0 | 0.0 | 6.0 | 0.0 | 0.0 | 0.0
Max | 257.0 | 293.0 | 1169.0 | 0.0 | 81.3 | 0.0

### Volume

Language|Number
---|---
Java|1169
XML|140
Total|1309


## Issues

### Issues count by severity and types

Type / Severity|INFO|MINOR|MAJOR|CRITICAL|BLOCKER
---|---|---|---|---|---
BUG|0|1|3|1|1
VULNERABILITY|0|0|0|0|0
CODE_SMELL|1|61|38|7|0


### Issues List

Name|Description|Type|Severity|Number
---|---|---|---|---
Resources should be closed||BUG|BLOCKER|1
"Random" objects should be reused||BUG|CRITICAL|1
"equals" method overrides should accept "Object" parameters||BUG|MAJOR|1
Null pointers should not be dereferenced||BUG|MAJOR|1
"iterator" should not return "this"||BUG|MAJOR|1
"Iterator.next()" methods should throw "NoSuchElementException"||BUG|MINOR|1
Try-with-resources should be used||CODE_SMELL|CRITICAL|2
Cognitive Complexity of methods should not be too high||CODE_SMELL|CRITICAL|3
"String#replace" should be preferred to "String#replaceAll"||CODE_SMELL|CRITICAL|2
Methods should not perform too many tasks (aka Brain method)||CODE_SMELL|INFO|1
Standard outputs should not be used directly to log anything||CODE_SMELL|MAJOR|11
Mergeable "if" statements should be combined||CODE_SMELL|MAJOR|2
Nested blocks of code should not be left empty||CODE_SMELL|MAJOR|2
Utility classes should not have public constructors||CODE_SMELL|MAJOR|2
Unused "private" methods should be removed||CODE_SMELL|MAJOR|1
Empty arrays and collections should be returned instead of null||CODE_SMELL|MAJOR|1
Sections of code should not be commented out||CODE_SMELL|MAJOR|6
Anonymous inner classes containing only one method should become lambdas||CODE_SMELL|MAJOR|2
Unused assignments should be removed||CODE_SMELL|MAJOR|7
Boolean expressions should not be gratuitous||CODE_SMELL|MAJOR|1
Methods should not have identical implementations||CODE_SMELL|MAJOR|1
Regular expressions should not contain multiple spaces||CODE_SMELL|MAJOR|1
Track uses of "FIXME" tags||CODE_SMELL|MAJOR|1
Method names should comply with a naming convention||CODE_SMELL|MINOR|1
Class names should comply with a naming convention||CODE_SMELL|MINOR|1
Class variable fields should not have public accessibility||CODE_SMELL|MINOR|2
Boolean literals should not be redundant||CODE_SMELL|MINOR|1
Return of boolean expressions should not be wrapped into an "if-then-else" statement||CODE_SMELL|MINOR|1
"Collection.isEmpty()" should be used to test for emptiness||CODE_SMELL|MINOR|1
Local variable and method parameter names should comply with a naming convention||CODE_SMELL|MINOR|1
Array designators "[]" should be on the type, not the variable||CODE_SMELL|MINOR|3
Declarations should use Java collection interfaces such as "List" rather than specific implementation classes such as "LinkedList"||CODE_SMELL|MINOR|10
"public static" fields should be constant||CODE_SMELL|MINOR|2
Unused local variables should be removed||CODE_SMELL|MINOR|1
Local variables should not be declared and then immediately returned or thrown||CODE_SMELL|MINOR|1
Strings should not be concatenated using '+' in a loop||CODE_SMELL|MINOR|17
Multiple variables should not be declared on the same line||CODE_SMELL|MINOR|8
The diamond operator ("<>") should be used||CODE_SMELL|MINOR|9
Static non-final field names should comply with a naming convention||CODE_SMELL|MINOR|2


## Security Hotspots

### Security hotspots count by category and priority

Category / Priority|LOW|MEDIUM|HIGH
---|---|---|---
LDAP Injection|0|0|0
Object Injection|0|0|0
Server-Side Request Forgery (SSRF)|0|0|0
XML External Entity (XXE)|0|0|0
Insecure Configuration|0|0|0
XPath Injection|0|0|0
Authentication|0|0|0
Weak Cryptography|0|1|0
Denial of Service (DoS)|0|0|0
Log Injection|0|0|0
Cross-Site Request Forgery (CSRF)|0|0|0
Open Redirect|0|0|0
Permission|0|0|0
SQL Injection|0|0|0
Encryption of Sensitive Data|0|0|0
Traceability|0|0|0
Buffer Overflow|0|0|0
File Manipulation|0|0|0
Code Injection (RCE)|0|0|0
Cross-Site Scripting (XSS)|0|0|0
Command Injection|0|0|0
Path Traversal Injection|0|0|0
HTTP Response Splitting|0|0|0
Others|0|0|0


### Security hotspots

Category|Name|Priority|Severity|Count
---|---|---|---|---
Weak Cryptography|Using pseudorandom number generators (PRNGs) is security-sensitive|MEDIUM|CRITICAL|1

