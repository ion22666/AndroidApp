package md.ion.androidapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends Activity {
    private DatabaseHelper database;
    private LoanAdapter adapter;
    private final ArrayList<Loan> allLoans = new ArrayList<>();
    private EditText searchInput;
    private Spinner filterSpinner;
    private TextView totalText;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        database = new DatabaseHelper(this);

        searchInput = findViewById(R.id.searchInput);
        filterSpinner = findViewById(R.id.filterSpinner);
        totalText = findViewById(R.id.totalText);
        ListView list = findViewById(R.id.loanList);
        Button addButton = findViewById(R.id.addButton);

        adapter = new LoanAdapter(this, new ArrayList<>());
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> {
            Loan loan = adapter.getItem(position);
            Intent intent = new Intent(this, LoanDetailsActivity.class);
            intent.putExtra("loan_id", loan.id);
            startActivity(intent);
        });
        addButton.setOnClickListener(v ->
                startActivity(new Intent(this, LoanFormActivity.class)));

        ArrayAdapter<String> filters = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Toate", "Activ", "Achitat", "Restant"});
        filters.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        filterSpinner.setAdapter(filters);
        filterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                applyFilters();
            }
            @Override public void onNothingSelected(AdapterView<?> p) { }
        });
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int st, int before, int count) {
                applyFilters();
            }
            @Override public void afterTextChanged(Editable e) { }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        allLoans.clear();
        allLoans.addAll(database.getLoans());
        double total = 0;
        for (Loan loan : allLoans) total += loan.amount;
        totalText.setText(String.format(Locale.getDefault(),
                "Împrumuturi: %d  |  Total: %.2f MDL", allLoans.size(), total));
        applyFilters();
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        menu.add(0, 1, 0, "Despre aplicație");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == 1) {
            new android.app.AlertDialog.Builder(this)
                    .setTitle("Împrumuturi Bancare")
                    .setMessage("Aplicație pentru evidența împrumuturilor, realizată în Java și SQLite.")
                    .setPositiveButton("Închide", null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void applyFilters() {
        if (adapter == null || searchInput == null || filterSpinner == null) return;
        String query = searchInput.getText().toString().trim().toLowerCase(Locale.ROOT);
        String filter = String.valueOf(filterSpinner.getSelectedItem());
        adapter.clear();
        for (Loan loan : allLoans) {
            boolean matchesName = loan.borrower.toLowerCase(Locale.ROOT).contains(query);
            boolean matchesStatus = filter.equals("Toate") || loan.status.equals(filter);
            if (matchesName && matchesStatus) adapter.add(loan);
        }
        adapter.notifyDataSetChanged();
    }
}
