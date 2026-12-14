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
the most similar and least similar pair of courses in the entire graph. We also added visualization 
options (more on that later), where you can see the entire graph (which is huge, so expect it to get laggy),
or you can choose one class and view it and its neighbors on the graph. 

# Data

We pulled this data from Hyperschedule (https://hyperschedule.io). fetch_data.py downloads the raw
data as a JSON file, and then convert_data.py turns that JSON file into a txt file with one section per line,
which is much easier for us to parse in Java code. For Spring 2027, there are 2,249 sections, which becomes
1,561 unique courses. Both the txt file and the JSON file are in the data folder, so you do not need to run 
our Python scripts yourself. 

# Running it

The easiest way to run our project is in VS Code. Open the root folder itself (CS62-Final-Project), not a folder above it. 
Then, open Main.java, and press run. VS Code locates the GraphStream files in the lib folder on its own.

If you would rather, you can run it from a terminal in the root folder of the repo with the following commands:

```
javac -cp "lib/*" *.java
java -cp ".:lib/*" Main
```

-cp tells Java where the GraphStream files are, which the visualizer part of our project needs. On windows, 
you need to use ".;lib/*" in the second command.

Once you see the terminal options, type the number of the option you want, and press enter. When prompted for a course,
type in the department, class number, and school. For example, CSCI 62 PO. Lowercase also works. 

Options 6 and 7 open a GraphStream window that draws the graph.

# Example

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

# Visualizer

The visualizer class has the purpose of displaying the graph of courses at the Claremont Colleges. 
There are two methods present with the class: visualize (shows the entire graph) and 
visualizeNeighbors (only shows the connections to a selected course). 

The visualize method is just a fun way of showing how many connections there are between all of 
the available courses. The produced graph is extremely intricate and messy, so it does not provide any
relevant information regarding a specific course.

On the other hand, the visualizeNeighbors method shows all of the connections that a single class has, making it 
is more informative. However, we still recommend that it is used as a supplement to the other queries as there is 
still a lot of information to process with the produced graph.

We implemented the visualization through the open source GraphStream library: https://graphstream-project.org/.


# Javadoc

WE NEED TO DO THIS!
Our Javadoc is in the docs folder: docs/index.html