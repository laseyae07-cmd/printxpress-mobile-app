package com.st20338788.printxpress.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.st20338788.printxpress.R;
import com.st20338788.printxpress.models.Product;

import java.util.ArrayList;

public class ProductAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Product> products;

    public ProductAdapter(Context context, ArrayList<Product> products) {
        this.context = context;
        this.products = products;
    }

    @Override public int getCount() { return products.size(); }
    @Override public Object getItem(int position) { return products.get(position); }
    @Override public long getItemId(int position) { return products.get(position).getId(); }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        }
        Product product = products.get(position);
        ((TextView) convertView.findViewById(R.id.txtProductName)).setText(product.getName());
        ((TextView) convertView.findViewById(R.id.txtProductCategory)).setText(product.getCategory());
        ((TextView) convertView.findViewById(R.id.txtProductPrice)).setText("LKR " + product.getBasePrice());
        return convertView;
    }
}
