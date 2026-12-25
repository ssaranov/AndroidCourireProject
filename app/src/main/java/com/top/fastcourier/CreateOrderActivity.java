package com.top.fastcourier;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateOrderActivity extends AppCompatActivity{
    private EditText etClientName, etClientPhone, etAddress, etPrice;
    private RadioButton rbCash;
    private Button btnSaveOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_order);

        if(getSupportActionBar() != null)
        {
            getSupportActionBar().setTitle("Новый заказ");
        }
        etClientName = findViewById(R.id.etClientName);
        etClientPhone = findViewById(R.id.etClientPhone);
        etAddress = findViewById(R.id.etAddress);
        etPrice = findViewById(R.id.etPrice);
        rbCash = findViewById(R.id.rbCash);
        btnSaveOrder = findViewById(R.id.btnSaveOrder);

        btnSaveOrder.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                saveAndReturn();
            }
        });
    }

    private void saveAndReturn(){
        String name = etClientName.getText().toString().trim();
        String phone = etClientPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();

        if(name.isEmpty() || phone.isEmpty() || address.isEmpty() || priceStr.isEmpty()){
            Toast.makeText(this,"Заполните все поля!", Toast.LENGTH_SHORT).show();
            return;
        }
        double price;
        try {
            price = Double.parseDouble(priceStr);
            if (price <= 0) {
                Toast.makeText(this, "Стоимость должна быть больше 0!", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Введите корректное число в стоимости!", Toast.LENGTH_SHORT).show();
            return;
        }
        String paymentType = rbCash.isChecked() ? "Наличные" : "Карта";

        Intent resultIntent = new Intent();
        resultIntent.putExtra("CLIENT_NAME", name);
        resultIntent.putExtra("PHONE", phone);
        resultIntent.putExtra("ADDRESS", address);
        resultIntent.putExtra("PRICE", price);
        resultIntent.putExtra("PAYMENT", paymentType);

        setResult(RESULT_OK,resultIntent);
        finish();


    }
}
