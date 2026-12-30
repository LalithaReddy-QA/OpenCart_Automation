package pageObjects;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class GiftCertificatePage
	{
				  WebDriver driver;
			  public GiftCertificatePage(WebDriver driver)
			    {
				  this.driver=driver;
				  PageFactory.initElements(driver,this);
			     }  
			      @FindBy(xpath="//input[@id='input-to-name']")
	              WebElement Rname;
			      @FindBy(xpath="//input[@id='input-to-email']")
			      WebElement Remail;
			      @FindBy(xpath="//input[@id='input-from-name']")
			      WebElement fromname;
			      @FindBy(xpath="//input[@id='input-from-email']")
			      WebElement fromemail;
			      @FindBy(xpath="//input[@value='6']")
			      WebElement radio;
			      @FindBy(xpath="//textarea[@id='input-message']")
			      WebElement mssg;
			      @FindBy(xpath="//input[@id='input-amount']")
			      WebElement amount;
			      @FindBy(xpath="//input[@name='agree']")
			      WebElement agree;
			      @FindBy(xpath="//input[@value='Continue']")
			      WebElement conti;
			      
	       public void recname(String text)
	       {
	    	   Rname.sendKeys(text);
	       }
	   
	       public void email(String text)
	       {
	    	   Remail.sendKeys(text);
	       }
	       public void yourname(String text)
	       {
	    	   fromname.sendKeys(text);
	       }
	       
	       public void youremail(String text)
	       {
	    	   fromemail.sendKeys(text);
	       }
	       public void radiobutton()
	       {
	    	   radio.click();
	       }  
	       
	       public void message(String text)
	       {
	    	   mssg.sendKeys(text);
	       }
	       
	       public void ramount(String text)
	       {
	    	   amount.clear();
	    	   amount.sendKeys(text);
	            }
	       
	       public void chkagree()
	       {
	    	       	   agree.click();
	            }
	       public void continuebutton()
	       {
	    	   conti.click();
	            }
	     }

