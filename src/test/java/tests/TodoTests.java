package tests;

import org.testng.annotations.Test;

import base.TodoBaseTest;
import pages.TodoHomePage;

public class TodoTests extends TodoBaseTest{
	
	
	@Test (priority = 1)
	public void clickReactLink() {
		TodoHomePage homepage = new TodoHomePage(page);
		homepage.clickReactLink();
		
	}
	
	@Test (priority = 2)
	public void addTask() {
		TodoHomePage homepage = new TodoHomePage(page);
		homepage.clickReactLink();
		homepage.addTask("Automation");
	}
	@Test(priority=3)
	public void editTask() {
		TodoHomePage homepage = new TodoHomePage(page);
		homepage.clickReactLink();
		homepage.addTask("Leran Playwright");
		homepage.editTask("Learn Playwright");
	}
	@Test(priority=4)
	public void doneTask() {
		TodoHomePage homepage = new TodoHomePage(page);
		homepage.clickReactLink();
		homepage.addTask("Sleep");
		homepage.doneTask("Sleep");
	}
	@Test(priority=5)
	public void deleteTask() {
		TodoHomePage homepage = new TodoHomePage(page);
		homepage.clickReactLink();
		homepage.addTask("Sleep");
		homepage.deleteTask("Sleep");
	}
	@Test(priority=6)
	public void countTaskInEachTab() {
		TodoHomePage homepage = new TodoHomePage(page);
		homepage.clickReactLink();
		homepage.addTask("Automation");
		homepage.addTask("Learn Playwright");
		homepage.addTask("Sleep");
		homepage.doneTask("Sleep");
		homepage.clickBtns("Active", 2);
		homepage.clickBtns("Completed", 1);
		homepage.clickBtns("All", 3);
	}
}
