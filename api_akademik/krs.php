<?php
include "config.php";

$npm = $_POST['npm'];
$id_mk = $_POST['id_mk'];

// Perintah SQL untuk menyimpan/menambahkan ke database
$query = "INSERT INTO krs_mahasiswa (npm, id_mk) VALUES ('$npm', '$id_mk')";

if(mysqli_query($conn, $query)){
    echo json_encode(["status" => "success", "message" => "KRS berhasil disimpan"]);
} else {
    echo json_encode(["status" => "error", "message" => "Gagal menyimpan"]);
}
?>