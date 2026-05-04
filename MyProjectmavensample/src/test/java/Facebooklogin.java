import org.testng.annotations.Test;

public class Facebooklogin {
	
	@Test
	public void LoginwithValidcreds() {
		
		System.out.println("I am able to login successfully");
	}
	
	
        @Test		
		public void LoginwithInvalidCreds() {
			
			System.out.println("I am unable to login successfully");
			
			
			
		}
		
	}


