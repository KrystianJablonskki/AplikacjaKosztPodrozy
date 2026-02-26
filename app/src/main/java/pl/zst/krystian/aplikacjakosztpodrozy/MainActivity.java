package pl.zst.krystian.aplikacjakosztpodrozy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_DESTINATION = "EXTRA_DESTINATION";
    public static final String EXTRA_DISTANCE = "EXTRA_DISTANCE";
    public static final String EXTRA_TRANSPORT = "EXTRA_TRANSPORT";
    public static final String EXTRA_HOTEL = "EXTRA_HOTEL";

    private EditText editDestination, editDistance;
    private Spinner spinnerTransport;
    private CheckBox checkHotel;
    private Button buttonNext;

    private ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editDestination = findViewById(R.id.editDestination);
        editDistance = findViewById(R.id.editDistance);
        spinnerTransport = findViewById(R.id.spinnerTransport);
        checkHotel = findViewById(R.id.checkHotel);
        buttonNext = findViewById(R.id.buttonNext);

        String[] transportOptions = {"Samochód (0.5 zł/km)", "Pociąg (0.3 zł/km)", "Autobus (0.2 zł/km)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, transportOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTransport.setAdapter(adapter);

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        Toast.makeText(this, "Podróż potwierdzona ✅", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(this, "Anulowano ❌", Toast.LENGTH_LONG).show();
                    }
                });
        buttonNext.setOnClickListener(v -> openSummary());
    }

    private void openSummary() {
        String destination = editDestination.getText().toString().trim();
        String distanceStr = editDistance.getText().toString().trim();

        if (destination.isEmpty()) {
            editDestination.setError("Wpisz miejsce");
            return;
        }

        if (distanceStr.isEmpty()) {
            editDistance.setError("Wpisz dystans");
            return;
        }

        double distance = Double.parseDouble(distanceStr);
        String transport = spinnerTransport.getSelectedItem().toString();
        boolean hotel = checkHotel.isChecked();

        Intent intent = new Intent(this, SummaryActivity.class);
        intent.putExtra(EXTRA_DESTINATION, destination);
        intent.putExtra(EXTRA_DISTANCE, distance);
        intent.putExtra(EXTRA_TRANSPORT, transport);
        intent.putExtra(EXTRA_HOTEL, hotel);

        launcher.launch(intent);
    }
}