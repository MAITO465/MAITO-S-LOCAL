<?php
require_once 'dao/DataAccessObject.php';
require_once 'models/GeoPosition.php';
require_once 'config/DatabaseConnection.php';

class LocationService implements DataAccessObject {
    private $db;

    public function __construct() {
        $connection = new DatabaseConnection();
        $this->db = $connection->getConnection();
    }

    public function insert($position) {
        $query = "INSERT INTO device_location (lat, lng, recorded_at, device_id) 
                  VALUES (:lat, :lng, :recorded_at, :device_id)";
        $stmt = $this->db->prepare($query);
        $result = $stmt->execute([
            ':lat' => $position->getLat(),
            ':lng' => $position->getLng(),
            ':recorded_at' => $position->getRecordedAt(),
            ':device_id' => $position->getDeviceId()
        ]);
        return $result;
    }

    public function update($entity) {}
    public function delete($entity) {}
    public function findById($id) {}
    public function findAll() {}
}
?>
