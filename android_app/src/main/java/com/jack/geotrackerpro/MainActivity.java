package com.jack.geotrackerpro;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private TextView tvLocationData;
    private RequestQueue networkQueue;
    
    // Remplacer par l'IP de votre machine locale
    private final String API_ENDPOINT = "http://192.168.1.X/MAITO-S-LOCAL/backend/api_save_location.php";
    private static final int PERMISSION_REQUEST_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvLocationData = findViewById(R.id.tvLocationData);
        networkQueue = Volley.newRequestQueue(this);

        checkPermissionsAndStartTracking();
    }

    private void checkPermissionsAndStartTracking() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED ||
            ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_PHONE_STATE) != PackageManager.PERMISSION_GRANTED) {
            
            ActivityCompat.requestPermissions(this, new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.READ_PHONE_STATE
            }, PERMISSION_REQUEST_CODE);
        } else {
            initializeLocationTracking();
        }
    }

    private void initializeLocationTracking() {
        LocationManager locManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        try {
            locManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER,
                    60000,
                    150,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            handleNewLocation(location);
                        }

                        @Override
                        public void onProviderEnabled(@NonNull String provider) {
                            Toast.makeText(MainActivity.this, "GPS Activé", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onProviderDisabled(@NonNull String provider) {
                            Toast.makeText(MainActivity.this, "GPS Désactivé", Toast.LENGTH_SHORT).show();
                        }
                    }
            );
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }

    private void handleNewLocation(Location location) {
        double lat = location.getLatitude();
        double lng = location.getLongitude();
        double alt = location.getAltitude();
        float acc = location.getAccuracy();

        String displayMsg = getString(R.string.location_success_msg, lat, lng, alt, acc);
        tvLocationData.setText(displayMsg);
        
        sendDataToServer(lat, lng);
    }

    private void sendDataToServer(double lat, double lng) {
        StringRequest request = new StringRequest(Request.Method.POST, API_ENDPOINT,
                response -> Toast.makeText(this, getString(R.string.server_success), Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(this, getString(R.string.server_error), Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                
                TelephonyManager telManager = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
                String deviceId = "Unknown";
                
                if (ActivityCompat.checkSelfPermission(MainActivity.this, Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED) {
                    // Attention: getDeviceId est déprécié sur les versions récentes d'Android, 
                    // mais maintenu pour ce TP.
                    deviceId = telManager.getDeviceId(); 
                }

                String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

                params.put("lat", String.valueOf(lat));
                params.put("lng", String.valueOf(lng));
                params.put("recorded_at", currentTime);
                params.put("device_id", deviceId);

                return params;
            }
        };

        networkQueue.add(request);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            initializeLocationTracking();
        } else {
            Toast.makeText(this, "Permissions requises pour fonctionner.", Toast.LENGTH_LONG).show();
        }
    }
}
