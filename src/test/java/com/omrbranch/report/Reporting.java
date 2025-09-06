package com.omrbranch.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;


public class Reporting {
public static void generateJvmReport(String jsonFile)
{
	String path1 = System.getProperty("user.dir");
	File file = new File(path1 +"//target");
//	Configuration config = new Configuration(file, "Facebook Project");
//	config.addClassifications("Browser Name", "Chrome");
//	config.addClassifications("Browser Version", "44");
	
//	
	List<String> jsonFiles = new ArrayList<>();
	jsonFiles.add(jsonFile);
//	ReportBuilder builder = new ReportBuilder(jsonFiles,config);
//	builder.generateReports();

	
	
	
	
	
}
}
