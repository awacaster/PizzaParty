package com.example.pizzaorder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class CustomerActivity extends AppCompatActivity {

    private EditText name, phone, email, address;
    private Button submitButton, helpButton;
    private TextView receipt;
    private ArrayList<String> toppings;
    private String size;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer);

        name = findViewById(R.id.name);
        phone = findViewById(R.id.phone);
        email = findViewById(R.id.email);
        address = findViewById(R.id.address);
        submitButton = findViewById(R.id.submitButton);
        helpButton = findViewById(R.id.helpButton);
        receipt = findViewById(R.id.receipt);

        toppings = getIntent().getStringArrayListExtra("toppings");
        size = getIntent().getStringExtra("size");

        submitButton.setOnClickListener(v -> {
            PizzaOrder order = new PizzaOrder(
                    name.getText().toString(),
                    phone.getText().toString(),
                    email.getText().toString(),
                    address.getText().toString(),
                    size,
                    toppings
            );
            receipt.setText(order.getSummary());
        });

        helpButton.setOnClickListener(v -> {
            Intent intent = new Intent(CustomerActivity.this, HelpActivity.class);
            startActivity(intent);
        });
    }
}
