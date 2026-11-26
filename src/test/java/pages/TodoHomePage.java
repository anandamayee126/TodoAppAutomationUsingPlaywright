package pages;

import org.testng.Assert;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.TodoBaseTest;

public class TodoHomePage extends TodoBaseTest {
	private Page page;
	private final String reactLink="//span[text()=\"React\"]/..";
	private final String textBox="//input[@data-testid='text-input']";
	private final String wrongTodo="//label[text()='Leran Playwright']";
	private final String wrongTodoInput="//label[text()='Leran Playwright']/..//input";
	private final String listLocator="//ul[@data-testid='todo-list']/li";
	
	public TodoHomePage(Page page) {
		this.page=page;
	}
	public void clickReactLink() {
		page.click(reactLink);
	}
	public void addTask(String taskName) {
		
	      page.fill(textBox,taskName);
	      page.press(textBox,"Enter");
	      
//	      page.press(wrongTodo,"Enter");
//	      page.click(textBox);
//	      page.fill(textBox,"Sleep");
//	      page.press(textBox,"Enter");
	      
		
	}
	public void editTask(String newTask) {
		page.locator(wrongTodo).dblclick();
//	      page.click(wrongTodo);
	      page.locator(wrongTodoInput).press("Control+A");
	      page.locator(wrongTodoInput).press("Backspace");
	      page.locator(wrongTodoInput).type(newTask);
	}
	public void doneTask(String doneTaskName) {
		page.getByRole(AriaRole.LISTITEM).filter(new Locator.FilterOptions().setHasText(doneTaskName)).getByTestId("todo-item-toggle").check();
		
	}
	public void checkAllTabCount() {
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Active")).click();
	      int count1= page.locator(listLocator).count();
	      if(count1==2) {
	    	  Assert.assertTrue(true);
	    	 
	      }
	      else {
	    	  Assert.assertTrue(false);
	      }
	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Completed")).click();
	      int count2= page.locator(listLocator).count();
	      if(count2==1) {
	    	  Assert.assertTrue(true);
	    	 
	      }
	      else {
	    	  Assert.assertTrue(false);
	      }
	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("All")).click();
	      int count3= page.locator(listLocator).count();
	      if(count3==3) {
	    	  Assert.assertTrue(true);
	    	 
	      }
	      else {
	    	  Assert.assertTrue(false);
	      }
	}

}
