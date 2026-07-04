<?php
include 'koneksi.php';

$nip = $_GET['nip'];
$nama = $_GET['nama_dokter'];
$spesialis = $_GET['spesialis'];
$pendidikan = $_GET['pendidikan'];
$hari = $_GET['hari_praktek'];
$mulai = $_GET['jam_mulai'];
$selesai = $_GET['jam_selesai'];

$query = "UPDATE dokter SET nama_dokter='$nama', spesialis='$spesialis', pendidikan='$pendidikan',
          hari_praktek='$hari', jam_mulai='$mulai', jam_selesai='$selesai' WHERE nip='$nip'";

if (mysqli_query($con, $query)) {
    echo "Data Dokter Berhasil Diubah";
} else {
    echo "Gagal Ubah: " . mysqli_error($con);
}
?>