/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for ConcreteEdgesGraph.
 * 
 * This class runs the GraphInstanceTest tests against ConcreteEdgesGraph, as
 * well as tests for that particular implementation.
 * 
 * Tests against the Graph spec should be in GraphInstanceTest.
 */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {
    
    /*
     * Provide a ConcreteEdgesGraph for tests in GraphInstanceTest.
     */
    @Override public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }
    
    /*
     * Testing ConcreteEdgesGraph...
     */
    
    // Testing strategy for ConcreteEdgesGraph.toString()
    //   - graph with no vertices
    //   - graph with vertices and edges
    //   - ensure edges are represented using Edge.toString()
    
    @org.junit.Test
    public void testToStringContainsVerticesAndEdges() {
        ConcreteEdgesGraph g = new ConcreteEdgesGraph();
        g.add("A");
        g.add("B");
        g.set("A", "B", 5);
        String s = g.toString();
        assertTrue(s.contains("Vertices:"));
        assertTrue(s.contains("Edges:"));
        assertTrue(s.contains("A -> B (5)"));
    }
    
    /*
     * Testing Edge...
     */
    
    // Testing strategy for Edge
    //   - valid construction
    //   - invalid arguments (null endpoints, negative weight)
    
    @org.junit.Test
    public void testEdgeBasics() {
        Edge e = new Edge("X","Y",3);
        assertEquals("X", e.getSource());
        assertEquals("Y", e.getTarget());
        assertEquals(3, e.getWeight());
        assertEquals("X -> Y (3)", e.toString());
    }

    @org.junit.Test(expected=IllegalArgumentException.class)
    public void testEdgeNullSource() {
        new Edge(null, "Y", 1);
    }

    @org.junit.Test(expected=IllegalArgumentException.class)
    public void testEdgeNullTarget() {
        new Edge("X", null, 1);
    }

    @org.junit.Test(expected=IllegalArgumentException.class)
    public void testEdgeNegativeWeight() {
        new Edge("X", "Y", -1);
    }
    
}
