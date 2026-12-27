package tests.examples;
import org.junit.jupiter.api.*;

public class JUnitExamplesTests {
    @BeforeAll
    static void startUp(){
        System.out.println("Tests startup");
    }
    @AfterAll
    static void testsEnd(){
        System.out.println("Tests ended");
    }
    @BeforeEach
    void startBrowser(){
        System.out.println("Browser has started");
    }
    @AfterEach
    void stopBrowser(){
        System.out.println("Browser has stopped");
    }
    @Test
    void firstTest(){
        System.out.println("- First test");
    }
    @Test
    void secondTest(){
        System.out.println("- Second test");
    }
}
