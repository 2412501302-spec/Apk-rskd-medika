<?php
// Gunakan 127.0.0.1:8111 karena MySQL Anda di port 8111
$con = mysqli_connect("127.0.0.1:8111", "root", "", "db_dokter");
if (!$con) {
    die("Koneksi Gagal: " . mysqli_connect_error());
}
?>