package com.gorakhcodes;

import com.gorakhcodes.tool.WeatherTool;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FirstAiProjectApplicationTests {

    @Autowired
    private WeatherTool weatherTool;

    @Test
    void getWeatherTest(){
		var response = weatherTool.getWeather("Delhi India");
        System.out.println(response);
    }

}
