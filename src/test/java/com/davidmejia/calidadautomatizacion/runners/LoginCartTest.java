package com.davidmejia.calidadautomatizacion.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "classpath:features",
        glue = "com.davidmejia.calidadautomatizacion.stepdefinitions",
        publish = false
)
public class LoginCartTest { }
