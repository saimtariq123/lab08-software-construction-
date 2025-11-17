/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Collections;

/**
 * An implementation of Graph.
 * 
 * <p>PS2 instructions: you MUST use the provided rep.
 */
public class ConcreteVerticesGraph implements Graph<String> {
    
    private final List<Vertex> vertices = new ArrayList<>();
    
    // Abstraction function:
    //   AF(vertices) = a directed weighted graph where each Vertex in the
    //   list represents a vertex label and its map of targets represent the
    //   outgoing edges and weights.
    // Representation invariant:
    //   - vertices is non-null
    //   - no Vertex in vertices is null
    //   - no two Vertex objects have the same name
    // Safety from rep exposure:
    //   - methods return defensive copies (unmodifiable views) of collections
    //     and primitive/immutable values only
    
    public ConcreteVerticesGraph() {
        checkRep();
    }
    
    private void checkRep() {
        if (vertices == null) {
            throw new AssertionError("vertices null");
        }
        HashSet<String> names = new HashSet<>();
        for (Vertex v : vertices) {
            if (v == null) throw new AssertionError("null vertex");
            if (names.contains(v.getName())) throw new AssertionError("duplicate vertex");
            names.add(v.getName());
        }
    }
    
    @Override public boolean add(String vertex) {
        if (vertex == null) throw new IllegalArgumentException("vertex cannot be null");
        for (Vertex v : vertices) {
            if (v.getName().equals(vertex)) return false;
        }
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }
    
    @Override public int set(String source, String target, int weight) {
        if (source == null || target == null) throw new IllegalArgumentException("endpoints cannot be null");
        if (weight < 0) throw new IllegalArgumentException("weight cannot be negative");
        // ensure source and target vertices exist
        Vertex src = null;
        Vertex tgt = null;
        for (Vertex v : vertices) {
            if (v.getName().equals(source)) src = v;
            if (v.getName().equals(target)) tgt = v;
        }
        if (src == null) {
            src = new Vertex(source);
            vertices.add(src);
        }
        if (tgt == null) {
            tgt = new Vertex(target);
            vertices.add(tgt);
        }
        int prev = src.getTargetWeight(target);
        if (weight == 0) {
            src.removeTarget(target);
        } else {
            src.setTarget(target, weight);
        }
        checkRep();
        return prev;
    }
    
    @Override public boolean remove(String vertex) {
        if (vertex == null) throw new IllegalArgumentException("vertex cannot be null");
        Vertex toRemove = null;
        for (Vertex v : vertices) {
            if (v.getName().equals(vertex)) {
                toRemove = v;
                break;
            }
        }
        if (toRemove == null) return false;
        vertices.remove(toRemove);
        // remove incoming edges to this vertex
        for (Vertex v : vertices) {
            v.removeTarget(vertex);
        }
        checkRep();
        return true;
    }
    
    @Override public Set<String> vertices() {
        Set<String> names = new HashSet<>();
        for (Vertex v : vertices) names.add(v.getName());
        return Collections.unmodifiableSet(names);
    }
    
    @Override public Map<String, Integer> sources(String target) {
        if (target == null) throw new IllegalArgumentException("target cannot be null");
        Map<String,Integer> result = new HashMap<>();
        for (Vertex v : vertices) {
            int w = v.getTargetWeight(target);
            if (w != 0) result.put(v.getName(), w);
        }
        return Collections.unmodifiableMap(result);
    }
    
    @Override public Map<String, Integer> targets(String source) {
        if (source == null) throw new IllegalArgumentException("source cannot be null");
        for (Vertex v : vertices) {
            if (v.getName().equals(source)) {
                return Collections.unmodifiableMap(new HashMap<>(v.getTargets()));
            }
        }
        return Collections.unmodifiableMap(new HashMap<>());
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vertices: [");
        boolean first = true;
        for (Vertex v : vertices) {
            if (!first) sb.append(", ");
            sb.append(v.getName());
            first = false;
        }
        sb.append("]\nEdges:\n");
        for (Vertex v : vertices) {
            for (Map.Entry<String,Integer> e : v.getTargets().entrySet()) {
                sb.append("  ").append(v.getName()).append(" -> ").append(e.getKey())
                        .append(" (").append(e.getValue()).append(")\n");
            }
        }
        return sb.toString();
    }
    
}

/**
 * TODO specification
 * Mutable.
 * This class is internal to the rep of ConcreteVerticesGraph.
 * 
 * <p>PS2 instructions: the specification and implementation of this class is
 * up to you.
 */
class Vertex {
    
    private final String name;
    private final Map<String,Integer> targets = new HashMap<>();
    
    // Abstraction function:
    //   AF(name, targets) = vertex with label `name` and outgoing edges
    //   represented by targets map.
    // Representation invariant:
    //   - name is non-null
    // Safety from rep exposure:
    //   - defensive copies returned for maps; internal map is private
    
    public Vertex(String name) {
        if (name == null) throw new IllegalArgumentException("name cannot be null");
        this.name = name;
        checkRep();
    }
    
    private void checkRep() {
        if (name == null) throw new AssertionError("name null");
    }
    
    public String getName() { return name; }
    public Map<String,Integer> getTargets() { return new HashMap<>(targets); }
    public int getTargetWeight(String target) { return targets.getOrDefault(target, 0); }
    public void setTarget(String target, int weight) { targets.put(target, weight); }
    public void removeTarget(String target) { targets.remove(target); }
    
    @Override
    public String toString() {
        return "Vertex(" + name + ", targets=" + targets.toString() + ")";
    }
    
}
