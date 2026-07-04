<?php
include 'koneksi.php';

$nip = $_GET['nip'];
$nama = $_GET['nama_dokter'];
$spesialis = $_GET['spesialis'];
$pendidikan = $_GET['pendidikan'];
$hari = $_GET['hari_praktek'];
$mulai = $_GET['jam_mulai'];
$selesai = $_GET['jam_selesai'];

$query = "INSERT INTO dokter (nip, nama_dokter, spesialis, pendidikan, hari_praktek, jam_mulai, jam_selesai)
          VALUES ('$nip', '$nama', '$spesialis', '$pendidikan', '$hari', '$mulai', '$selesai')";

if (mysqli_query($con, $query)) {
    echo "Data Berhasil Disimpan ke RSKD";
} else {
    echo "Gagal Simpan: " . mysqli_error($con);
}
?>