<?php

include "config.php";

$npm=$_GET['npm'];

$query=mysqli_query($conn,"SELECT id,npm,nama,prodi,semester
FROM mahasiswa
WHERE npm='$npm'");

$data=mysqli_fetch_assoc($query);

echo json_encode($data);

?>