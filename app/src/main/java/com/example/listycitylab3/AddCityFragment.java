package com.example.listycitylab3;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

// extended the dialog fragment class
public class AddCityFragment extends DialogFragment {
    interface AddCityDialogListener {
        void addCity(City city);
        // extended listener interface to distinguish between adding and editing a city so that the fragment can call editCity() when editing
        void editCity(City oldCity, City editedCity);
    }

    // defined the AddCityDialogListener interface inside the class and then added a private AddCityDialogListener attribute named listener
    private AddCityDialogListener listener;

    // override onAttach method
    // listener provides the reusability of the fragment
    @Override
    public void onAttach(@NonNull Context context) {

        super.onAttach(context);
        if (context instanceof AddCityDialogListener) {
            listener = (AddCityDialogListener) context;
        } else {
            throw new RuntimeException(context + " must implement AddCityDialogListener");
        }
    }

    // TODO: we need to add functionality to allow editing an existing city

    // pass the city object that is clicked in the Activity into the Fragment
    // add a "newInstance" method in the Fragment, and use this method to create a new Fragment when editing a City

    // we have to take in a city and store it in the fragment's bundle object (storing data in a Bundle is similar to storing data in an Intent using key-value pairs
    static AddCityFragment newInstance(City city){
        Bundle args = new Bundle();
        args.putSerializable("city", city);
        AddCityFragment fragment = new AddCityFragment();
        fragment.setArguments(args);
        return fragment;
    }

    // override onCreateDialog method
    // we customize the dialog and bind the views
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        View view =
                LayoutInflater.from(getContext()).inflate(R.layout.fragment_add_city, null);
        EditText editCityName = view.findViewById(R.id.edit_text_city_text);
        EditText editProvinceName = view.findViewById(R.id.edit_text_province_text);
        // (for editing a city/province) access the bundle using GetArguments() and retrieve the City object there
        // need to check whether a City was passed in arguments, if yes -> editing mode, otherwise -> adding mode
        City cityToEdit = null;
        if (getArguments() != null){
            // this means i have a city to edit
            cityToEdit = (City) getArguments().getSerializable("city");
            if(cityToEdit != null){
                editCityName.setText(cityToEdit.getName());
                editProvinceName.setText(cityToEdit.getProvince());
            }
        }

        City finalCityToEdit = cityToEdit; // effectively final for lambda

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        return builder
                .setView(view)
                // modified the line below to work for both adding and editing modes
                .setTitle(cityToEdit == null ? "Add New City" : "Edit City")
                .setNegativeButton("Cancel", null)
                // modified the lines below to work for both adding and editing modes
                .setPositiveButton(cityToEdit == null ? "Add" : "Save", (dialog, which) -> {
                    String cityName = editCityName.getText().toString();
                    String provinceName = editProvinceName.getText().toString();

                    if (finalCityToEdit == null) {
                        // Adding a new city
                        listener.addCity(new City(cityName, provinceName));
                    } else {
                        // Editing existing city
                        City updated = new City(cityName, provinceName);
                        listener.editCity(finalCityToEdit, updated);
                    }
                })
                .create();
    }
}