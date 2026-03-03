package com.example.travelcompanionapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button convertButton;
    Button tempButton;
    Button currenciesButton;
    Button fuelButton;
    Spinner sourceSpinner;
    Spinner destinationSpinner;
    EditText inputNumber;
    TextView outputValue;
    float[] conversion_rate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        convertButton = findViewById(R.id.convert);

        /*
        tempButton = findViewById(R.id.tempButton);
        fuelButton = findViewById(R.id.fuelButton);
        currenciesButton = findViewById(R.id.currenciesButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick (View v){
               Toast.makeText(MainActivity.this,"Hello first app", Toast.LENGTH_SHORT).show();
            }
        });
         */

        //get the strings from the array in values
        String[] rateStrings = getResources().getStringArray(R.array.conversion_rates);

        //create a new array the same length as the array in values, and store the conversion rates as floats
        conversion_rate = new float[rateStrings.length];

        //iterate through every item in the array and store the float conversion rate
        for (int i = 0; i < rateStrings.length; i++) {
            conversion_rate[i] = Float.parseFloat(rateStrings[i]);
        }

        //find the source currency spinner
        sourceSpinner = findViewById(R.id.sourceSpinner);

        //create an arrary adapter to assign the value of the currencies array to the spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,R.array.conversion_array,android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //assign the array adapter to the spinner
        sourceSpinner.setAdapter(adapter);

        //apply the same array adapter to the destination spinner
        destinationSpinner = findViewById(R.id.destinationSpinner);
        destinationSpinner.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //find and store the input and output fields
        inputNumber = findViewById(R.id.inputNumber);
        outputValue = findViewById(R.id.outputValue);
    }

    public void calculate(View v){
        //assign the value of the output to the string value of the currency conversion between the source and destination spinner
        outputValue.setText(String.valueOf(
                convertValues(
                        sourceSpinner.getSelectedItemPosition(),
                        destinationSpinner.getSelectedItemPosition(),
                        Float.parseFloat(inputNumber.getText().toString())
                )
        ));
        //Toast.makeText(MainActivity.this,inputNumber.getText(), Toast.LENGTH_SHORT).show();
    }

    public float convertValues(int sourceValue, int destinationValue, float value) //the index of the currency is used in its array for the conversion
    {
        String destination = destinationSpinner.getSelectedItem().toString();
        if (destination.equals("Celsius")||destination.equals("Fahrenheit")||destination.equals("Kelvin"))
            return (convertTemperatures(sourceSpinner.getSelectedItem().toString(),destinationSpinner.getSelectedItem().toString(),value));


        value = value / conversion_rate[sourceValue]; //convert all currencies to USD first
        value = value * conversion_rate[destinationValue]; //convert to target currency
        return(value); //return the value of the conversion
    }

    public float convertTemperatures(String source, String destination, float value)
    {
        //convert everything to celsius first
        if(source.equals("Fahrenheit")){
            value = (value - 32)/1.8f;
        }
        else if(source.equals("Kelvin")){
            value = (value - 273.15f);
        }

        switch (destination) {
            case "Celsius":
                return value;
            case "Fahrenheit":
                return (value * 1.8f) + 32;
            case "Kelvin":
                return value + 273.15f;
        }
        return value;
    }

    /*public void swapConversion(View v)
    {
        tempButton.setEnabled(true);
        currenciesButton.setEnabled(true);
        fuelButton.setEnabled(true);
        v.setEnabled(false);
    }*/
}