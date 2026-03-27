package com.crm.Listeners;

import org.testng.annotations.Test;

import com.google.common.annotations.VisibleForTesting;

public class TestCaseWithScreenShot {
@Test(priority = 0)
	public void main1() {
	System.out.println("Iam main1");
	}
@Test
public void main2() {
	System.out.println("Iam main2");
}
@Test(priority = 2, dependsOnMethods = "main2")
public void main3() {
	System.out.println("Iam main3");
}

}
