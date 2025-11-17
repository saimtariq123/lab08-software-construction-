/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for ConcreteVerticesGraph.
 * 
 * This class runs the GraphInstanceTest tests against ConcreteVerticesGraph, as
 * well as tests for that particular implementation.
 * 
 * Tests against the Graph spec should be in GraphInstanceTest.
 */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {
    
    /*
     * Provide a ConcreteVerticesGraph for tests in GraphInstanceTest.
     */
    @Override public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
    }
    
    /*
     * Testing ConcreteVerticesGraph...
     */
    
    // Testing strategy for ConcreteVerticesGraph.toString()
    //   - graph with no vertices
    //   - graph with vertices and edges
    //   - ensure edges are represented in text output
    
    @org.junit.Test
    public void testToStringShowsVerticesAndEdges() {
        ConcreteVerticesGraph g = new ConcreteVerticesGraph();
        g.add("p");
        g.add("q");
        g.set("p","q",2);
        String s = g.toString();
        assertTrue(s.contains("Vertices:" ) || s.contains("Vertices"));
        assertTrue(s.contains("p -> q (2)") || s.contains("p -> q (2)"));
    }
    
    /*
     * Testing Vertex...
     */
    
    // Testing strategy for Vertex
    //   - valid construction
    //   - set/get/remove targets
    //   - invalid name
    
    @org.junit.Test
    public void testVertexOperations() {
        Vertex v = new Vertex("v1");
        assertEquals("v1", v.getName());
        assertEquals(0, v.getTargetWeight("t"));
        v.setTarget("t", 4);
        assertEquals(4, v.getTargetWeight("t"));
        v.removeTarget("t");
        assertEquals(0, v.getTargetWeight("t"));
        String s = v.toString();
        assertTrue(s.contains("v1"));
    }

    @org.junit.Test(expected=IllegalArgumentException.class)
    public void testVertexNullName() {
        new Vertex(null);
    }
    
}
