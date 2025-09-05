package lichawd.ple.funmama;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import lichawd.ple.funmama.R;

public class MainActivity extends AppCompatActivity {

    private EditText inputYears, inputMonths, inputDays;
    private Button btnConvert, btnRestart;
    private TextView textResultTitle, textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        inputYears = findViewById(R.id.inputYears);
        inputMonths = findViewById(R.id.inputMonths);
        inputDays = findViewById(R.id.inputDays);
        btnConvert = findViewById(R.id.btnConvert);
        btnRestart = findViewById(R.id.btnRestart);
        textResultTitle = findViewById(R.id.textResultTitle);
        textResult = findViewById(R.id.textResult);

        // Default placeholder text
        textResult.setText("Result will appear here");

        // Convert Button Action
        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int years = parseInt(inputYears.getText().toString());
                int months = parseInt(inputMonths.getText().toString());
                int days = parseInt(inputDays.getText().toString());

                // Conversion logic
                int totalDays = (years * 365) + (months * 30) + days;

                // Show result
                textResultTitle.setText("Result");
                textResult.setText(totalDays + " Days");

                // Show restart button
                btnRestart.setVisibility(View.VISIBLE);
            }
        });

        // Restart Button Action
        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputYears.setText("");
                inputMonths.setText("");
                inputDays.setText("");
                textResult.setText("Result will appear here");
                btnRestart.setVisibility(View.GONE);
            }
        });
    }

    // Helper function to safely parse integers
    private int parseInt(String value) {
        if (value == null || value.trim().isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
