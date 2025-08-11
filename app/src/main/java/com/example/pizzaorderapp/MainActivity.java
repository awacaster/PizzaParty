package com.example.pizzaorder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RadioGroup sizeGroup;
    private CheckBox pepperoni, chicken, mushroom, greenPepper, olive, extraCheese;
    private Button nextButton, helpButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sizeGroup = findViewById(R.id.sizeGroup);
        pepperoni = findViewById(R.id.pepperoni);
        chicken = findViewById(R.id.chicken);
        mushroom = findViewById(R.id.mushroom);
        greenPepper = findViewById(R.id.greenPepper);
        olive = findViewById(R.id.olive);
        extraCheese = findViewById(R.id.extraCheese);
        nextButton = findViewById(R.id.nextButton);
        helpButton = findViewById(R.id.helpButton);

        nextButton.setOnClickListener(v -> {
            ArrayList<String> toppings = new ArrayList<>();
            if (pepperoni.isChecked()) toppings.add("Pepperoni");
            if (chicken.isChecked()) toppings.add("Chicken");
            if (mushroom.isChecked()) toppings.add("Mushroom");
            if (greenPepper.isChecked()) toppings.add("Green Pepper");
            if (olive.isChecked()) toppings.add("Olive");
            if (extraCheese.isChecked()) toppings.add("Extra Cheese");

            int selectedSizeId = sizeGroup.getCheckedRadioButtonId();
            RadioButton selectedSize = findViewById(selectedSizeId);
            String size = selectedSize.getText().toString();

            Intent intent = new Intent(MainActivity.this, CustomerActivity.class);
            intent.putStringArrayListExtra("toppings", toppings);
            intent.putExtra("size", size);
            startActivity(intent);
        });

        helpButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HelpActivity.class);
            startActivity(intent);
        });
    }
}
