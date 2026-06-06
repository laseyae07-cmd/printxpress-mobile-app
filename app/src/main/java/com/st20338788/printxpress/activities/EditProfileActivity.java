package com.st20338788.printxpress.activities;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.st20338788.printxpress.R;
import com.st20338788.printxpress.database.DatabaseHelper;
import com.st20338788.printxpress.models.User;
import com.st20338788.printxpress.utils.SessionManager;

public class EditProfileActivity extends Activity {
    private EditText edtName, edtEmail, edtPhone;
    private DatabaseHelper db;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);
        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPhone = findViewById(R.id.edtPhone);
        Button btnSave = findViewById(R.id.btnSaveProfile);

        User user = db.getUser(session.getUserId());
        if (user != null) {
            edtName.setText(user.getName());
            edtEmail.setText(user.getEmail());
            edtPhone.setText(user.getPhone());
            edtEmail.setEnabled(false);
        }

        btnSave.setOnClickListener(v -> {
            boolean updated = db.updateUser(session.getUserId(), edtName.getText().toString(), edtPhone.getText().toString());
            Toast.makeText(this, updated ? "Profile updated" : "Update failed", Toast.LENGTH_SHORT).show();
            if (updated) finish();
        });
    }
}
