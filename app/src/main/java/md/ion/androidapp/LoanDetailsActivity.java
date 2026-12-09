package md.ion.androidapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.Locale;

public class LoanDetailsActivity extends Activity {
    private DatabaseHelper database;
    private long loanId;
    private Loan loan;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_loan_details);
        database = new DatabaseHelper(this);
        loanId = getIntent().getLongExtra("loan_id", -1);

        Button editButton = findViewById(R.id.editButton);
        Button deleteButton = findViewById(R.id.deleteButton);
        editButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoanFormActivity.class);
            intent.putExtra("loan_id", loanId);
            startActivity(intent);
        });
        deleteButton.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Ștergere împrumut")
                .setMessage("Ești sigur că vrei să ștergi acest împrumut?")
                .setNegativeButton("Anulează", null)
                .setPositiveButton("Șterge", (dialog, which) -> {
                    database.deleteLoan(loanId);
                    finish();
                }).show());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loan = database.getLoan(loanId);
        if (loan == null) {
            finish();
            return;
        }
        TextView details = findViewById(R.id.detailsText);
        details.setText(String.format(Locale.getDefault(),
                "Împrumutat: %s\n\nSumă: %.2f MDL\nDobândă anuală: %.2f%%\nPerioadă: %d luni\nData începerii: %s\nTip: %s\nStatus: %s\n\nRata lunară estimată: %.2f MDL\nDobândă totală estimată: %.2f MDL\nTotal de rambursat: %.2f MDL",
                loan.borrower, loan.amount, loan.interestRate, loan.months, loan.startDate,
                loan.type, loan.status, loan.monthlyPayment(), loan.totalInterest(),
                loan.monthlyPayment() * loan.months));
    }
}
