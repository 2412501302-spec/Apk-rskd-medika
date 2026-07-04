<?php
include 'koneksi.php';
$nama = $_GET['nama'];
$spesialis = $_GET['spesialis'];

// Mencari dokter dengan filter nama (LIKE) dan spesialis
$query = mysqli_query($con, "SELECT * FROM dokter WHERE nama_dokter LIKE '%$nama%' AND spesialis='$spesialis'");

$hasil = "";
while($data = mysqli_fetch_array($query)){
    $hasil .= "Dr. " . $data['nama_dokter'] . " [" . $data['hari_praktek'] . " " . $data['jam_mulai'] . "-" . $data['jam_selesai'] . "]\n";
}

if($hasil != ""){
    echo "HASIL PENCARIAN:\n" . $hasil;
} else {
    echo "Jadwal tidak ditemukan untuk kriteria tersebut.";
}
?>