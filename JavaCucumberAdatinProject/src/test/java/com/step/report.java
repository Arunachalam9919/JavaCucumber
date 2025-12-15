package com.step;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class report {
	
	public static void generateJvmReport(String jsonFile) {
		
		
		File file=new File(System.getProperty("user.dir")+"\\target");
		
		Configuration configuration=new Configuration(file, "cucumber");
		
		configuration.addClassifications("os", "WIN11");
		configuration.addClassifications("Browser type", "Chrome");
		configuration.addClassifications("Version", "105");
		configuration.addClassifications("Sprint", "34");
		
		List<String> jsonFiles=new ArrayList<String>();
		jsonFiles.add(jsonFile);
		
		ReportBuilder builder=new ReportBuilder(jsonFiles, configuration);
		
		builder.generateReports();
		}

	}


