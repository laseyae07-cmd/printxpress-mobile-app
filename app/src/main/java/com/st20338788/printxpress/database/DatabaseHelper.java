package com.st20338788.printxpress.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.st20338788.printxpress.models.Order;
import com.st20338788.printxpress.models.Product;
import com.st20338788.printxpress.models.User;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "printxpress.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (user_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT UNIQUE, phone TEXT UNIQUE, password TEXT)");
        db.execSQL("CREATE TABLE products (product_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, category TEXT, description TEXT, base_price REAL)");
        db.execSQL("CREATE TABLE orders (order_id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER, product_id INTEGER, quantity INTEGER, paper_type TEXT, size TEXT, custom_text TEXT, delivery_option TEXT, delivery_address TEXT, status TEXT, total_amount REAL)");
        seedProducts(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS orders");
        db.execSQL("DROP TABLE IF EXISTS products");
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    private void seedProducts(SQLiteDatabase db) {
        addProduct(db, "Business Cards", "Stationery", "Premium business card printing for professional branding.", 1500);
        addProduct(db, "Flyers", "Marketing", "Full color flyer printing for promotions and events.", 2500);
        addProduct(db, "Banners", "Large Format", "Custom banners for shops, campaigns, and events.", 4500);
        addProduct(db, "Posters", "Marketing", "High quality poster printing in different sizes.", 1800);
        addProduct(db, "Stickers", "Custom Prints", "Custom sticker printing for branding and packaging.", 1200);
    }

    private void addProduct(SQLiteDatabase db, String name, String category, String description, double price) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("category", category);
        values.put("description", description);
        values.put("base_price", price);
        db.insert("products", null, values);
    }

    public boolean registerUser(String name, String email, String phone, String password) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("phone", phone);
        values.put("password", password);
        long result = db.insert("users", null, values);
        return result != -1;
    }

    public int loginUser(String email, String password) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT user_id FROM users WHERE email=? AND password=?", new String[]{email, password});
        int userId = -1;
        if (cursor.moveToFirst()) {
            userId = cursor.getInt(0);
        }
        cursor.close();
        return userId;
    }

    public User getUser(int userId) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT user_id, name, email, phone FROM users WHERE user_id=?", new String[]{String.valueOf(userId)});
        User user = null;
        if (cursor.moveToFirst()) {
            user = new User(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3));
        }
        cursor.close();
        return user;
    }

    public boolean updateUser(int userId, String name, String phone) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("phone", phone);
        return db.update("users", values, "user_id=?", new String[]{String.valueOf(userId)}) > 0;
    }

    public ArrayList<Product> getProducts() {
        ArrayList<Product> products = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT product_id, name, category, description, base_price FROM products", null);
        while (cursor.moveToNext()) {
            products.add(new Product(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getDouble(4)));
        }
        cursor.close();
        return products;
    }

    public Product getProductById(int productId) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT product_id, name, category, description, base_price FROM products WHERE product_id=?", new String[]{String.valueOf(productId)});
        Product product = null;
        if (cursor.moveToFirst()) {
            product = new Product(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getDouble(4));
        }
        cursor.close();
        return product;
    }

    public boolean placeOrder(int userId, int productId, int quantity, String paperType, String size, String customText, String deliveryOption, String address, double totalAmount) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("product_id", productId);
        values.put("quantity", quantity);
        values.put("paper_type", paperType);
        values.put("size", size);
        values.put("custom_text", customText);
        values.put("delivery_option", deliveryOption);
        values.put("delivery_address", address);
        values.put("status", "Pending");
        values.put("total_amount", totalAmount);
        long result = db.insert("orders", null, values);
        return result != -1;
    }

    public ArrayList<Order> getOrdersByUser(int userId) {
        ArrayList<Order> orders = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT o.order_id, p.name, o.quantity, o.size, o.paper_type, o.delivery_option, o.status, o.total_amount FROM orders o INNER JOIN products p ON o.product_id=p.product_id WHERE o.user_id=? ORDER BY o.order_id DESC", new String[]{String.valueOf(userId)});
        while (cursor.moveToNext()) {
            orders.add(new Order(cursor.getInt(0), cursor.getString(1), cursor.getInt(2), cursor.getString(3), cursor.getString(4), cursor.getString(5), cursor.getString(6), cursor.getDouble(7)));
        }
        cursor.close();
        return orders;
    }
}
