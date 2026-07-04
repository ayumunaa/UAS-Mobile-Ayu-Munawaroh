<?php

include "config.php";

$keyword=$_GET['keyword'];

$query=mysqli_query($conn,"
SELECT *
FROM informasi
WHERE judul LIKE '%$keyword%'
OR isi LIKE '%$keyword%'
");

$data=[];

while($row=mysqli_fetch_assoc($query)){
    $data[]=$row;
}

echo json_encode($data);

?>