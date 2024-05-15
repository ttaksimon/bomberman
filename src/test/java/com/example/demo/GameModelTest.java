package com.example.demo;

import com.example.demo.Model.GameModel;
import com.example.demo.Model.Gate;
import com.example.demo.Model.Player;
import javafx.embed.swing.JFXPanel;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GameModelTest {
    GameModel gm;
    @BeforeEach
    public void initGameModel() {
        gm = new GameModel("Dzsungel", null);
    }
    @BeforeAll
    public static void initToolkit() throws InterruptedException {
        Thread t = new Thread("JavaFX Init Thread") {
            public void run() {
                new JFXPanel();  // Initializes the JavaFX environment
            }
        };
        t.setDaemon(true);
        t.start();
        Thread.sleep(500);  // Wait for JavaFX environment to initialize
    }
    @Test
    public void testCheckInteraction() throws IOException {
        assertTrue(gm.checkInteraction(10,20,30,40) );
    }

    @Test
    public void testIsPlayerOnBomb() throws IOException {
        assertTrue(gm.isPlayerOnBomb(40,40));
    }

    @Test
    public void testCheckForMonster() throws IOException {
        assertTrue(gm.checkForMonster(40*4,40));
    }

    @Test
    public void testCheckForGate() throws IOException {
        gm.gates.add(new Gate(80, 40, new Player(120, 40, 3,true)));
        assertTrue(gm.checkForGate(80,40));
    }

    @Test
    public void testIsBetween1() throws IOException {
        assertTrue(gm.isBetween(2,1, 3));
    }
    @Test
    public void testIsBetween2() throws IOException {
        assertFalse(gm.isBetween(2,4, 3));
    }

    @Test
    public void testBattleRoyale() throws IOException {
        System.out.println(gm.edgeWalls.size());
        gm.battleRoyale();
        System.out.println(gm.edgeWalls.size());
    }
}
