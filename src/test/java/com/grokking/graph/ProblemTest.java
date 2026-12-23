package com.grokking.graph;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void findItinerary() {
        List<List<String>> tickets = new ArrayList<>();
        List<String> ticket1 = Arrays.asList("JFK","UAX");
        List<String> ticket2 = Arrays.asList("UAX","CGG");
        List<String> ticket3 = Arrays.asList("CGG","CCP");
        List<String> ticket4 = Arrays.asList("CCP","CQN");
              tickets.add(ticket1);
              tickets.add(ticket2);
              tickets.add(ticket3);
              tickets.add(ticket4);
        List<String> itinerary = Problem.findItinerary(tickets);
        System.out.println(itinerary);
    }
}
