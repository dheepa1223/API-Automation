package com.omrbranch.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions
( tags="@address",
plugin= {"pretty"},     
glue = "com.omrbranch.stepdefinition",
features = "src\\test\\resources\\Features"
) 
public class TestRunnerClass  {
	
	

   
}
