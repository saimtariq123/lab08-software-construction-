/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collections;
import java.util.HashMap;

/**
 * An implementation of Graph.
 * 
 * <p>PS2 instructions: you MUST use the provided rep.
 */
public class ConcreteEdgesGraph implements Graph<String> {
    
    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();
    
    // Abstraction function:
    //   AF(vertices, edges) = a directed weighted graph where each element of
    //   `vertices` is a vertex label and each Edge in `edges` represents a
    //   directed edge from Edge.getSource() to Edge.getTarget() with weight
    //   Edge.getWeight().
    // Representation invariant:
    //   - vertices and edges are non-null
    //   - no edge is null
    //   - each edge's source and target are non-null and belong to vertices
    //   - each edge has positive weight
    // Safety from rep exposure:
    //   - methods return defensive copies (unmodifiable views) of internal
    //     collections so callers cannot modify the rep.
    
    // TODO constructor
    public ConcreteEdgesGraph() {
        checkRep();
    }
    
    // checkRep verifies the representation invariant
    private void checkRep() {
        if (vertices == null || edges == null) {
            throw new AssertionError("rep invariant violated: null collection");
        }
        for (Edge e : edges) {
            if (e == null) {
                throw new AssertionError("rep invariant violated: null edge");
            }
            if (e.getSource() == null || e.getTarget() == null) {
                throw new AssertionError("rep invariant violated: null endpoint");
            }
            if (!vertices.contains(e.getSource()) || !vertices.contains(e.getTarget())) {
                throw new AssertionError("rep invariant violated: edge endpoints must be vertices");
            }
            if (e.getWeight() <= 0) {
                throw new AssertionError("rep invariant violated: nonpositive weight");
            }
        }
    }
    
    @Override public boolean add(String vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("vertex cannot be null");
        }
        boolean changed = vertices.add(vertex);
        checkRep();
        return changed;
    }
    
    @Override public int set(String source, String target, int weight) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("source and target cannot be null");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("weight cannot be negative");
        }
        // add vertices if needed
        vertices.add(source);
        vertices.add(target);

        // find existing edge
        for (int i = 0; i < edges.size(); i++) {
            Edge e = edges.get(i);
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                int prev = e.getWeight();
                if (weight == 0) {
                    edges.remove(i);
                } else {
                    edges.set(i, new Edge(source, target, weight));
                }
                checkRep();
                return prev;
            }
        }
        if (weight == 0) {
            checkRep();
            return 0;
        }
        edges.add(new Edge(source, target, weight));
        checkRep();
        return 0;
    }
    
    @Override public boolean remove(String vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("vertex cannot be null");
        }
        boolean removed = vertices.remove(vertex);
        if (!removed) {
            return false;
        }
        // remove edges incident to vertex
        edges.removeIf(e -> e.getSource().equals(vertex) || e.getTarget().equals(vertex));
        checkRep();
        return true;
    }
    
    @Override public Set<String> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }
    
    @Override public Map<String, Integer> sources(String target) {
        if (target == null) {
            throw new IllegalArgumentException("target cannot be null");
        }
        Map<String,Integer> result = new HashMap<>();
        for (Edge e : edges) {
            if (e.getTarget().equals(target)) {
                result.put(e.getSource(), e.getWeight());
            }
        }
        return Collections.unmodifiableMap(result);
    }
    
    @Override public Map<String, Integer> targets(String source) {
        if (source == null) {
            throw new IllegalArgumentException("source cannot be null");
        }
        Map<String,Integer> result = new HashMap<>();
        for (Edge e : edges) {
            if (e.getSource().equals(source)) {
                result.put(e.getTarget(), e.getWeight());
            }
        }
        return Collections.unmodifiableMap(result);
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vertices: ").append(vertices.toString()).append('\n');
        sb.append("Edges:\n");
        for (Edge e : edges) {
            sb.append("  ").append(e.toString()).append('\n');
        }
        return sb.toString();
    }
    
}

/**
 * TODO specification
 * Immutable.
 * This class is internal to the rep of ConcreteEdgesGraph.
 * 
 * <p>PS2 instructions: the specification and implementation of this class is
 * up to you.
 */
class Edge {
    
    private final String source;
    private final String target;
    private final int weight;
    
    // Abstraction function:
    //   AF(source,target,weight) = edge from source to target with weight
    // Representation invariant:
    //   - source and target are non-null
    //   - weight is positive
    // Safety from rep exposure:
    //   - immutable fields, no mutators, so no rep exposure
    
    public Edge(String source, String target, int weight) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("source and target must be non-null");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("weight must be non-negative");
        }
        this.source = source;
        this.target = target;
        this.weight = weight;
        checkRep();
    }
    
    private void checkRep() {
        if (source == null || target == null) {
            throw new AssertionError("null endpoint");
        }
        if (weight < 0) {
            throw new AssertionError("negative weight");
        }
    }
    
    public String getSource() {
        return source;
    }
    public String getTarget() {
        return target;
    }
    public int getWeight() {
        return weight;
    }
    
    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
    
}
