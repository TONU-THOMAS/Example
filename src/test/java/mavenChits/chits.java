package mavenChits;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
public class chits {

	

	 
		WebDriver driver;
		
		@BeforeClass
		
		public void setUp (){
			String desktopPath = System.getProperty("user.home")+"/Desktop";
			ChromeOptions options=new ChromeOptions();
			options.addArguments("download.default_directory="+desktopPath);
			options.addArguments("download.prompt_for_download=false");
			options.addArguments("download.directory_upgrade=true");
			
			
			//initialize chromedriver with options
			driver=new ChromeDriver(options);
			driver.manage().window().maximize();
			driver.get("https://www.wahylab.com/gendemo/");
			
			
			
			
			
		}
		
		
		@Test(priority=1,enabled=true)
		public void login() {
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
			
			WebElement usernamefield=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
			usernamefield.sendKeys("admin");
			
			WebElement passwordfield=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
			passwordfield.sendKeys("admin@gentleman");
			
			
			WebElement loginbutton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/form/button")));
			loginbutton.click();
			
			
		}
		@Test(priority=2,enabled=false)
		public void designation() {
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
			
			driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[9]/a")).click();
			try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
			
			//add designation
			driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/a/button")).click();
			try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
			
			//designation name
			WebElement name=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[1]/div/input")));
			name.sendKeys("Data analyst");
			
			//save
			driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[2]/div/input")).click();
			try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
			
			//show100
			WebElement show1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			Select show100 = new Select(show1);
			show100.selectByVisibleText("100");
			//show200
			WebElement show2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			Select show200 = new Select(show2);
			show200.selectByVisibleText("200");
			//show300
			WebElement show3=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			Select show300 = new Select(show3);
			show300.selectByVisibleText("300");
			//show400
			WebElement show4=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			Select show400 = new Select(show4);
			show400.selectByVisibleText("400");
			
			//copy
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //excell
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //pdf
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //csv
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        
	        
	        //search
	        WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        search.sendKeys("Data analyst");
	        
	        //back
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        
	        //edit
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[5]/div[2]/table/tbody/tr[1]/td[3]/center/a[1]")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //editName
	        WebElement editName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[1]/div/input")));
	        editName.clear();
	        editName.sendKeys("Data checker");
	        //save
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[2]/div/input")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //next
	        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[4]/a")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //previous
	        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //home
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        
	    
		
		}
		
		@Test(priority=3,enabled=false)
		public void items() {
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
	        //items
			driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[3]/div/a")).click();
			  try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
			  //100
			  WebElement show100 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show1=new Select(show100);
			  show1.selectByVisibleText("100");
			  //200
			  WebElement show200 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show2=new Select(show200);
			  show2.selectByVisibleText("200");
			  //300
			  WebElement show300 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show3=new Select(show300);
			  show3.selectByVisibleText("300");
			  //400
			  WebElement show400 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show4=new Select(show400);
			  show4.selectByVisibleText("400");
			  
			//copy
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //excell
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //pdf
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //csv
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		                                                                                                
		        //search
		        WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[3]/label/input")));
		        search.sendKeys("PROXY");
		        //back
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		      //next
		        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[4]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //previous
		        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //home
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        
		        
		        
			  
		
		}
		@Test(priority=4,enabled=false)
		public void mbtr() {
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
			//mutual bank transfer request
			 driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[4]/div/a[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //100
				  WebElement show100 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
				  Select show1=new Select(show100);
				  show1.selectByVisibleText("100");
				  //200
				  WebElement show200 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
				  Select show2=new Select(show200);
				  show2.selectByVisibleText("200");
				  //300
				  WebElement show300 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
				  Select show3=new Select(show300);
				  show3.selectByVisibleText("300");
				  //400
				  WebElement show400 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
				  Select show4=new Select(show400);
				  show4.selectByVisibleText("400");
				  
				//copy
			        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
			        try {
			        	Thread.sleep(10000);
			        } catch (InterruptedException e) {
			        	e.printStackTrace();
			        }
			        //excell
			        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
			        try {
			        	Thread.sleep(10000);
			        } catch (InterruptedException e) {
			        	e.printStackTrace();
			        }
			        //pdf
			        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
			        try {
			        	Thread.sleep(10000);
			        } catch (InterruptedException e) {
			        	e.printStackTrace();
			        }
			        //csv
			        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
			        try {
			        	Thread.sleep(10000);
			        } catch (InterruptedException e) {
			        	e.printStackTrace();
			        }
			        //search
			        WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[3]/label/input")));
			        search.sendKeys("PROXY");
			    
			      //home
			        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
			        try {
			        	Thread.sleep(10000);
			        } catch (InterruptedException e) {
			        	e.printStackTrace();
			        }
		        
		}
		@Test(priority = 5, enabled = false)
		public void bsra() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    //branch stock request approval
		    driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[5]/div/a")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //100
			  WebElement show100 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show1=new Select(show100);
			  show1.selectByVisibleText("100");
			  //200
			  WebElement show200 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show2=new Select(show200);
			  show2.selectByVisibleText("200");
			  //300
			  WebElement show300 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show3=new Select(show300);
			  show3.selectByVisibleText("300");
			  //400
			  WebElement show400 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show4=new Select(show400);
			  show4.selectByVisibleText("400");
			  
			//copy
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //excell
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //pdf
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //csv
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //search
		        WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[3]/label/input")));
		        search.sendKeys("PROXY");
		    
		      //home
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
	        
		}

		@Test(priority = 6, enabled = false)
		public void branches() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    //branches
		    driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[6]/div/a")).click();
	        try {
	        	Thread.sleep(10000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	      //add branch
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }  
	        
	        //branch name
	        WebElement add=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"name\"]")));
	        add.sendKeys("Wahy");
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }  
	        //branch address
	        WebElement addAddress=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"address\"]")));
	        addAddress.sendKeys("EKM");
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }  
	        //branch phone number
	        WebElement addPhone=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"phone\"]")));
	        addPhone.sendKeys("1234567890");
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }  
	        //branch email id
	        WebElement addEmail=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"email\"]")));
	        addEmail.sendKeys("1234abcg@gmail.com");
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }  
	        
	        //save
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div/button[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }  
	        
	        
	        //100
			  WebElement show100 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show1=new Select(show100);
			  show1.selectByVisibleText("100");
			  //200
			  WebElement show200 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show2=new Select(show200);
			  show2.selectByVisibleText("200");
			  //300
			  WebElement show300 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show3=new Select(show300);
			  show3.selectByVisibleText("300");
			  //400
			  WebElement show400 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[1]/label/select")));
			  Select show4=new Select(show400);
			  show4.selectByVisibleText("400");
			  
			//copy
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //excell
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //pdf
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //csv
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //search
		        WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/section[2]/div/div/div[2]/div/div[3]/label/input")));
		        search.sendKeys("PROXY");
		    
		      //home
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		}

		@Test(priority = 7, enabled = false)
		public void category() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  //Categorys
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[8]/div/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //add category
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/a/button")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	         //category name
	        WebElement add=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"cate_name\"]")));
	        add.sendKeys("Tester");
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //save
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[2]/div/input")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //search
	        WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_filter\"]/label/input")));
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //back
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //100 entries
	        driver.findElement(By.xpath("//*[@id=\"designation_table_length\"]/label/select/option[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //200 entries
	        driver.findElement(By.xpath("//*[@id=\"designation_table_length\"]/label/select/option[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	      //300 entries
	        driver.findElement(By.xpath("//*[@id=\"designation_table_length\"]/label/select/option[3]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //400 entries
	        driver.findElement(By.xpath("//*[@id=\"designation_table_length\"]/label/select/option[4]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //copy
	        driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	      //excel
	        driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //pdf
	        driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[3]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 

	      //csv
	        driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[5]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //edit
	        driver.findElement(By.xpath("//*[@id=\"designation_table\"]/tbody/tr[1]/td[3]/center/a[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //editing
	        WebElement edit=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"cate_name\"]")));
	        edit.clear();
	        edit.sendKeys("developer");
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //save edit
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[2]/div/input")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //next page
	        driver.findElement(By.xpath("//*[@id=\"designation_table_next\"]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	      //previous page
	        driver.findElement(By.xpath("//*[@id=\"designation_table_previous\"]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //home
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
		}
		@Test(priority = 8, enabled = false)
		public void totalEmployees() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  //total employees
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[9]/div/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //add employees
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/a/button")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	//add user-branch
	        
	        WebElement userbranch = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("branch_name")));
	        Select branch = new Select(userbranch);
	       branch.selectByVisibleText("kottayam");
	       
	       // add designation
	        WebElement userdesignation = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[2]/div/select")));
	       Select designation = new Select(userdesignation);
	       designation.selectByVisibleText("software tester");
	       
	       //add name
	       WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"emp_name\"]")));
	       name.sendKeys("aswin");
	   
	        //address
	        WebElement address = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"emp_address\"]")));
	        address.sendKeys("ekm 1345 kochi");
	        
	        //phone nmber
	        WebElement number = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"emp_phone\"]")));
	        number.sendKeys("1234567890");
	        
	        //email
	        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"emp_mail\"]")));
	        email.sendKeys("abcd@gmail.com");
	         
	      //save
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[7]/div/input")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //100
	        WebElement one = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        Select hund = new Select(one);
	        hund.selectByVisibleText("100");
	         //200
	        WebElement two = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        Select thund = new Select(two);
	        thund.selectByVisibleText("200");
	        
	      //show 300
	        WebElement three = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        Select thhund = new Select(three);
	       thhund.selectByVisibleText("300");
	         
	       //show 400
	       WebElement four = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	       Select fhund = new Select(four);
	       fhund.selectByVisibleText("400"); 
	        
	        //copy
	        driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //excel
	        driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //pdf
	        driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[3]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	      //csv
	        driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[5]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //search
	        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_filter\"]/label/input")));
	        search.sendKeys("manu");
	        
	        //back
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //edit
	        driver.findElement(By.xpath("//*[@id=\"designation_table\"]/tbody/tr[1]/td[8]/center/a[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //editing branch
	        WebElement branc = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[1]/div/select")));
	        Select newbranch = new Select(branc);
	        newbranch.selectByVisibleText("Ernakulam");
	         
	        //save
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[7]/div/input")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //next button
	        driver.findElement(By.xpath("//*[@id=\"designation_table_next\"]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	      //previous button
	        driver.findElement(By.xpath("//*[@id=\"designation_table_previous\"]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	      //home button
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
		}
		@Test(priority = 9, enabled = false)
		public void branchReturns() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  //branch returns
		    driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[10]/div/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	       //100
	        WebElement show1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"requestTable_length\"]/label/select")));
	        Select show100 = new  Select (show1);
	        show100.selectByVisibleText("100");
	       
	      //200
	        WebElement show2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"requestTable_length\"]/label/select")));
	        Select show200 = new  Select (show2);
	        show200.selectByVisibleText("200");
	        
	      //300
	        WebElement show3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"requestTable_length\"]/label/select")));
	        Select show300 = new  Select (show3);
	        show300.selectByVisibleText("300");
	        
	      //400
	        WebElement show4 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"requestTable_length\"]/label/select")));
	        Select show400 = new  Select (show4);
	        show400.selectByVisibleText("400");
	        
	        //search
	        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"requestTable_filter\"]/label/input")));
	        search.sendKeys("MAC");
	        //search.clear();
	                
	  
	        //copy
	        driver.findElement(By.xpath("//*[@id=\"requestTable_wrapper\"]/div[2]/a[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        

	        //excel
	        driver.findElement(By.xpath("//*[@id=\"requestTable_wrapper\"]/div[2]/a[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //pdf
	        driver.findElement(By.xpath("//*[@id=\"requestTable_wrapper\"]/div[2]/a[3]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	      //csv
	        driver.findElement(By.xpath("//*[@id=\"requestTable_wrapper\"]/div[2]/a[5]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //next
	        driver.findElement(By.xpath("//*[@id=\"requestTable_next\"]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //previous
	        driver.findElement(By.xpath("//*[@id=\"requestTable_previous\"]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //home
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
		}
		@Test(priority = 10, enabled = false)
		public void vendors() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  //vendors
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[11]/div/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	       //add vendors
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //vendor name
	        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[1]/div/input")));
	        name.sendKeys("wahy");
	        
	      //vendor address
	        WebElement address = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[2]/div/textarea")));
	        address.sendKeys("ekm");
	        
	        //email
	        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[3]/div/input")));
	        email.sendKeys("ekm@gmail.com");
	        
	        //phone
	        WebElement phone = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[4]/div/input")));
	        phone.sendKeys("1234567890");
	        
	        //gst
	        WebElement gst = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[5]/div/input")));
	        gst.sendKeys("10AABCU9603R1Z2");
	        
	      //pan
	        WebElement pan = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[6]/div/input")));
	        pan.sendKeys("BAPR2323OP");
	        
	        //save
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[7]/div/input")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //100
	        WebElement show1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        Select show100 = new Select(show1);
	        show100.selectByVisibleText("100");
	      //200
	        WebElement show2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        Select show200 = new Select(show2);
	        show200.selectByVisibleText("200");
	      //300
	        WebElement show3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        Select show300 = new Select(show1);
	        show300.selectByVisibleText("300"); 
	      //400
	        WebElement show4 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        Select show400 = new Select(show4);
	        show400.selectByVisibleText("400");
	        
	        
	        //search
	        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        search.sendKeys("tonu");
	        
	        
	        //edit
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[5]/div[2]/table/tbody/tr[1]/td[8]/center/a[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //edit
	        WebElement edit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[1]/div/input")));
	        edit.clear();
	        edit.sendKeys("wahy");
	        
	        //edit save
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[7]/div/input")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //home
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
		}
		@Test(priority = 11, enabled = false)
		public void reorderNotificationMaster() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  //reorder notification master
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[12]/div/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        
	        //100
	        WebElement show1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        Select show100 = new Select(show1);
	        show100.selectByVisibleText("100");
	         
	        //200
	        WebElement show2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        Select show200 = new Select(show2);
	        show200.selectByVisibleText("200");
	        
	        //300
	        WebElement show3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        Select show300 = new Select(show3);
	        show300.selectByVisibleText("300");
	       
	        //400
	        WebElement show4 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        Select show400 = new Select(show4);
	        show400.selectByVisibleText("400");
	        //copy
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	      //excel
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	      //pdf
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	      //csv
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        
	        //search
	        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        search.sendKeys("wahy");
	        
	        //home
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	                
		}
		@Test(priority = 12, enabled = false)
		public void usersList() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  //users list
		    driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[2]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        
	        //add user
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/button")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        
	        //user name
	        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/div/div/form/div[1]/div/div[1]/input")));
	        name.sendKeys("wahy4");
	      //user email
	        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/div/div/form/div[1]/div/div[2]/input")));
	        email.sendKeys("wahy1@gmail.com");
	        //user password
	        WebElement pass = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/div/div/form/div[1]/div/div[3]/input")));
	        pass.sendKeys("wahy1234");
	        
	        //branch
	        WebElement branches = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/div/div/form/div[1]/div/div[4]/select")));
	        Select branch = new Select(branches);
	        branch.selectByVisibleText("Ernakulam");
	        //type
	        WebElement types = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/div/div/form/div[1]/div/div[5]/select")));
	        Select type = new Select(types);
	        type.selectByVisibleText("USER");
	        
	        //add user
	        driver.findElement(By.xpath("/html/body/div[1]/div[3]/div/div/form/div[2]/button[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        }
	        //OK prompt 
	        driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //100
	        WebElement show1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        Select show100 = new Select(show1);
	        show100.selectByVisibleText("100");
	        //200
	        WebElement show2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        Select show200 = new Select(show2);
	        show200.selectByVisibleText("200");
	        //300
	        WebElement show3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        Select show300 = new Select(show3);
	        show300.selectByVisibleText("300");
	      //400
	        WebElement show4 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        Select show400 = new Select(show4);
	        show400.selectByVisibleText("400");
	        
	        //copy
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //excel
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //pdf
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //csv
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //search
	        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        search.sendKeys("Anu");
	        
	        //back
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 

	        //edit
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[5]/div[2]/table/tbody/tr[1]/td[4]/center/button[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //username
	        WebElement nam = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[2]/div/div/form/div[1]/div/div[1]/input[2]")));
	        nam.clear();
	        nam.sendKeys("tonu");
	        //modify
	        driver.findElement(By.xpath("/html/body/div[1]/div[2]/div/div/form/div[2]/button[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //OK prompt
	        driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 

	        //delete
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[5]/div[2]/table/tbody/tr[1]/td[4]/center/button[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //confirm prompt
	        driver.findElement(By.xpath("//*[@id=\"deleteModal\"]/div/div/form/div[2]/button[2]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //OK prompt
	        driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	                                      
	        //click next
	        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[8]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        //click previous
	        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
	        
	        //home
	        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        try {
	        	Thread.sleep(5000);
	        } catch (InterruptedException e) {
	        	e.printStackTrace();
	        } 
		}
	        @Test(priority = 13, enabled = false)
			public void vendorPayment() {
			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			  //vendor payment
		        driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[4]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //next
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[6]/ul/li[4]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //previous
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[6]/ul/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //100
		        WebElement show1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
		        Select show100 = new Select(show1);
		        show100.selectByVisibleText("100");
		      //200
		        WebElement show2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
		        Select show200 = new Select(show2);
		        show200.selectByVisibleText("200");
		      //300
		        WebElement show3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
		        Select show300 = new Select(show3);
		        show300.selectByVisibleText("300");
		      //400
		        WebElement show4 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
		        Select show400 = new Select(show4);
		        show400.selectByVisibleText("400");
//		     //all
//		        WebElement showAll = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
//		        Select showall = new Select(showAll);
//		        showall.selectByVisibleText("All");
		       
		        //copy
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //excell
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //pdf
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //csv
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		       
		        //search
		        WebElement search =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
		        search.sendKeys("asd");
		        //home
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
	        }
	        @Test(priority = 14, enabled = false)
			public void purchase() {
			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    driver.findElement(By.linkText("Purchase")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		/*	    //add purchase
			    driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/a")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
			    //vendor list
			    WebElement list = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[1]/div/select")));
			    Select lists=new Select(list);
			    lists.selectByVisibleText("wahy");
			    //bill no
			    WebElement bill=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[2]/div/input")));
			   bill.sendKeys("1234567");
			   //date 
			   WebElement date=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[4]/div/input")));
			   date.sendKeys("12-3-2020");
			   // save
			   driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[7]/div/input")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
			    //ok prompt
			    driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } */
			    //next
		        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[8]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		        //previous
		        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
			    
			    //100
			    WebElement show1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			    Select show100=new Select(show1);
			    show100.selectByIndex(1);
			  //200
			    WebElement show2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			    Select show200=new Select(show2);
			    show200.selectByIndex(2);
			  //300
			    WebElement show3=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			    Select show300=new Select(show3);
			    show300.selectByValue("300");
			  //400
			    WebElement show4=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			    Select show400=new Select(show4);
			    show400.selectByValue("400");

		       /* //copy
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //excell
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //pdf
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //csv
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } */
		        
		        //search
		        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
			    search.sendKeys("Sk");
			    //back
			    driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		       
		        //home
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
	        }
	        @Test(priority = 15, enabled = false)
			public void rop() {
			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    //rop
			    driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[6]/a")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
			    //add rop
			    driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/button")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
			    //branch
			    WebElement branch=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[2]/form/div/div/div[2]/div[1]/div/select")));
			    Select bran=new Select(branch);
			    bran.selectByVisibleText("kottayam");
			    //item
			    WebElement item=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[2]/form/div/div/div[2]/div[2]/div/select")));
			    Select items=new Select(item);
			    items.selectByVisibleText("PROXY");
			    //rop
			    WebElement rop=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[2]/form/div/div/div[2]/div[3]/div/input")));
			    rop.sendKeys("30");
			    //add
			    driver.findElement(By.xpath("/html/body/div[1]/div[2]/form/div/div/div[2]/div[4]/button[2]")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
			    //ok prompt
			    driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
			    //100
			    WebElement show100 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			    Select show1=new Select(show100);
			    show1.selectByVisibleText("100");
			    //200
			    WebElement show200 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			    Select show2=new Select(show200);
			    show2.selectByVisibleText("200");
			    //300
			    WebElement show300 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			    Select show3=new Select(show300);
			    show3.selectByVisibleText("300");
			    //400
			    WebElement show400 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
			    Select show4=new Select(show400);
			    show4.selectByVisibleText("400");
			    
			    //copy
			  //copy
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //excell
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //pdf
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        }
		        //csv
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		        //search
		        WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
		        search.sendKeys("Ernakulam");
		        //edit
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[5]/div[2]/table/tbody/tr[1]/td[6]/center/a[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		        //edit rop
		        WebElement editRop=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/form/div/div/div[2]/div[3]/div/input")));
	            editRop.sendKeys("30");
	            //modify
	            driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div/div/div[2]/div[4]/button[2]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		        //ok prompt
		        driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		        //next
		        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[4]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		        //previuos
		        driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		        //home
		        driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
		        try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
		        
	        }
	        @Test(priority = 16, enabled = false)
			public void itemCategory() {
			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    //item category
			    driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[7]/a")).click();
			    try {
		        	Thread.sleep(10000);
		        } catch (InterruptedException e) {
		        	e.printStackTrace();
		        } 
			    //add category
			    driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/a/button")).click();
			    try {
			    	Thread.sleep(5000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //category name
			    WebElement name=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("cate_name")));
			    name.sendKeys("tester");
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //save
			    driver.findElement(By.name("submit")).click();
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //100
			    WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("designation_table_length")));
			    Select sh100=new Select(s100);
			    sh100.selectByVisibleText("100");
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //200
			    WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("designation_table_length")));
			    Select sh200=new Select(s200);
			    sh200.selectByVisibleText("200");
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //300
			    WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("designation_table_length")));
			    Select sh300=new Select(s300);
			    sh300.selectByVisibleText("300");
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    
			    //400
			    WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("designation_table_length")));
			    Select sh400=new Select(s400);
			    sh400.selectByIndex(3);
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //copy
			    driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[1]")).click();
			    try {
			    	Thread.sleep(1000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //excel
			    driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[2]")).click();
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //pdf
			    driver.findElement(By.xpath(" //*[@id=\"designation_table_wrapper\"]/div[2]/a[3]")).click();
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //csv
			    driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    
			    //search
			    WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_filter\"]/label/input")));
			    search.sendKeys("IT");
			    try {
			    	Thread.sleep(1000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //back
			    driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
			    try {
			    	Thread.sleep(10000);
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //edit
			    driver.findElement(By.xpath("//*[@id=\"designation_table\"]/tbody/tr[1]/td[3]/center/a[1]")).click();
			    try {
			    	Thread.sleep(10000);
			    	
			    }catch(InterruptedException e) {
			    	e.printStackTrace();
			    }
			    //edit name
			    WebElement editName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("cate_name")));
			    editName.clear();
			    editName.sendKeys("manager");
			 try {
				 Thread.sleep(10000);
			 }catch(InterruptedException e) {
				 e.printStackTrace();
			 }
			 //save
			 driver.findElement(By.name("submit")).click();
			 try {
				 Thread.sleep(10000);
				 
			 }catch(InterruptedException e) {
				 e.printStackTrace();
			 }
			 //next
			 driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[5]/a")).click();
			 try {
				 Thread.sleep(10000);
			 }catch(InterruptedException e) {
				 e.printStackTrace();
			 }
			//previous
			 driver.findElement(By.xpath("//*[@id=\"designation_table_previous\"]/a")).click();
			 try {
				 Thread.sleep(10000);
			 }catch(InterruptedException e) {
				 e.printStackTrace();
			 }
			 //home
			 driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
			 try {
				 Thread.sleep(10000);
			 }catch(InterruptedException e) {
				 e.printStackTrace();
			 }
	        }
	        @Test(priority=17,enabled=false)
	        public void item() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//item
	        	driver.findElement(By.xpath("//*[@id=\"navi\"]/li[8]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//add item
	        	driver.findElement(By.xpath("//*[@id=\"addItemBtn\"]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//item category
	        	WebElement itemCate=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"addItemModal\"]/div/div/div[2]/form/div[1]/select")));
	        	Select item=new Select(itemCate);
	        	item.selectByVisibleText("PRINTING");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//item name
	        	WebElement itemName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("item_name")));
	        	itemName.sendKeys("bag");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//opening stock
	        	WebElement stocks=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("opening_stock")));
	        	stocks.sendKeys("30");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//add button
	        	driver.findElement(By.xpath("/html/body/div[1]/div[2]/div/div/div[2]/form/div[4]/input")).click();
	        	try {
	        		Thread.sleep(100);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//ok prompt
	        	driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//edit category
	        	driver.findElement(By.name("editCategory")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//select item
	        	WebElement items=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/form/div/div/div[2]/div[1]/select")));
	        	Select ite=new Select(items);
	        	ite.selectByVisibleText("PROXY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//category
	        	WebElement category=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/form/div/div/div[2]/div[2]/select")));
	        	Select categ=new Select(category);
	        	categ.selectByVisibleText("STATIONARY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//submit
	        	driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div/div/div[3]/button[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//ok prompt
	        	driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        	search.sendKeys("PROXY");
	        	//back
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//next
	        	driver.findElement(By.xpath("//*[@id=\"items_table_next\"]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//previous
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	/*//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}*/
	        }
	        @Test(priority=18,enabled=false)
	        public void employee() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//employee
	        	driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[10]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//add employee
	    /*    	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/a/button")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//branch name
	        	WebElement name=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[1]/div/select")));
	        	Select names=new Select(name);
	        	names.selectByVisibleText("kottayam");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//designation name
	        	WebElement designation=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[2]/div/select")));
	        	Select desig=new Select(designation);
	        	desig.selectByVisibleText("QA");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        //employee name
	        	WebElement empName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[3]/div/input")));
	        	empName.sendKeys("Tonu");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//save
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[7]/div/input")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}*/
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByVisibleText("100");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByVisibleText("200");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByVisibleText("300");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByVisibleText("400");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]"));
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[2]"));
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]"));
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]"));
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        	search.sendKeys("aswin");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//back
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//edit
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[5]/div[2]/table/tbody/tr[1]/td[8]/center/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//employee name
	        	WebElement name=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[3]/div/input")));
	        	name.clear();
	        	name.sendKeys("albin");
	        	//save
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[2]/div[7]/div/input")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        }
	        @Test(priority=19,enabled=false)
	        public void openingStock() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//opening stock
	        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[11]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByVisibleText("100");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByVisibleText("200");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByVisibleText("300");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"designation_table_length\"]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByVisibleText("400");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]"));
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("//*[@id=\"designation_table_wrapper\"]/div[2]/a[2]"));
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]"));
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]"));
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        	search.sendKeys("aswin");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//back
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        	//next
	        	driver.findElement(By.xpath("//*[@id=\"items_table_next\"]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//previous
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}

	        	
	        }
	        @Test(priority=20,enabled=false)
	        public void purchaseStock() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[12]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement search =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        	search.sendKeys("BOX FILE");
	        	//back
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//next
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[9]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//previous
	        	driver.findElement(By.xpath("//*[@id=\"designation_table_previous\"]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        	
	        }
	        @Test(priority=21,enabled=false)
	        public void purchaseReturn(){
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//purcahse return
	        	driver.findElement(By.xpath("//*[@id=\"navi\"]/li[13]/a")).click();
	        	try {
	        		Thread.sleep(1000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        	search.sendKeys("PROXY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//back
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//next
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[9]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//previous
	        	driver.findElement(By.xpath("//*[@id=\"designation_table_previous\"]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	


	        }
	        @Test(priority=22,enabled=false)
	        public void consumptionReport() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//consumption report
	        	driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[16]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//branch list
	        	WebElement branchList=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[1]/div/select")));
	        	Select branch=new Select(branchList);
	        	branch.selectByVisibleText("kottayam");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//item
	        	WebElement items=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[2]/div/select")));
	        	Select item=new Select(items);
	        	item.selectByVisibleText("FEED BACK FORM");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//from date
	        	WebElement fromDate=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[3]/div/input")));
	        	fromDate.sendKeys("4-8-2020");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//to date
	        	WebElement toDate=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[4]/div/input")));
	        	toDate.sendKeys("4-8-2025");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[5]/div/button")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/button[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        //home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        }
	        @Test(priority=23,enabled=false)
	        public void masterConsumptionReport() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//master consumption report
	        	driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[17]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//items
	        	WebElement items=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[1]/div/select")));
	        	Select item=new Select(items);
	        	item.selectByVisibleText("FEED BACK FORM");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//from
	        	WebElement fromDate=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[2]/div/input")));
	        	fromDate.sendKeys("1-1-2021");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//to
	        	WebElement toDate=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[3]/div/input")));
	        	toDate.sendKeys("1-1-2025");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/form/div[4]/div/button")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/button[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        }
	        @Test(priority=24,enabled=false)
	        public void globalStock() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//global stock
	        	driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[18]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/button[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//back
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        }
	        @Test(priority=25,enabled=false)
	        public void outOfStockItems() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//out of stock item
	        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[19]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//branch list
	        	WebElement branchList=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div/div/select")));
	        	Select branch=new Select(branchList);
	        	branch.selectByVisibleText("kottayam");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[2]/a[3]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[3]/label/input")));
	        	search.sendKeys("PROXY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//back
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[2]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        }
	        @Test(priority=26,enabled=false)
	        public void stockRequest() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//stock request
	        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[20]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//next
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[9]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//previous
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        	search.sendKeys("PROXY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        }
	        @Test(priority=27,enabled=false)
	        public void branchToBranchRequest() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//branch to branch request
	        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[21]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        	search.sendKeys("PROXY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        	
	        }
	        @Test(priority=28,enabled=false)
	        public void branchReturn() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//brnchreturn
	        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[22]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[3]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//next
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[9]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//previous
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        	//search
	        	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[2]/div/div[3]/label/input")));
	        	search.sendKeys("PROXY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        	
	        }
	        @Test(priority=29,enabled=false)
	        public void purchaseReport() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//	        	//reports
	        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[23]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
        	//purchaseReport
        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[23]/ul/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//fromdate
	        	WebElement fromDate=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/div/div[2]/div[1]/input")));
	        	fromDate.sendKeys("2-2-2022");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//todate
	        	WebElement toDate=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[2]/div/div[2]/div[2]/input")));
	        	toDate.sendKeys("2-2-2025");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[1]/div[3]/div/button")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[2]/a[3]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//search
	        	WebElement searc=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/section[2]/div/div/div[3]/div/div[3]/label/input")));
	        	searc.sendKeys("PROXY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        	
	        }
	        @Test(priority=30,enabled=true)
	        public void adminTools() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        	//admin tools
	        	driver.findElement(By.xpath("/html/body/div[1]/aside/section/ul/li[24]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	       /* 	//modify branch stock
	        	driver.findElement(By.xpath("/html/body/div/div[1]/div/section[2]/div/div/div[2]/div[1]/button")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//select branch
	        	WebElement branches=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[2]/div/div/div[2]/form/div/div[1]/select")));
	        	Select branch=new Select(branches);
	        	branch.selectByVisibleText("kottayam");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//select item
	        	WebElement items=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[2]/div/div/div[2]/form/div/div[2]/select")));
	        	Select item=new Select(items);
	        	item.selectByVisibleText("FEED BACK FORM");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//opening stock
	        	WebElement stock=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[2]/div/div/div[2]/form/div/div[3]/input")));
	        	stock.sendKeys("40");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//procced
	        	driver.findElement(By.xpath("/html/body/div[1]/div[2]/div/div/div[3]/button[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//ok propmt
	        	driver.findElement(By.xpath("/html/body/div[2]/div/div[10]/button[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//download backup
	        	driver.findElement(By.xpath("/html/body/div/div[1]/div/section[2]/div/div/div[2]/div[3]/form/button")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//100
	        	WebElement s100=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh100=new Select(s100);
	        	sh100.selectByIndex(0);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//200
	        	WebElement s200=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh200=new Select(s200);
	        	sh200.selectByIndex(1);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//300
	        	WebElement s300=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh300=new Select(s300);
	        	sh300.selectByIndex(2);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//400
	        	WebElement s400=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[1]/label/select")));
	        	Select sh400=new Select(s400);
	        	sh400.selectByIndex(3);
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//copy
	        	driver.findElement(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[2]/a[1]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//excel
	        	driver.findElement(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[2]/a[2]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//pdf
	        	driver.findElement(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[2]/a[4]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//csv
	        	driver.findElement(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[2]/a[5]")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}*/
	        	//next
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[7]/ul/li[4]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//previous
	        	driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[7]/ul/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        	//search
	        	WebElement searc=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div[1]/div/section[2]/div/section/div/div/div[2]/div/div[3]/label/input")));
	        	searc.sendKeys("PROXY");
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	//home
	        	driver.findElement(By.xpath("/html/body/div/div[1]/div/section[1]/ol/li[1]/a")).click();
	        	try {
	        		Thread.sleep(10000);
	        	}catch(InterruptedException e) {
	        		e.printStackTrace();
	        	}
	        	
	        	
	        	
	        	
	        }
		@AfterClass

				public void tearDown() {

					if(driver != null) {

						driver.quit();

					}

				}

			

		

		}

