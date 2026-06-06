package com.st20338788.printxpress.activities;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.st20338788.printxpress.R;
import com.st20338788.printxpress.database.DatabaseHelper;
import com.st20338788.printxpress.models.Product;
import com.st20338788.printxpress.utils.SessionManager;

public class ProductDetailActivity extends Activity {
    private Product product;
    private EditText edtQuantity, edtCustomText, edtAddress;
    private Spinner spnPaperType, spnSize, spnDelivery;
    private DatabaseHelper db;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);
        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        int productId = getIntent().getIntExtra("product_id", -1);
        product = db.getProductById(productId);

        TextView txtName = findViewById(R.id.txtProductName);
        TextView txtDescription = findViewById(R.id.txtProductDescription);
        TextView txtPrice = findViewById(R.id.txtProductPrice);
        edtQuantity = findViewById(R.id.edtQuantity);
        edtCustomText = findViewById(R.id.edtCustomText);
        edtAddress = findViewById(R.id.edtAddress);
        spnPaperType = findViewById(R.id.spnPaperType);
        spnSize = findViewById(R.id.spnSize);
        spnDelivery = findViewById(R.id.spnDelivery);
        Button btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        if (product != null) {
            txtName.setText(product.getName());
            txtDescription.setText(product.getDescription());
            txtPrice.setText("Base price: LKR " + product.getBasePrice());
        }

        btnPlaceOrder.setOnClickListener(v -> placeOrder());
    }

    private void placeOrder() {
        String qtyText = edtQuantity.getText().toString().trim();
        if (qtyText.isEmpty()) {
            Toast.makeText(this, "Please enter quantity", Toast.LENGTH_SHORT).show();
            return;
        }
        int quantity = Integer.parseInt(qtyText);
        if (quantity <= 0) {
            Toast.makeText(this, "Quantity must be greater than zero", Toast.LENGTH_SHORT).show();
            return;
        }
        double total = product.getBasePrice() * quantity;
        boolean success = db.placeOrder(
                session.getUserId(),
                product.getId(),
                quantity,
                spnPaperType.getSelectedItem().toString(),
                spnSize.getSelectedItem().toString(),
                edtCustomText.getText().toString(),
                spnDelivery.getSelectedItem().toString(),
                edtAddress.getText().toString(),
                total
        );
        Toast.makeText(this, success ? "Order placed successfully" : "Order failed", Toast.LENGTH_SHORT).show();
        if (success) finish();
    }
}
