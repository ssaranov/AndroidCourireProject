package com.top.fastcourier;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvStats;
    private Button btnOpenCreateOrder;

    // Компоненты списка заказов (RecyclerView)
    private RecyclerView rvOrders;
    private OrderAdapter adapter;
    private List<Order> ordersList = new ArrayList<>();

    // Счетчики смены
    private int ordersCount = 0;
    private double totalEarnings = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Связываем элементы интерфейса
        tvStats = findViewById(R.id.tvStats);
        btnOpenCreateOrder = findViewById(R.id.btnOpenCreateOrder);

        // Инициализируем RecyclerView и Адаптер
        rvOrders = findViewById(R.id.rvOrders);
        rvOrders.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OrderAdapter(ordersList);
        rvOrders.setAdapter(adapter);

        // Клик по кнопке открытия экрана создания заказа
        btnOpenCreateOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CreateOrderActivity.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            String name = data.getStringExtra("CLIENT_NAME");
            String phone = data.getStringExtra("PHONE");
            String address = data.getStringExtra("ADDRESS");
            double price = data.getDoubleExtra("PRICE", 0.0);
            String payment = data.getStringExtra("PAYMENT");

            ordersCount++;
            totalEarnings += price;
            tvStats.setText("Заказов за смену: " + ordersCount + " | Заработано: " + totalEarnings + " руб.");

            Order newOrder = new Order(ordersCount, name, phone, address, price, payment);
            ordersList.add(0, newOrder);
            adapter.notifyItemInserted(0);
            rvOrders.scrollToPosition(0);

            Toast.makeText(this, "Заказ #" + ordersCount + " добавлен в список", Toast.LENGTH_SHORT).show();
        }
    }

    private void showEndShiftDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Завершение смены");
        builder.setMessage("Итог дня: \nВыполнено заказов: " + ordersCount
                + "\nОбщая сумма: " + totalEarnings + " руб.\n\nЗавершить смену и сбросить счетчики?");

        builder.setPositiveButton("Да, завершить", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                ordersCount = 0;
                totalEarnings = 0;
                ordersList.clear();
                adapter.notifyDataSetChanged();

                tvStats.setText("Заказов за смену: 0 | Заработано: 0 руб.");
                Toast.makeText(MainActivity.this, "Смена закрыта!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_about) {
            Toast.makeText(this, "FastCourier v1.0\nРазработано группой П311", Toast.LENGTH_LONG).show();
            return true;
        } else if (id == R.id.action_clear_history) {
            ordersList.clear();
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Список заказов очищен", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_end_shift) {
            showEndShiftDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
