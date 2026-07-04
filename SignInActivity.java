package id.budiluhur.belajarappsclientserver;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class SignInActivity extends AsyncTask<String, Void, String> {
    private Context context;
    private TextView statusField;
    private EditText etNama, etJamMulai, etJamSelesai;
    private Spinner spSpesialis, spPendidikan, spHari;
    private int flag;

    public SignInActivity(Context context, TextView statusField, EditText etNama, Spinner spSpesialis, Spinner spPendidikan, Spinner spHari, EditText etJamMulai, EditText etJamSelesai, int flag) {
        this.context = context;
        this.statusField = statusField;
        this.etNama = etNama;
        this.spSpesialis = spSpesialis;
        this.spPendidikan = spPendidikan;
        this.spHari = spHari;
        this.etJamMulai = etJamMulai;
        this.etJamSelesai = etJamSelesai;
        this.flag = flag;
    }

    @Override
    protected void onPreExecute() {
        if (statusField != null) statusField.setText("Menghubungkan ke RSKD Medika...");
    }

    @Override
    protected String doInBackground(String... params) {
        HttpURLConnection conn = null;
        try {
            String server_url = "http://192.168.223.205/";
            String link = "";

            if (params == null || params.length == 0) return "Data input kosong";

            if (flag == 2 || flag == 3) {
                if (params.length < 7) return "Data tidak lengkap";
                String file = (flag == 2) ? "simpan.php" : "ubah.php";
                link = server_url + file + "?nip=" + URLEncoder.encode(params[0], "UTF-8")
                        + "&nama_dokter=" + URLEncoder.encode(params[1], "UTF-8")
                        + "&spesialis=" + URLEncoder.encode(params[2], "UTF-8")
                        + "&pendidikan=" + URLEncoder.encode(params[3], "UTF-8")
                        + "&hari_praktek=" + URLEncoder.encode(params[4], "UTF-8")
                        + "&jam_mulai=" + URLEncoder.encode(params[5], "UTF-8")
                        + "&jam_selesai=" + URLEncoder.encode(params[6], "UTF-8");
            } else if (flag == 0 || flag == 4) {
                String file = (flag == 0) ? "tampil.php" : "hapus.php";
                link = server_url + file + "?nip=" + URLEncoder.encode(params[0], "UTF-8");
            } else if (flag == 5) { // CARI
                if (params.length < 2) return "Nama/Spesialis belum diisi";
                link = server_url + "cari.php?nama=" + URLEncoder.encode(params[0], "UTF-8")
                        + "&spesialis=" + URLEncoder.encode(params[1], "UTF-8");
            }

            Log.d("RSKD_NET", "Request: " + link);
            URL url = new URL(link);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Connection", "close");
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(10000);

            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                reader.close();
                return sb.toString().trim();
            } else {
                return "Server Error (" + responseCode + ")";
            }
        } catch (Exception e) {
            Log.e("RSKD_NET", "Error: " + e.getMessage());
            return "Gagal Terhubung: " + e.getMessage();
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    @Override
    protected void onPostExecute(String result) {
        String finalResult = (result == null || result.trim().isEmpty()) ? 
                "Gagal: Server mengirim respon kosong." : result;

        if (statusField != null) statusField.setText(finalResult);
        
        if (flag == 0 && result != null && result.contains("|")) {
            try {
                String[] d = result.split("\\|");
                if (d.length >= 6) {
                    if (etNama != null) etNama.setText(d[0]);
                    if (spSpesialis != null) aturSpinner(spSpesialis, d[1]);
                    if (spPendidikan != null) aturSpinner(spPendidikan, d[2]);
                    if (spHari != null) aturSpinner(spHari, d[3]);
                    if (etJamMulai != null) etJamMulai.setText(d[4]);
                    if (etJamSelesai != null) etJamSelesai.setText(d[5]);
                    Toast.makeText(context, "Data berhasil dimuat", Toast.LENGTH_SHORT).show();
                    return;
                }
            } catch (Exception e) {
                Log.e("RSKD_UI", "Parsing Error: " + e.getMessage());
            }
        }
        
        if (context != null) {
            Toast.makeText(context, finalResult, Toast.LENGTH_SHORT).show();
        }
    }

    private void aturSpinner(Spinner s, String val) {
        if (s == null || val == null) return;
        for (int i = 0; i < s.getCount(); i++) {
            if (s.getItemAtPosition(i).toString().equalsIgnoreCase(val.trim())) {
                s.setSelection(i); break;
            }
        }
    }
}
