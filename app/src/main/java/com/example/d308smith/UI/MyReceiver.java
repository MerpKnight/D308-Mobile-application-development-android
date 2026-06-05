package com.example.d308smith.UI;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String message = intent.getStringExtra("key");

        Toast.makeText(context, message, Toast.LENGTH_LONG).show();
    }
}