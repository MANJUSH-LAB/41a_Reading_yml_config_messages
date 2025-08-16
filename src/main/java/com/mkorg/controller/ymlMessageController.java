package com.mkorg.controller;

import java.applet.AppletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mkorg.constants.AppConstants;
import com.mkorg.props.DemoConfigProps;

@RestController
public class ymlMessageController {

	@Autowired
	private DemoConfigProps configProps;

	@GetMapping(value = "/welcome")
	public String welcome() {
		return "welcome.....!";

	}

	@GetMapping(value = "/goodmorning")
	public String goodMorningMsg() {
		return configProps.getProperties().get("goodMorningMsg");

	}
	
	@GetMapping(value = "/thankyou")
	public String thankMsg() {
		return configProps.getProperties().get("thankMsg");

	}
	
	@GetMapping(value = "/happy")
	public String happyMsg() {
		return configProps.getProperties().get(AppConstants.HAPPY_MSG);

	}
	
	
	@GetMapping(value = "/alert")
	public String alertMsg() {
		return configProps.getProperties().get(AppConstants.ALERT_MSG);

	}
	

}
