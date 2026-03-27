package com.crm.Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Sample implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.print("onTestStart");
			}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.print("onTestSuccess");
			}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.print("onTestFailure");
			}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.print("onTestSkipped");
			}

	@Override
	public void onStart(ITestContext context) {
		System.out.print("onStart");
			}

	@Override
	public void onFinish(ITestContext context) {
		System.out.print("onFinish");
			}


}
