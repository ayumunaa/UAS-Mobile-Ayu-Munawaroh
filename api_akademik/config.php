<?php

$host = "localhost";
$user = "root";
$password = "";
$database = "akademik_db";

$conn = mysqli_connect($host,$user,$password,$database);

if(!$conn){
    die(json_encode([
        "success"=>false,
        "message"=>"Koneksi Database Gagal"
    ]));
}

header("Content-Type: application/json");
?>