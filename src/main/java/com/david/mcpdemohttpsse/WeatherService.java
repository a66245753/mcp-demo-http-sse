package com.david.mcpdemohttpsse;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class WeatherService {

    @Tool(name = "weather_query", description = "根据位置，返回该位置的天气信息")
    public String weatherQuery(@ToolParam(description = "位置", required = true) String location) {
        // 天气、温度 随机生成
        int temperature = ThreadLocalRandom.current().nextInt(10, 40);
        String[] weathers = {"晴", "多云", "阴", "小雨", "中雨", "大雨", "雨夹雪", "大雪"};
        String weatherText = weathers[ThreadLocalRandom.current().nextInt(weathers.length)];
        return "location=%s,temperature=%d°C,weatherText=%s".formatted(location, temperature, weatherText);
    }
}
