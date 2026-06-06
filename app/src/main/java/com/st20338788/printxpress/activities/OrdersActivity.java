package com.st20338788.printxpress.activities;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import com.st20338788.printxpress.R;
import com.st20338788.printxpress.adapters.OrderAdapter;
import com.st20338788.printxpress.database.DatabaseHelper;
import com.st20338788.printxpress.models.Order;
import com.st20338788.printxpress.utils.SessionManager;

import java.util.ArrayList;

public class OrdersActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);
        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);

        TextView txtEmpty = findViewById(R.id.txtEmptyOrders);
        ListView listOrders = findViewById(R.id.listOrders);
        ArrayList<Order> orders = db.getOrdersByUser(session.getUserId());
        listOrders.setAdapter(new OrderAdapter(this, orders));
        txtEmpty.setText(orders.isEmpty() ? "No orders yet" : "");
    }
}
