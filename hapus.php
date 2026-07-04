<?php
include 'koneksi.php';
$nip = $_GET['nip'];
$query = "DELETE FROM dokter WHERE nip='$nip'";
if (mysqli_query($con, $query)) {
    echo "Data Dokter Berhasil Dihapus";
} else {
    echo "Gagal Hapus: " . mysqli_error($con);
}
?>