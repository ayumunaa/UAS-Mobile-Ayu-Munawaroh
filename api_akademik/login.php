<?php

include "config.php";

$npm = $_POST['npm'];
$password = $_POST['password'];

$sql = mysqli_query($conn,"SELECT * FROM mahasiswa
WHERE npm='$npm' AND password='$password'");

if(mysqli_num_rows($sql)>0){

    $row=mysqli_fetch_assoc($sql);

    echo json_encode([
        "success"=>true,
        "message"=>"Login Berhasil",
        "data"=>$row
    ]);

}else{

    echo json_encode([
        "success"=>false,
        "message"=>"NPM atau Password Salah"
    ]);

}

?>