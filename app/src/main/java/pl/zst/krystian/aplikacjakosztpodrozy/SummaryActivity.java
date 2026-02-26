package pl.zst.krystian.aplikacjakosztpodrozy;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);
        TextView textSummary = findViewById(R.id.textSummary);
        Button buttonConfirm = findViewById(R.id.buttonConfirm);
        Button buttonCancel = findViewById(R.id.buttonCancel);
        Intent intent = getIntent();

        String destination = intent.getStringExtra(MainActivity.EXTRA_DESTINATION);
        double distance = intent.getDoubleExtra(MainActivity.EXTRA_DISTANCE, 0);
        String transport = intent.getStringExtra(MainActivity.EXTRA_TRANSPORT);
        boolean hotel = intent.getBooleanExtra(MainActivity.EXTRA_HOTEL, false);
        double costPerKm = 0;
        if (transport.contains("0.5")) costPerKm = 0.5;
        else if (transport.contains("0.3")) costPerKm = 0.3;
        else costPerKm = 0.2;
        double totalCost = distance * costPerKm;
        if (hotel) totalCost += 200;
        String summary = "Cel: " + destination +
                "\nDystans: " + distance + " km" +
                "\nTransport: " + transport +
                "\nNocleg: " + (hotel ? "Tak" : "Nie") +
                "\n\nCałkowity koszt: " + totalCost + " zł";

        textSummary.setText(summary);
        buttonConfirm.setOnClickListener(v -> {
            setResult(RESULT_OK);
            finish();
        });
        buttonCancel.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }
}