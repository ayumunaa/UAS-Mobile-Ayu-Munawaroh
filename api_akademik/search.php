<?php
include "config.php";

$judul = $_GET['judul']; // Sesuai dengan @Query("judul") di Android

$query = mysqli_query($conn, "SELECT * FROM informasi WHERE judul LIKE '%$judul%'");

$data = [];
while($row = mysqli_fetch_assoc($query)){
    $data[] = $row;
}

echo json_encode($data);
?>