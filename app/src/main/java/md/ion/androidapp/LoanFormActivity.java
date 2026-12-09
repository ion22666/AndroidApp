package md.ion.androidapp;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.Calendar;

public class LoanFormActivity extends Activity {
    private DatabaseHelper database;
    private EditText borrowerInput, amountInput, interestInput, monthsInput, dateInput;
    private Spinner typeSpinner, statusSpinner;
    private long loanId = -1;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_loan_form);
        database = new DatabaseHelper(this);

        borrowerInput = findViewById(R.id.borrowerInput);
        amountInput = findViewById(R.id.amountInput);
        interestInput = findViewById(R.id.interestInput);
        monthsInput = findViewById(R.id.monthsInput);
        dateInput = findViewById(R.id.dateInput);
        typeSpinner = findViewById(R.id.typeSpinner);
        statusSpinner = findViewById(R.id.statusSpinner);
        Button saveButton = findViewById(R.id.saveButton);

        setSpinner(typeSpinner, new String[]{"Personal", "Ipotecar", "Auto", "Business"});
        setSpinner(statusSpinner, new String[]{"Activ", "Achitat", "Restant"});

        dateInput.setFocusable(false);
        dateInput.setOnClickListener(v -> showDatePicker());
        loanId = getIntent().getLongExtra("loan_id", -1);
        if (loanId != -1) loadLoan();
        saveButton.setOnClickListener(v -> saveLoan());
    }

    private void setSpinner(Spinner spinner, String[] items) {
        ArrayAdapter<String> a = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, items);
        a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(a);
    }

    private void loadLoan() {
        Loan loan = database.getLoan(loanId);
        if (loan == null) {
            finish();
            return;
        }
        borrowerInput.setText(loan.borrower);
        amountInput.setText(String.valueOf(loan.amount));
        interestInput.setText(String.valueOf(loan.interestRate));
        monthsInput.setText(String.valueOf(loan.months));
        dateInput.setText(loan.startDate);
        typeSpinner.setSelection(indexOf(typeSpinner, loan.type));
        statusSpinner.setSelection(indexOf(statusSpinner, loan.status));
        setTitle("Modificare împrumut");
    }

    private int indexOf(Spinner spinner, String value) {
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equals(value)) return i;
        }
        return 0;
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) ->
                dateInput.setText(String.format("%02d.%02d.%04d", day, month + 1, year)),
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void saveLoan() {
        String borrower = borrowerInput.getText().toString().trim();
        String amountText = amountInput.getText().toString().trim().replace(',', '.');
        String rateText = interestInput.getText().toString().trim().replace(',', '.');
        String monthsText = monthsInput.getText().toString().trim();
        String date = dateInput.getText().toString().trim();

        if (borrower.isEmpty() || amountText.isEmpty() || rateText.isEmpty()
                || monthsText.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Completează toate câmpurile.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            double rate = Double.parseDouble(rateText);
            int months = Integer.parseInt(monthsText);
            if (amount <= 0 || rate < 0 || months <= 0) throw new NumberFormatException();

            Loan loan = new Loan(loanId, borrower, amount, rate, months, date,
                    typeSpinner.getSelectedItem().toString(),
                    statusSpinner.getSelectedItem().toString());
            if (loanId == -1) database.insertLoan(loan);
            else database.updateLoan(loan);
            finish();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Introdu valori numerice valide.", Toast.LENGTH_SHORT).show();
        }
    }
}
