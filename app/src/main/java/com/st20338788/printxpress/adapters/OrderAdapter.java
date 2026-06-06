package com.st20338788.printxpress.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.st20338788.printxpress.R;
import com.st20338788.printxpress.models.Order;

import java.util.ArrayList;

public class OrderAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Order> orders;

    public OrderAdapter(Context context, ArrayList<Order> orders) {
        this.context = context;
        this.orders = orders;
    }

    @Override public int getCount() { return orders.size(); }
    @Override public Object getItem(int position) { return orders.get(position); }
    @Override public long getItemId(int position) { return orders.get(position).getId(); }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        }
        Order order = orders.get(position);
        ((TextView) convertView.findViewById(R.id.txtOrderTitle)).setText("Order #" + order.getId() + " - " + order.getProductName());
        ((TextView) convertView.findViewById(R.id.txtOrderDetails)).setText(order.getQuantity() + " item(s), " + order.getSize() + ", " + order.getPaperType());
        ((TextView) convertView.findViewById(R.id.txtOrderStatus)).setText(order.getStatus() + " | LKR " + order.getTotalAmount());
        return convertView;
    }
}
