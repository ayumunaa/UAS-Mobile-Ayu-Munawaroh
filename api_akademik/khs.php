<?php

include "config.php";

$npm=$_GET['npm'];

$query=mysqli_query($conn,"
SELECT *
FROM khs
WHERE npm='$npm'
");

$data=[];

while($row=mysqli_fetch_assoc($query)){
    $data[]=$row;
}

echo json_encode($data);

?>