package id.budiluhur.belajarappsclientserver;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerjanjianActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perjanjian);

        Button btnBuat = findViewById(R.id.btnBuatPerjanjian);
        btnBuat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(PerjanjianActivity.this, "Fitur Perjanjian sedang dalam pengembangan sistem antrian", Toast.LENGTH_LONG).show();
            }
        });
    }
}
