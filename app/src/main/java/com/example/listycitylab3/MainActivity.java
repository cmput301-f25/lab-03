package com.example.listycitylab3;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Arrays;

// implemented AddCityDialogListener so that we can add the new city into our dataList
public class MainActivity extends AppCompatActivity implements AddCityFragment.AddCityDialogListener{

    // changed type of dataList and cityAdapter.
    private ArrayList<City> dataList;
    private ListView cityList;
    private ArrayAdapter<City> cityAdapter;

    @Override
    public void addCity(City city) {
        cityAdapter.add(city);
        cityAdapter.notifyDataSetChanged();
    }

    // implement the new editCity() method
    public void editCity(City oldCity, City editedCity) {
        int index = dataList.indexOf(oldCity);
        if (index != -1) {
            dataList.set(index, editedCity);
            cityAdapter.notifyDataSetChanged();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // create two lists of strings, one for the name of the city and the other for the name of the province
        String[] cities = { "Edmonton", "Vancouver", "Toronto" };
        String[] provinces = { "AB", "BC", "ON" };

        // changed the type of the dataList attribute to ArrayList<City>
        dataList = new ArrayList<City>();

        // created City objects as the data according to the two lists of strings and them into dataList
        for (int i = 0; i < cities.length; i++) {
            dataList.add(new City(cities[i], provinces[i]));
        }
        cityList = findViewById(R.id.city_list);

        // changed the type of the cityAdapter attribute to our CityArrayAdapter and initialized it
        cityAdapter = new CityArrayAdapter(this, dataList);
        cityList.setAdapter(cityAdapter);

        // added an on-click listener for the button in this onCreate method
        FloatingActionButton fab = findViewById(R.id.button_add_city);
        // this parameter -> expression syntax is a lambda expression as the onClickListener
        fab.setOnClickListener(v -> {
           new AddCityFragment().show(getSupportFragmentManager(), "Add City");
        });


        // adding this so tapping a city opens the edit dialog
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            City city = dataList.get(position);
            AddCityFragment.newInstance(city)
                    .show(getSupportFragmentManager(), "Edit City");
        });
    }
}