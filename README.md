# Game-Map-Pathfinding-System

The Game Map Pathfinding System is a Java-based algorithmic solution designed to identify the shortest path between designated starting and finishing points within obstacle-filled grid maps. The system implements the **A* search** algorithm, combining actual traversal costs with heuristic estimates to efficiently explore possible paths.

The project focuses on algorithm design, efficient data structures, heuristic-based search, and computational complexity analysis, exploring fundamental pathfinding techniques relevant to game development, intelligent navigation, robotics, and smart mobility systems.

## Key Features

- Implementation of the A* heuristic search algorithm.
- Automated shortest-path discovery within obstacle-filled grid maps.
- Dynamic loading of game maps from text files.
- Two-dimensional grid representation of the game environment.
- Priority queue-based node exploration.
- Obstacle-aware navigation and path generation.
- Sequential display of movement directions and coordinates.
- Performance evaluation through execution time measurement.
- Theoretical algorithmic complexity analysis using Big-O notation.

## System Workflow

The system begins by loading a game map from a text file and representing it as a two-dimensional grid. The starting point, finishing point, and obstacles are identified before initiating the pathfinding algorithm.

The A* algorithm evaluates possible movements based on actual traversal costs and estimated costs to the destination. A priority queue is used to prioritize promising nodes during exploration. Once the destination is reached, the resulting path is displayed as a sequence of movement instructions and coordinates.

## Algorithm and Data Structures

The system employs the A* search algorithm to guide the exploration process using the following evaluation function:

f(n) = g(n) + h(n)

- g(n): Actual traversal cost from the starting node to the current node.
- h(n): Estimated cost from the current node to the destination.
- f(n): Total estimated path cost.

The implementation utilizes two-dimensional arrays for grid representation, a PriorityQueue for cost-based node exploration, Node objects for storing positional and cost information, and a HashMap-based adjacency list for representing neighbouring vertices.

These data structures support efficient heuristic-guided exploration while considering movement constraints and obstacles within the game environment.


## Results and Performance

The implemented algorithm was evaluated using benchmark puzzle maps and maze-based test scenarios. The system successfully generated paths between designated starting and finishing points while navigating around obstacles.

One of the maze benchmark tests recorded an execution time of **6 milliseconds**, demonstrating efficient pathfinding for the tested map.

The theoretical time complexity was approximated as **O(E log N)**, where N represents the total number of cells in the grid and E represents the number of cells explored during the search process.

Actual computational performance depends on map complexity, heuristic effectiveness, obstacle distribution, and the positions of the starting and finishing points.

![System Workflow](output.png)

## Author

**Vikasitha Sathsara Dambure Liyanage**

BSc (Hons) Computer Science

University of Westminster
