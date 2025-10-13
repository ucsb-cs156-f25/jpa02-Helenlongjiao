package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returnsTrue_whenSameObject() {
        assertTrue(team.equals(team), "A team should be equal to itself");
    }

    @Test
    public void equals_returnsFalse_whenDifferentClass() {
        String testString = "test";
        assertFalse(team.equals(testString), "A team should not be equal to an object of another class");
    }

    @Test
    public void equals_returnsTrue_whenNameAndMembersAreSame() {
        team.addMember("alice");
        Team other = new Team("test-team");
        other.addMember("alice");
        assertTrue(team.equals(other), "Teams with same name and members should be equal");
    }

    @Test
    public void equals_returnsFalse_whenNamesDiffer() {
        team.addMember("alice");
        Team other = new Team("different-team");
        other.addMember("alice");
        assertFalse(team.equals(other), "Teams with different names should not be equal");
    }

    @Test
    public void equals_returnsFalse_whenMembersDiffer() {
        team.addMember("alice");
        Team other = new Team("test-team");
        other.addMember("bob");
        assertFalse(team.equals(other), "Teams with different members should not be equal");
    }

    @Test
    public void hashCode_returns_expected_value() {
        int result = team.hashCode();
        int expectedResult = -1226298695; 
        assertEquals(expectedResult, result);
    }


   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

}
