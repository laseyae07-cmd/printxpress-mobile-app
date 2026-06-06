package com.st20338788.printxpress.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import com.st20338788.printxpress.R;
import com.st20338788.printxpress.adapters.ProductAdapter;
import com.st20338788.printxpress.database.DatabaseHelper;
import com.st20338788.printxpress.models.User;
import com.st20338788.printxpress.utils.SessionManager;

public class HomeActivity extends Activity {
    private DatabaseHelper db;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        ListView listProducts = findViewById(R.id.listProducts);
        Button btnOrders = findViewById(R.id.btnOrders);
        Button btnProfile = findViewById(R.id.btnProfile);
        Button btnLogout = findViewById(R.id.btnLogout);

        User user = db.getUser(session.getUserId());
        if (user != null) {
            txtWelcome.setText("Welcome, " + user.getName());
        }

        listProducts.setAdapter(new ProductAdapter(this, db.getProducts()));
        listProducts.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, ProductDetailActivity.class);
            intent.putExtra("product_id", (int) id);
            startActivity(intent);
        });

        btnOrders.setOnClickListener(v -> startActivity(new Intent(this, OrdersActivity.class)));
        btnProfile.setOnClickListener(v -> startActivity(new Intent(this, EditProfileActivity.class)));
        btnLogout.setOnClickListener(v -> {
            session.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
