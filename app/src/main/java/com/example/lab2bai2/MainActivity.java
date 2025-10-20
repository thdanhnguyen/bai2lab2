package com.example.lab2bai2;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.GridLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final GridLayout gridLayout = findViewById(R.id.gridLayout);
        final int size = 5;

        gridLayout.setRowCount(size);
        gridLayout.setColumnCount(size);
        gridLayout.setUseDefaultMargins(false);
        gridLayout.setAlignmentMode(GridLayout.ALIGN_BOUNDS);

        gridLayout.post(new Runnable() {
            @Override
            public void run() {
                int totalW = gridLayout.getWidth();
                int totalH = gridLayout.getHeight();
                if (totalW == 0 || totalH == 0) return;

                int cell = Math.min(totalW / size, totalH / size);
                gridLayout.removeAllViews();

                for (int row = 0; row < size; row++) {
                    for (int col = 0; col < size; col++) {
                        Button btn = new Button(MainActivity.this);
                        btn.setText("");

                        GridLayout.Spec rowSpec = GridLayout.spec(row);
                        GridLayout.Spec colSpec = GridLayout.spec(col);
                        GridLayout.LayoutParams params = new GridLayout.LayoutParams(rowSpec, colSpec);

                        params.width = cell;
                        params.height = cell;
                        params.setMargins(0, 0, 0, 0);

                        btn.setLayoutParams(params);
                        gridLayout.addView(btn);
                    }
                }

                int usedW = cell * size;
                int usedH = cell * size;
                int padLeft = Math.max((totalW - usedW) / 2, 0);
                int padTop = Math.max((totalH - usedH) / 2, 0);
                gridLayout.setPadding(padLeft, padTop, padLeft, padTop);
            }
        });
    }
}
