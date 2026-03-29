package com.example.WeatherApp.Service;

import com.example.WeatherApp.Model.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {
// the api key has a time limit till april 6th 2026 so after that you have to generate new api using new email id.
    // link:https://www.weatherapi.com
    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.forecast.api.url}")
    private String apiForecastUrl;

    private RestTemplate template = new RestTemplate();

    public String test(){
        return "good";
    }
// For fetching the whole data from api look the return type is Root
//    public Root getData(String city){
//        //http://api.weatherapi.com/v1/current.json?key=07144261a117474bb14134843262303&q=Siliguri
//        String url = apiUrl+"?key="+apiKey+"&q="+city;
//        Root response = template.getForObject(url, Root.class);
//        return response;
//    }

    // For fetching specific fields
    public WeatherResponse getData(String city){
        //http://api.weatherapi.com/v1/current.json?key=07144261a117474bb14134843262303&q=Siliguri
        String url = apiUrl+"?key="+apiKey+"&q="+city;
        Root response = template.getForObject(url, Root.class);
        WeatherResponse weatherResponse = new WeatherResponse();
        weatherResponse.setCity(response.location.getName());
        weatherResponse.setRegion(response.location.getRegion());
        weatherResponse.setCountry(response.location.getCountry());
        String text = response.current.getCondition().getText();
        weatherResponse.setCondition(text);
        weatherResponse.setTemperature(response.current.getTemp_c());
        return weatherResponse;
    }

    public WeatherForecast getForeCast(String city, int days){
        WeatherResponse weatherResponse = getData(city);
        WeatherForecast weatherForecast = new WeatherForecast();
        weatherForecast.setWeatherResponse(weatherResponse);

// http://api.weatherapi.com/v1/forecast.json?key=07144261a117474bb14134843262303&q=London&days=3
        String url = apiForecastUrl+"?key="+apiKey+"&q="+city+"&days="+days;
        Root apiresponse = template.getForObject(url, Root.class);

        List<DayTemp> dayTemp = new ArrayList<>();
        Forecast forecast = apiresponse.getForecast();
        ArrayList<Forecastday> forecastdays = forecast.getForecastday();
        for(Forecastday day: forecastdays){
            DayTemp d = new DayTemp();
            d.setDate(day.getDate());
            d.setAvgTemp(day.getDay().avgtemp_c);
            d.setMaxTemp(day.getDay().maxtemp_c);
            d.setMinTemp(day.getDay().mintemp_c);
            dayTemp.add(d);
        }

        weatherForecast.setDayTemp(dayTemp);
        return weatherForecast;
    }

}
