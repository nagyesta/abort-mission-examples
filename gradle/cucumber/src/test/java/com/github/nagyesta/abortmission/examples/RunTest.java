package com.github.nagyesta.abortmission.examples;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.OBJECT_FACTORY_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

// HINT: AbortMissionHook is picked up automatically as it is in the same package
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/weather-repository.feature")
// HINT: Add plugin for reporting
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "com.github.nagyesta.abortmission.booster.cucumber.AbortMissionPlugin")
@ConfigurationParameter(key = OBJECT_FACTORY_PROPERTY_NAME, value = "io.cucumber.picocontainer.PicoFactory")
public class RunTest {

}
