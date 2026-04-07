package com.example.etudiantsapi;

import org.junit.platform.suite.api.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = "cucumber.glue", value = "com.example.etudiantsapi.steps")
public class CucumberRunnerTest {}
