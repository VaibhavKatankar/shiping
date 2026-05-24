package com.example.jdk;

import android.content.Context;
import android.widget.Toast;

public class JdkModule {
    public static void showMessage(Context context) {
        Toast.makeText(context, "Hello from JDK Module!", Toast.LENGTH_SHORT).show();
    }
}
