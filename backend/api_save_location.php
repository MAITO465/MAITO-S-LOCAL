<?php
header('Content-Type: application/json');

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    require_once 'services/LocationService.php';
    processLocationRequest();
} else {
    echo json_encode(["status" => "error", "message" => "Only POST method is allowed"]);
}

function processLocationRequest() {
    $lat = isset($_POST['lat']) ? (float) $_POST['lat'] : 0.0;
    $lng = isset($_POST['lng']) ? (float) $_POST['lng'] : 0.0;
    $recordedAt = isset($_POST['recorded_at']) ? $_POST['recorded_at'] : date('Y-m-d H:i:s');
    $deviceId = isset($_POST['device_id']) ? $_POST['device_id'] : 'unknown_device';

    $service = new LocationService();
    $position = new GeoPosition(null, $lat, $lng, $recordedAt, $deviceId);
    
    if ($service->insert($position)) {
        echo json_encode(["status" => "success", "message" => "Location successfully recorded."]);
    } else {
        echo json_encode(["status" => "error", "message" => "Failed to save location."]);
    }
}
?>
