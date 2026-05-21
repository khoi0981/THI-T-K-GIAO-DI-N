package com.example.tkgd;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // --- CHỌN BÀI ĐỂ KIỂM TRA TẠI ĐÂY ---
        setContentView(R.layout.activity_bai1);
        // setContentView(R.layout.activity_bai2);
        // setContentView(R.layout.activity_bai3);
        // setContentView(R.layout.activity_bai4);
        // setContentView(R.layout.activity_bai5_home);
        // ------------------------------------

        /* Comment lại phần này để tránh crash khi đổi layout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        */
    }
}