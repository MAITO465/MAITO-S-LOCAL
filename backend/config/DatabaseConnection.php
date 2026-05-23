<?php
class DatabaseConnection {
    private $pdoInstance;

    public function __construct() {
        $host = 'localhost';
        $dbname = 'geo_tracking_db';
        $username = 'root';
        $password = '';

        try {
            $this->pdoInstance = new PDO(
                "mysql:host=$host;dbname=$dbname;charset=utf8mb4",
                $username,
                $password
            );
            $this->pdoInstance->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
        } catch (PDOException $e) {
            die(json_encode(["status" => "error", "message" => "Connection failed: " . $e->getMessage()]));
        }
    }

    public function getConnection() {
        return $this->pdoInstance;
    }
}
?>
