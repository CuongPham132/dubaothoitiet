package com.cuong.baithuchanh2bai3;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class WeatherActivity extends AppCompatActivity {

    TextView textCity, textTemp, textHumidity, textStatus;
    ImageView imageWeather;

    private final String API_KEY = "22e88c0a05e2f7ca2f75107fc4f9049a";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        textCity = findViewById(R.id.textCity);
        textTemp = findViewById(R.id.textTemp);
        textHumidity = findViewById(R.id.textHumidity);
        textStatus = findViewById(R.id.textStatus);
        imageWeather = findViewById(R.id.imageWeather);

        String city = getIntent().getStringExtra("city_name");
        textCity.setText(city);

        fetchWeather(city);
    }

    private void fetchWeather(String city){
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&units=metric&appid=" + API_KEY;

        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url(url).build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if(response.isSuccessful()){
                    String jsonData = response.body().string();
                    try{
                        JSONObject obj = new JSONObject(jsonData);
                        JSONObject main = obj.getJSONObject("main");
                        double temp = main.getDouble("temp");
                        int humidity = main.getInt("humidity");

                        JSONObject weatherObj = obj.getJSONArray("weather").getJSONObject(0);
                        String status = weatherObj.getString("main");
                        String iconCode = weatherObj.getString("icon");

                        runOnUiThread(() -> {
                            textTemp.setText(temp + "°C");
                            textHumidity.setText(humidity + "%");
                            textStatus.setText(status);

                            String iconUrl = "http://openweathermap.org/img/wn/" + iconCode + "@2x.png";
                            Glide.with(WeatherActivity.this)
                                    .load(iconUrl)
                                    .into(imageWeather);
                        });

                    } catch (Exception e){
                        e.printStackTrace();
                    }
                }
            }
        });
    }
}
