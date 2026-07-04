<?php
include 'koneksi.php';
$nip = $_GET['nip'];
$query = mysqli_query($con, "SELECT * FROM dokter WHERE nip='$nip'");
$data = mysqli_fetch_array($query);
if($data){
    // Format output dengan pipa | agar bisa diparse oleh Android
    echo $data['nama_dokter']."|".$data['spesialis']."|".$data['pendidikan']."|".$data['hari_praktek']."|".$data['jam_mulai']."|".$data['jam_selesai'];
} else {
    echo "Data Tidak Ditemukan";
}
?>