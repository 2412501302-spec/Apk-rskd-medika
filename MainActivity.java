package id.budiluhur.belajarappsclientserver;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "RSKD_DEBUG";
    private EditText etNip, etNama, etJamMulai, etJamSelesai, etCariDokter;
    private Spinner spSpesialis, spPendidikan, spHari, spCariSpesialis;
    private TextView tvHasilCari;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNip = findViewById(R.id.etNip);
        etNama = findViewById(R.id.etNama);
        etJamMulai = findViewById(R.id.etJamMulai);
        etJamSelesai = findViewById(R.id.etJamSelesai);
        etCariDokter = findViewById(R.id.etCariDokter);
        
        spSpesialis = findViewById(R.id.spSpesialis);
        spPendidikan = findViewById(R.id.spPendidikan);
        spHari = findViewById(R.id.spHari);
        spCariSpesialis = findViewById(R.id.spCariSpesialis);
        
        tvHasilCari = findViewById(R.id.tvHasilCari);
    }

    public void Simpan(View view) {
        if (validateInput()) {
            showNotify("Sedang menyimpan ke RSKD Medika...");
            executeTask(2); 
        }
    }

    public void Tampil(View view) {
        String nip = etNip.getText().toString().trim();
        if (nip.isEmpty()) {
            Toast.makeText(this, "Masukkan NIP untuk tampil data", Toast.LENGTH_SHORT).show();
        } else {
            showNotify("Mengambil data...");
            new SignInActivity(this, tvHasilCari, etNama, spSpesialis, spPendidikan, spHari, etJamMulai, etJamSelesai, 0).execute(nip);
        }
    }

    public void Ubah(View view) {
        if (validateInput()) {
            showNotify("Mengubah data dokter...");
            executeTask(3);
        }
    }

    public void Hapus(View view) {
        String nip = etNip.getText().toString().trim();
        if (!nip.isEmpty()) {
            showNotify("Menghapus data...");
            new SignInActivity(this, tvHasilCari, etNama, spSpesialis, spPendidikan, spHari, etJamMulai, etJamSelesai, 4).execute(nip);
        }
    }

    public void Cari(View view) {
        String nama = etCariDokter.getText().toString().trim();
        String spesialis = spCariSpesialis.getSelectedItem().toString();
        showNotify("Mencari jadwal " + nama + "...");
        new SignInActivity(this, tvHasilCari, etNama, spSpesialis, spPendidikan, spHari, etJamMulai, etJamSelesai, 5).execute(nama, spesialis);
    }

    private void showNotify(String msg) {
        Snackbar snackbar = Snackbar.make(findViewById(android.R.id.content), msg, Snackbar.LENGTH_LONG);
        snackbar.setBackgroundTint(getResources().getColor(android.R.color.holo_green_dark));
        snackbar.setTextColor(getResources().getColor(android.R.color.white));
        snackbar.show();
    }

    private boolean validateInput() {
        if (etNip.getText().toString().trim().isEmpty() || etNama.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "NIP dan Nama tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void executeTask(int flag) {
        String nip = etNip.getText().toString().trim();
        String nama = etNama.getText().toString().trim();
        String spesialis = spSpesialis.getSelectedItem().toString();
        String pendidikan = spPendidikan.getSelectedItem().toString();
        String hari = spHari.getSelectedItem().toString();
        String jamMulai = etJamMulai.getText().toString().trim();
        String jamSelesai = etJamSelesai.getText().toString().trim();
        
        new SignInActivity(this, tvHasilCari, etNama, spSpesialis, spPendidikan, spHari, etJamMulai, etJamSelesai, flag)
                .execute(nip, nama, spesialis, pendidikan, hari, jamMulai, jamSelesai);
    }
}
