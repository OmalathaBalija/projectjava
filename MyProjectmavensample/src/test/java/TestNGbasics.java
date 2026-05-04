import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGbasics {
	
	@BeforeMethod
    public void setup() {
        System.out.println("Open browser");
    }

    @Test
    public void loginTest() {
        System.out.println("Run login");
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Close browser");
    }
	

}
