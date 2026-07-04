<?php
include "config.php"; 

$npm = $_POST['npm'];
$id_mk = $_POST['id_mk']; // HARUS SAMA DENGAN @Field("id_mk")
$semester = 6; 

// Pastikan nama kolom di tabel 'krs' Anda memang 'matkul'
$query = "INSERT INTO krs (npm, matkul, semester) VALUES ('$npm', '$id_mk', '$semester')";

if(mysqli_query($conn, $query)){
    echo json_encode(["status" => "success"]);
} else {
    echo json_encode(["status" => "error", "message" => mysqli_error($conn)]);
}
?>