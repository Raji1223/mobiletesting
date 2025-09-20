
public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\driver\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		File src=((TakeScreenshot)driver).getScreenShotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\hp\\Pictures\\screenshot.png");
		FileUtils.copyFile(src,dest);
		System.out.println("sucess");
		
		
	
		Thread.sleep(2000);
		driver.close();
}