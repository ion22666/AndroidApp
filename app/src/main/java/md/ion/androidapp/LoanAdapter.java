package md.ion.androidapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;
import java.util.Locale;

public class LoanAdapter extends ArrayAdapter<Loan> {
    public LoanAdapter(Context context, List<Loan> loans) {
        super(context, 0, loans);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.item_loan, parent, false);
        }
        Loan loan = getItem(position);
        TextView borrower = row.findViewById(R.id.borrowerText);
        TextView summary = row.findViewById(R.id.summaryText);
        TextView status = row.findViewById(R.id.statusText);

        borrower.setText(loan.borrower);
        summary.setText(String.format(Locale.getDefault(), "%.2f MDL • %.2f%% • %d luni",
                loan.amount, loan.interestRate, loan.months));
        status.setText(loan.status);
        return row;
    }
}
