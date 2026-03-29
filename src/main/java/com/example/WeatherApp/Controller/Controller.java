package com.example.WeatherApp.Controller;

import com.example.WeatherApp.Model.WeatherForecast;
import com.example.WeatherApp.Model.WeatherResponse;
import com.example.WeatherApp.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class Controller {

    @Autowired
    private WeatherService service;
 // if no use of autowired then
    // private final WeatherService service = new WeatherService();

    @GetMapping("/{city}")
    public String getWeatherData(@PathVariable String city){
        return service.test();
    }
//
//    @GetMapping("/my/{city}")
//    public Root getWeather(@PathVariable String city){
//        return service.getData(city);
//    }

    @GetMapping("/my/{city}")
    public WeatherResponse getWeather(@PathVariable String city){
        return service.getData(city);
    }

    @GetMapping("/forecast")
    public WeatherForecast getWeather(@RequestParam String city, @RequestParam int days){
        return service.getForeCast(city, days);
    }


}
