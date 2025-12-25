package com.example.tamrindatabaseromm;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {



    private static final String TAG = "RoomDemo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AppDatabase db = AppDatabase.getDatabase(this);
        UserDao userDao = db.userDao();

        new Thread(() -> {
            User newUser = new User("علی", "محمدی");
            userDao.insert(newUser);

            userDao.getAllUsers().forEach(user ->
                    Log.d(TAG, "ID: " + user.id + ", Name: " + user.firstName + " " + user.lastName)
            );
        }).start();
    }
}