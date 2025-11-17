/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

/**
 * Tests for instance methods of Graph.
 * 
 * <p>PS2 instructions: you MUST NOT add constructors, fields, or non-@Test
 * methods to this class, or change the spec of {@link #emptyInstance()}.
 * Your tests MUST only obtain Graph instances by calling emptyInstance().
 * Your tests MUST NOT refer to specific concrete implementations.
 */
public abstract class GraphInstanceTest {
    
    // Testing strategy
    //   TODO
    
    /**
     * Overridden by implementation-specific test classes.
     * 
     * @return a new empty graph of the particular implementation being tested
     */
    public abstract Graph<String> emptyInstance();
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    @Test
    public void testInitialVerticesEmpty() {
        // TODO you may use, change, or remove this test
        assertEquals("expected new graph to have no vertices",
                Collections.emptySet(), emptyInstance().vertices());
    }
    
    // TODO other tests for instance methods of Graph
    @Test
    public void testAddVertices() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertTrue(g.add("B"));
        Set<String> expected = new HashSet<>();
        expected.add("A"); expected.add("B");
        assertEquals(expected, g.vertices());
    }

    @Test
    public void testAddDuplicateVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("v"));
        assertFalse(g.add("v"));
        Set<String> expected = new HashSet<>(); expected.add("v");
        assertEquals(expected, g.vertices());
    }

    @Test
    public void testRemoveVertex() {
        Graph<String> g = emptyInstance();
        g.add("x"); g.add("y");
        assertTrue(g.remove("x"));
        assertFalse(g.vertices().contains("x"));
        assertFalse(g.remove("x"));
    }

    @Test
    public void testSetAddUpdateRemoveEdge() {
        Graph<String> g = emptyInstance();
        // add edge A->B weight 5
        assertEquals(0, g.set("A","B",5));
        // vertices added
        Set<String> expectedV = new HashSet<>(); expectedV.add("A"); expectedV.add("B");
        assertEquals(expectedV, g.vertices());
        // check targets and sources
        Map<String,Integer> tA = g.targets("A");
        assertEquals(1, tA.size());
        assertEquals(Integer.valueOf(5), tA.get("B"));
        Map<String,Integer> sB = g.sources("B");
        assertEquals(1, sB.size());
        assertEquals(Integer.valueOf(5), sB.get("A"));

        // update edge
        assertEquals(5, g.set("A","B",7));
        assertEquals(Integer.valueOf(7), g.targets("A").get("B"));

        // remove edge
        assertEquals(7, g.set("A","B",0));
        assertFalse(g.targets("A").containsKey("B"));
        assertFalse(g.sources("B").containsKey("A"));
    }

    @Test
    public void testMultipleEdgesSourcesTargets() {
        Graph<String> g = emptyInstance();
        g.set("A","B",3);
        g.set("C","B",4);
        g.set("A","D",2);
        Map<String,Integer> sB = g.sources("B");
        assertEquals(2, sB.size());
        assertEquals(Integer.valueOf(3), sB.get("A"));
        assertEquals(Integer.valueOf(4), sB.get("C"));
        Map<String,Integer> tA = g.targets("A");
        assertEquals(2, tA.size());
        assertEquals(Integer.valueOf(3), tA.get("B"));
        assertEquals(Integer.valueOf(2), tA.get("D"));
    }
    
}
