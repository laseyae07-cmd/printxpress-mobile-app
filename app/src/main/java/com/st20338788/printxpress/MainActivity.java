package com.st20338788.printxpress;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import com.st20338788.printxpress.activities.HomeActivity;
import com.st20338788.printxpress.activities.LoginActivity;
import com.st20338788.printxpress.utils.SessionManager;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager sessionManager = new SessionManager(this);
        if (sessionManager.isLoggedIn()) {
            startActivity(new Intent(this, HomeActivity.class));
        } else {
            startActivity(new Intent(this, LoginActivity.class));
        }
        finish();
    }
}
