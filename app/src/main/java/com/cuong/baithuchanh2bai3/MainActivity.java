package com.cuong.baithuchanh2bai3;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText editTextCity;
    Button buttonViewWeather;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCity = findViewById(R.id.editTextCity);
        buttonViewWeather = findViewById(R.id.buttonViewWeather);

        buttonViewWeather.setOnClickListener(v -> {
            String city = editTextCity.getText().toString().trim();
            if (!city.isEmpty()) {
                Intent intent = new Intent(MainActivity.this, WeatherActivity.class);
                intent.putExtra("city_name", city);
                startActivity(intent);
            } else {
                editTextCity.setError("Nhập tên thành phố");
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_about) {
            new AlertDialog.Builder(this)
                    .setTitle("Giới thiệu MyWeather")
                    .setMessage("Ứng dụng hiển thị thời tiết hiện tại của thành phố bạn chọn.\nDữ liệu lấy từ OpenWeatherMap API.")
                    .setPositiveButton("OK", null)
                    .show();
        }
        return super.onOptionsItemSelected(item);
    }
}
