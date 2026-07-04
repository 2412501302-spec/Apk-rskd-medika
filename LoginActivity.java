package id.budiluhur.belajarappsclientserver;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private EditText etNik, etTglLahir;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etNik = findViewById(R.id.etNikLogin);
        etTglLahir = findViewById(R.id.etTglLahir);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nik = etNik.getText().toString().trim();
                String tgl = etTglLahir.getText().toString().trim();

                if (nik.isEmpty() || tgl.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "NIK dan Tanggal Lahir harus diisi", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }
}
