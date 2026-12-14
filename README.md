# Claremont Course Graph

CS62 final project by Lucas Arnaiz, Cyrus Hnasko, and Cole Parra.

We wanted to create an easier way to discover 5C classes that are related to each other.
So, we decided to make a graph out of every course offered at the 5Cs in Spring 2027.
Each course has a vertex in our graph, and two courses are adjacent if they have something
in common. 
We decided on four similarities for our graph: 
-If they fulfill the same Pomona requirement
-If they have the same professor
-If they are in the same department at the same school
-If they have overlapping times.

When you run our program, you get a menu in the terminal. Using that menu, you can see
which courses fulfill the most Pomona requirements, which courses are most similar to a 
given course, the shortest path between two courses in our graph, and you can also see
the most similar and least similar pair of courses in the entire graph. 

# Data

We pulled this data from Hyperschedule (https://hyperschedule.io). fetch_data.py downloads the raw
data as a JSON file, and then convert_data.py turns that JSON file into a txt file with one section per line,
which is much easier for us to parse in Java code. For Spring 2027, there are 2,249 sections, which becomes
1,561 unique courses. Both the txt file and the JSON file are in the data folder, so you do not need to run 
our Python scripts yourself. 

# Running it

From the main folder of the repo, run Main.java.

Then type the number of the option that you want in the terminal. When prompted for a course,
type the department, number, and school. For example: CSCI 62 PO. Lowercase works as well. 

## Example

```
Choice: 2
Course: csci 62 po
Most similar to CSCI 62 PO (3 connections):
  CSCI 126 PO: SAME_REQUIREMENT [1A5] SAME_DEPARTMENT [CSCI PO] SAME_TIME [T 13:15, R 13:15]

Choice: 3
First course: AFRI 191 AF
Second course: HMSC 191 SC
Distance from AFRI 191 AF to HMSC 191 SC: 4
  AFRI 191 AF -> AFRI 10B AF: SAME_DEPARTMENT [AFRI AF]
  AFRI 10B AF -> ANTH 107 PO: SAME_REQUIREMENT [1ADR]
  ANTH 107 PO -> HMSC 124 SC: SAME_TIME [M 11:00, W 11:00]
  HMSC 124 SC -> HMSC 191 SC: SAME_DEPARTMENT [HMSC SC]
```

**[Visualizer: add a couple of sentences here once it works.]**

## Javadoc

WE NEED TO DO THIS!
Our Javadoc is in the docs folder: docs/index.html