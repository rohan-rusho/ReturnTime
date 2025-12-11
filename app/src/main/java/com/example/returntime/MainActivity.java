package com.example.returntime;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextInvestment, editTextMonthlyIncome;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textReturnTimeResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextInvestment = findViewById(R.id.editTextInvestment);
        editTextMonthlyIncome = findViewById(R.id.editTextMonthlyIncome);
        btnCalc = findViewById(R.id.btnCalculateReturnTime);
        btnCopy = findViewById(R.id.btnCopyReturnTime);
        btnShare = findViewById(R.id.btnShareReturnTime);
        btnReset = findViewById(R.id.btnResetReturnTime);
        resultCard = findViewById(R.id.resultCardReturnTime);
        textReturnTimeResult = findViewById(R.id.textReturnTimeResult);

        resultCard.setVisibility(View.VISIBLE);
        textReturnTimeResult.setText("Months to recover will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateReturnTime();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateReturnTime() {
        String investmentStr = editTextInvestment.getText().toString().trim();
        String incomeStr = editTextMonthlyIncome.getText().toString().trim();

        if (investmentStr.isEmpty() || incomeStr.isEmpty()) {
            Toast.makeText(this, "Enter investment and monthly income.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double investment = Double.parseDouble(investmentStr);
            double monthlyIncome = Double.parseDouble(incomeStr);

            if (investment <= 0 || monthlyIncome <= 0) {
                Toast.makeText(this, "Both values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double months = investment / monthlyIncome;
            resultText = "Months to recover: " + format.format(months);
            textReturnTimeResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("ReturnTime Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextInvestment.setText("");
        editTextMonthlyIncome.setText("");
        resultText = "";
        textReturnTimeResult.setText("Months to recover will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}